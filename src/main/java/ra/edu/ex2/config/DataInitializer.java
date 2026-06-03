package ra.edu.ex2.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import ra.edu.ex2.entity.Product;
import ra.edu.ex2.repository.ProductRepository;

import java.math.BigDecimal;

@Configuration
public class DataInitializer {
    @Bean
    CommandLineRunner initData(ProductRepository productRepository) {
        return args -> {
            if (productRepository.count() == 0) {
                Product p1 = new Product();
                p1.setName("Tra sua tran chau");
                p1.setDescription("Tra sua co ban");
                p1.setPrice(new BigDecimal("25000"));
                p1.setSize("M");
                p1.setToppings("Tran chau");

                Product p2 = new Product();
                p2.setName("Tra sua matcha");
                p2.setDescription("Vi matcha tuoi");
                p2.setPrice(new BigDecimal("35000"));
                p2.setSize("L");
                p2.setToppings("Thach pho mai");

                productRepository.save(p1);
                productRepository.save(p2);
            }
        };
    }
}
