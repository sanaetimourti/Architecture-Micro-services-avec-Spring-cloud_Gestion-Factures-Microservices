package ma.enset.billing.client;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import java.util.Map;
@FeignClient(name="INVENTORY-SERVICE")
public interface ProductRestClient {
  @GetMapping("/products/{id}") Map<String,Object> findProductById(@PathVariable("id") Long id);
}
