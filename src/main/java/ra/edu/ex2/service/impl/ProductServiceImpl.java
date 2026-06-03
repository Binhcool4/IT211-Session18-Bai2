package ra.edu.ex2.service.impl;

import org.springframework.stereotype.Service;
import ra.edu.ex2.entity.Product;
import ra.edu.ex2.repository.ProductRepository;
import ra.edu.ex2.service.ProductService;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;

    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public List<Product> findAll() {
        return productRepository.findAll();
    }

    @Override
    public Product findById(Long id) {
        return productRepository.findById(id).orElseThrow(() -> new RuntimeException("Product not found"));
    }

    @Override
    public Product create(Product product) {
        product.setId(null);
        return productRepository.save(product);
    }

    @Override
    public Product update(Long id, Product product) {
        Product current = findById(id);
        current.setName(product.getName());
        current.setDescription(product.getDescription());
        current.setPrice(product.getPrice());
        current.setSize(product.getSize());
        current.setToppings(product.getToppings());
        return productRepository.save(current);
    }

    @Override
    public void delete(Long id) {
        Product product = findById(id);
        productRepository.delete(product);
    }
}
