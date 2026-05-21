package com.kl.spring_product.service;

import com.kl.spring_product.dto.ProductDTO;
import com.kl.spring_product.entity.Product;
import com.kl.spring_product.exception.ResourceNotFoundException;
import com.kl.spring_product.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final ModelMapper modelMapper;

    /**
     * Returns a list of products
     * @return List<Product>
     */
    public List<ProductDTO> getProducts() {

        List<Product> products = this.productRepository.findAll();

        return products.stream().map(product -> modelMapper.map(product, ProductDTO.class))
                .collect(Collectors.toList());
    }

    /**
     * Returns a Product found by id
     * @param id of the Product to be found
     * @return Returns the Product if found
     */
    public Optional<ProductDTO> getById(Integer id) {

        Optional<Product> product = this.productRepository.findById(id);

        if (product.isEmpty()) {
            throw new ResourceNotFoundException("Product id: " + id + "Not found");
        }

        ProductDTO productDTO = modelMapper.map(product.get(), ProductDTO.class);

        return Optional.of(productDTO);
    }

    /**
     * Method to add a Product to the list.
     * @param productDTO to be added
     * @return Returns the added Product
     */
    public ProductDTO add(ProductDTO productDTO) {

        Product product = modelMapper.map(productDTO, Product.class);
        this.productRepository.save(product);

        productDTO.setId(product.getId());

        return productDTO;
    }

    /**
     * Method to delete a Product from the list.
     * @param id id of the Product to be deleted
     */
    public void delete(Integer id) {

        Optional<Product> product = this.productRepository.findById(id);

        if (product.isEmpty()) {
            throw new ResourceNotFoundException("Product id: " + id + "Not found");
        }

        productRepository.deleteById(id);
    }

    /**
     * Method to update an existing Product.
     * @param productDTO new Product data
     * @param id id of the Product to be updated
     * @return Returns the updated Product
     */
    public ProductDTO update(ProductDTO productDTO, Integer id) {

        Optional<Product> existingProduct = this.productRepository.findById(id);

        if (existingProduct.isEmpty()) {
            throw new ResourceNotFoundException("Product id: " + id + " Not found");
        }

        Product productToUpdate = modelMapper.map(productDTO, Product.class);

        productToUpdate.setId(id);

        Product updatedProduct = productRepository.save(productToUpdate);

        return new ModelMapper().map(updatedProduct, ProductDTO.class);
    }
}