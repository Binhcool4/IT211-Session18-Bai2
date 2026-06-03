package ra.edu.ex2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.edu.ex2.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
