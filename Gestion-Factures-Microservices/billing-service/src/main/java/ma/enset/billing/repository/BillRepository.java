package ma.enset.billing.repository;
import ma.enset.billing.model.Bill;
import org.springframework.data.jpa.repository.JpaRepository;
public interface BillRepository extends JpaRepository<Bill,Long> {}
