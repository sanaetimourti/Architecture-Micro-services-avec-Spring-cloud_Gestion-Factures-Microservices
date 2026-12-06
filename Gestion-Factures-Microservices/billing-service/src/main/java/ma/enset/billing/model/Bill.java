package ma.enset.billing.model;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
@Entity
@Table(name="bills")
public class Bill {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
  private LocalDate billingDate;
  private Long customerId;
  private String customerName;
  private double total;
  @OneToMany(mappedBy="bill",cascade=CascadeType.ALL,orphanRemoval=true,fetch=FetchType.EAGER)
  private List<ProductItem> productItems=new ArrayList<>();
  public Bill() {}
  public Long getId(){return id;} public void setId(Long id){this.id=id;}
  public LocalDate getBillingDate(){return billingDate;} public void setBillingDate(LocalDate d){this.billingDate=d;}
  public Long getCustomerId(){return customerId;} public void setCustomerId(Long id){this.customerId=id;}
  public String getCustomerName(){return customerName;} public void setCustomerName(String n){this.customerName=n;}
  public double getTotal(){return total;} public void setTotal(double t){this.total=t;}
  public List<ProductItem> getProductItems(){return productItems;} public void setProductItems(List<ProductItem> items){this.productItems=items;}
}
