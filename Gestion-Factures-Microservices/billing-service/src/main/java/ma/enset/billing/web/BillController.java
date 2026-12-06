package ma.enset.billing.web;
import ma.enset.billing.client.CustomerRestClient;
import ma.enset.billing.client.ProductRestClient;
import ma.enset.billing.model.*;
import ma.enset.billing.repository.BillRepository;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.*;
@RestController
@RequestMapping("/bills")
@CrossOrigin(origins="*")
public class BillController {
  private final BillRepository repository;
  private final CustomerRestClient customers;
  private final ProductRestClient products;
  public BillController(BillRepository repository,CustomerRestClient customers,ProductRestClient products){
    this.repository=repository;this.customers=customers;this.products=products;
  }
  @GetMapping public List<Bill> all(){return repository.findAll();}
  @GetMapping("/{id}") public Bill one(@PathVariable Long id){return repository.findById(id).orElseThrow();}
  @PostMapping public Bill create(@RequestBody BillRequest request){
    if(request.customerId()==null || request.productItems()==null || request.productItems().isEmpty())
      throw new IllegalArgumentException("Un client et au moins un produit sont obligatoires");
    Map<String,Object> customer=customers.findCustomerById(request.customerId());
    Bill bill=new Bill(); bill.setBillingDate(LocalDate.now()); bill.setCustomerId(request.customerId());
    bill.setCustomerName(String.valueOf(customer.get("name")));
    double total=0;
    for(BillRequest.ItemRequest item:request.productItems()){
      if(item.quantity()<=0) throw new IllegalArgumentException("La quantité doit être positive");
      Map<String,Object> product=products.findProductById(item.productId());
      double price=((Number)product.get("price")).doubleValue();
      ProductItem line=new ProductItem(); line.setProductId(item.productId());
      line.setProductName(String.valueOf(product.get("name"))); line.setPrice(price); line.setQuantity(item.quantity());
      line.setBill(bill); bill.getProductItems().add(line); total+=price*item.quantity();
    }
    bill.setTotal(total);
    return repository.save(bill);
  }
}
