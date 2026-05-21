package com.kl.spring_product.view.controller;

import com.kl.spring_product.dto.ProductDTO;
import com.kl.spring_product.repository.ProductRepository;
import com.kl.spring_product.service.ProductService;
import com.kl.spring_product.view.model.ProductRequest;
import com.kl.spring_product.view.model.ProductResponse;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;
    private final ModelMapper modelMapper;

    // List Products
    @GetMapping
    public ResponseEntity<List<ProductResponse>> getProducts() {
        List<ProductDTO> productsDTO = productService.getProducts();

        List<ProductResponse> responseList = productsDTO.stream()
                .map(dto -> modelMapper.map(dto, ProductResponse.class))
                .collect(Collectors.toList());

        return new ResponseEntity<>(responseList, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponse> getById(@PathVariable Integer id) {
        Optional<ProductDTO> productDTO = productService.getById(id);

        ProductResponse response = modelMapper.map(productDTO.get(), ProductResponse.class);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<ProductResponse> add(@RequestBody ProductRequest productRequest) {
        ProductDTO dto = modelMapper.map(productRequest, ProductDTO.class);

        ProductDTO savedDto = productService.add(dto);

        ProductResponse response = modelMapper.map(savedDto, ProductResponse.class);

        return new ResponseEntity<>(response, HttpStatus.CREATED); // Status 201
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        productService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT); // Status 204
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductResponse> update(@RequestBody ProductRequest productRequest, @PathVariable Integer id) {
        ProductDTO dto = modelMapper.map(productRequest, ProductDTO.class);

        ProductDTO updatedDto = productService.update(dto, id);

        ProductResponse response = modelMapper.map(updatedDto, ProductResponse.class);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}