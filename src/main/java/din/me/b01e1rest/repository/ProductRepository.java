package din.me.b01e1rest.repository;

import din.me.b01e1rest.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.UUID;

public interface ProductRepository extends JpaRepository<Product, UUID> {

    @Query(value = "SELECT * FROM product WHERE is_available = ?1 AND quantity > ?2", nativeQuery = true)
    List<Product> findAvailableProductsUsingSQL(Boolean isAvailable, Integer quantity);

    @Query("SELECT p FROM Product p WHERE p.isAvailable = :isAvailable AND p.quantity > :quantity")
    List<Product> findAvailableProductsUsingJPQL(Boolean isAvailable, Integer quantity);

}
