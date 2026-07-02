package com.jay.inventory.service;

import com.jay.inventory.dto.ProductRequestDTO;
import com.jay.inventory.dto.ProductResponseDTO;
import com.jay.inventory.entity.Product;
import com.jay.inventory.mapper.ProductMapper;
import com.jay.inventory.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private ProductMapper productMapper;

    //Create
    public ProductResponseDTO saveProduct(ProductRequestDTO dto) {
        Product product = productMapper.toEntity(dto);

        Product savedProduct = productRepository.save(product);

        return productMapper.toResponse(savedProduct);
    }

    //View all
    public List<ProductResponseDTO> getAllProducts() {

        List<Product> products = productRepository.findAll();

        return productMapper.toResponseList(products);

    }

    public ProductResponseDTO getProductById(Long id) {

        Product product = productRepository.findById(id).orElseThrow(() -> new RuntimeException("Product not found"));

        return productMapper.toResponse(product);

    }

    public ProductResponseDTO updateProduct(Long id, ProductRequestDTO dto) {

        Product product = productRepository.findById(id).orElseThrow(() -> new RuntimeException("Product not found"));

        product.setName(dto.getName());
        product.setPrice(dto.getPrice());
        product.setQuantity(dto.getQuantity());

        Product updated = productRepository.save(product);

        return productMapper.toResponse(updated);

    }

    public void deleteProduct(Long id) {

        productRepository.deleteById(id);

    }
}