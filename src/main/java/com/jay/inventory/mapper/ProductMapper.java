package com.jay.inventory.mapper;

import com.jay.inventory.dto.ProductRequestDTO;
import com.jay.inventory.dto.ProductResponseDTO;
import com.jay.inventory.entity.Product;
import org.springframework.stereotype.Component;

import java.util.List;

//@Getter
//@Setter
//@NoArgsConstructor
//@AllArgsConstructor
@Component
public class ProductMapper {
    public Product toEntity(ProductRequestDTO dto) {

        Product product = new Product();

        product.setName(dto.getName());
        product.setPrice(dto.getPrice());
        product.setQuantity(dto.getQuantity());

        return product;
    }

    public ProductResponseDTO toResponse(Product product) {

        ProductResponseDTO response = new ProductResponseDTO();

        response.setId(product.getId());
        response.setName(product.getName());
        response.setPrice(product.getPrice());
        response.setQuantity(product.getQuantity());

        return response;
    }

    public List<ProductResponseDTO> toResponseList(List<Product> products) {

        return products.stream().map(this::toResponse).toList();

    }

}


