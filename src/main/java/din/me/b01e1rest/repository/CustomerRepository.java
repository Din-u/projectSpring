package din.me.b01e1rest.repository;

import din.me.b01e1rest.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CustomerRepository extends JpaRepository<Customer, Integer> {
}
