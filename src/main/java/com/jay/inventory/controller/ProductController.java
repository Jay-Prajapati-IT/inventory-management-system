package com.jay.inventory.controller;

import com.jay.inventory.dto.ProductRequestDTO;
import com.jay.inventory.dto.ProductResponseDTO;
import com.jay.inventory.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {
    @Autowired
    private ProductService productService;

    @GetMapping
    public List<ProductResponseDTO> getAllProducts() {
        return productService.getAllProducts();
    }

    @GetMapping("/{id}")
    public ProductResponseDTO getProductById(@PathVariable Long id) {

        return productService.getProductById(id);

    }

    @PostMapping
    public ProductResponseDTO saveProduct(@Valid @RequestBody ProductRequestDTO request) {
        return productService.saveProduct(request);
    }

    @PutMapping("/{id}")
    public ProductResponseDTO updateProduct(@PathVariable Long id, @Valid @RequestBody ProductRequestDTO dto) {

        return productService.updateProduct(id, dto);

    }

    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable Long id) {

        productService.deleteProduct(id);

        return "Product deleted successfully";

    }
}
