package ma.enset.customer.web;
import ma.enset.customer.model.Customer;
import ma.enset.customer.repository.CustomerRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/customers")
@CrossOrigin(origins="*")
public class CustomerController {
  private final CustomerRepository repository;
  public CustomerController(CustomerRepository repository){this.repository=repository;}
  @GetMapping public List<Customer> all(){return repository.findAll();}
  @GetMapping("/{id}") public Customer one(@PathVariable Long id){return repository.findById(id).orElseThrow();}
  @PostMapping public Customer create(@RequestBody Customer customer){customer.setId(null);return repository.save(customer);}
  @PutMapping("/{id}") public Customer update(@PathVariable Long id,@RequestBody Customer input){
    Customer c=repository.findById(id).orElseThrow(); c.setName(input.getName()); c.setEmail(input.getEmail()); return repository.save(c);
  }
  @DeleteMapping("/{id}") public void delete(@PathVariable Long id){repository.deleteById(id);}
}
