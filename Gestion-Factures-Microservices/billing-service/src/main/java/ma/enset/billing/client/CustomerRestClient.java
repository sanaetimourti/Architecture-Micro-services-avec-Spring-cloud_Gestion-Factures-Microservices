package ma.enset.billing.client;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import java.util.Map;
@FeignClient(name="CUSTOMER-SERVICE")
public interface CustomerRestClient {
  @GetMapping("/customers/{id}") Map<String,Object> findCustomerById(@PathVariable("id") Long id);
}
