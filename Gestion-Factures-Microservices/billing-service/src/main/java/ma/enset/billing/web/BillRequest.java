package ma.enset.billing.web;
import java.util.List;
public record BillRequest(Long customerId, List<ItemRequest> productItems) {
  public record ItemRequest(Long productId, int quantity) {}
}
