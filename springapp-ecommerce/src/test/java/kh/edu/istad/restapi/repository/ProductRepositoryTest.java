package kh.edu.istad.restapi.repository;

import kh.edu.istad.ecommerce.model.Product;
import kh.edu.istad.ecommerce.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Sort;

import java.util.List;
import java.util.UUID;

@SpringBootTest
public class ProductRepositoryTest {

    @Autowired
    private ProductRepository productRepository;

    @Test
    void testUpdateProductQuantity(){
        UUID productId = UUID.fromString("d158a618-7657-4c04-900f-7f4093fbd678");
        Integer quantity = 100 + 1 + 1;
        productRepository.updateProductQuantity(productId, quantity);
    }

    @Test
    void testSearchByParamName(){
        List<Product> products = productRepository.searchByProductName("wind");
        products.forEach(product -> {
            IO.println("Found Product: " +product.getName() + "SkuCode: " + product.getSkuCode() + "ID: " + product.getId() );
            IO.println("----------------------");
        });
    }

    @Test
    void testFindAvailableProductsAndSort(){
        Sort sort = Sort.by(Sort.Direction.ASC, "name");
        List<Product> products = productRepository.findAvailableProductsAndSort(true, sort);
        products.forEach(product -> {
            IO.println("Found Product: " +product.getName() + "SkuCode: " + product.getSkuCode() + "ID: " + product.getId() );
            IO.println("----------------------");
        });
    }

    @Test
    void testFindAvailableProductsUsingSQL(){
        List<Product> products = productRepository.findAvailableProductsUsingSQL(true, 0);
        products.forEach(product -> {
            IO.println("Found Products: " + product.getName() + "SkuCode: " + product.getSkuCode() + "ID: " + product.getId());
            IO.println("----------------------");
        });
    }

    @Test
    void testFindAvailableProductsUsingJPQL(){
        List<Product> products = productRepository.findAvailableProductsUsingJPQL(true, 5);
        products.forEach(product -> {
            IO.println("Found Product: " +product.getName() + "SkuCode: " + product.getSkuCode() + "ID: " + product.getId());
            IO.println("----------------------");
        });
    }
}
