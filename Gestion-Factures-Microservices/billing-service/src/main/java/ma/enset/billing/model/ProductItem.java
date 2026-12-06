package ma.enset.billing.model;
import jakarta.persistence.*;
@Entity
@Table(name="bill_product_items")
public class ProductItem {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
  private Long productId;
  private String productName;
  private double price;
  private int quantity;
  @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="bill_id") private Bill bill;
  public ProductItem() {}
  public Long getId(){return id;} public void setId(Long id){this.id=id;}
  public Long getProductId(){return productId;} public void setProductId(Long id){this.productId=id;}
  public String getProductName(){return productName;} public void setProductName(String n){this.productName=n;}
  public double getPrice(){return price;} public void setPrice(double p){this.price=p;}
  public int getQuantity(){return quantity;} public void setQuantity(int q){this.quantity=q;}
  public Bill getBill(){return bill;} public void setBill(Bill b){this.bill=b;}
}
