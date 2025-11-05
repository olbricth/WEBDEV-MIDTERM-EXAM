package com.midterms.exam;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductService {

    private final ProductRepository repo;

    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }

    // === Conversion methods ===
    private ProductDTO toDTO(Product p) {
        return new ProductDTO(
                p.getId(),
                p.getName(),
                p.getDescription(),
                p.getStock(),
                p.getUnit(),
                p.getPrice()
        );
    }

    private Product toEntity(ProductDTO dto) {
        Product p = new Product();
        p.setId(dto.getId());
        p.setName(dto.getName());
        p.setDescription(dto.getDescription());
        p.setStock(dto.getStock());
        p.setUnit(dto.getUnit());
        p.setPrice(dto.getPrice());
        return p;
    }

    // === CRUD operations ===
    public List<ProductDTO> getAllProducts() {
        return repo.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public ProductDTO getProductById(Integer id) {
        return repo.findById(id)
                .map(this::toDTO)
                .orElse(null);
    }

    public ProductDTO createProduct(ProductDTO dto) {
        Product product = toEntity(dto);
        Product saved = repo.save(product);
        return toDTO(saved);
    }

    public ProductDTO updateProduct(Integer id, ProductDTO dto) {
        Product product = toEntity(dto);
        product.setId(id);
        Product updated = repo.save(product);
        return toDTO(updated);
    }

    public void deleteProduct(Integer id) {
        repo.deleteById(id);
    }
}
