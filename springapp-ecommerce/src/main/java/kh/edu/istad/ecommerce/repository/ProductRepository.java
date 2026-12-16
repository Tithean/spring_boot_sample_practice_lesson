package kh.edu.istad.ecommerce.repository;

import jakarta.transaction.Transactional;
import kh.edu.istad.ecommerce.model.Product;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.UUID;

public interface ProductRepository extends JpaRepository<Product, UUID> {

    boolean existsBySkuCode(String skuCode);

    boolean existsBySkuCodeAndIdNot(String skuCode, UUID id);

    @Query("SELECT p FROM Product p where lower(p.name) LIKE %?#{[0].toLowerCase()}%")
    List<Product> searchByProductName(String productName);

    @Transactional
    @Modifying
    @Query("UPDATE Product p SET p.quantity = :quantity WHERE p.id = :productId")
    void updateProductQuantity(UUID productId, Integer quantity);

    @Query(value = "SELECT * FROM products WHERE is_available = ?1 AND quantity > ?2", nativeQuery = true)
    List<Product> findAvailableProductsUsingSQL(Boolean isAvailable, Integer quantity);

    @Query("SELECT p FROM Product p WHERE p.isAvailable = :isAvailable AND p.quantity > :quantity")
    List<Product> findAvailableProductsUsingJPQL(Boolean isAvailable, Integer quantity);

    @Query("SELECT p FROM Product p WHERE p.isAvailable = :isAvailable")
    List<Product> findAvailableProductsAndSort(Boolean isAvailable, Sort sort);
}
