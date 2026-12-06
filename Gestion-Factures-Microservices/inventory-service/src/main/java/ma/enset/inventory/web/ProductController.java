package ma.enset.inventory.web;
import ma.enset.inventory.model.Product;
import ma.enset.inventory.repository.ProductRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/products")
@CrossOrigin(origins="*")
public class ProductController {
  private final ProductRepository repository;
  public ProductController(ProductRepository repository){this.repository=repository;}
  @GetMapping public List<Product> all(){return repository.findAll();}
  @GetMapping("/{id}") public Product one(@PathVariable Long id){return repository.findById(id).orElseThrow();}
  @PostMapping public Product create(@RequestBody Product product){product.setId(null);return repository.save(product);}
  @PutMapping("/{id}") public Product update(@PathVariable Long id,@RequestBody Product input){
    Product p=repository.findById(id).orElseThrow(); p.setName(input.getName()); p.setPrice(input.getPrice()); p.setQuantity(input.getQuantity()); return repository.save(p);
  }
  @DeleteMapping("/{id}") public void delete(@PathVariable Long id){repository.deleteById(id);}
}
