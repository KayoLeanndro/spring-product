package com.kl.spring_product.service;

import com.kl.spring_product.dto.ProductDTO;
import com.kl.spring_product.entity.Product;
import com.kl.spring_product.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    /**
     * Returns a list of products
     * @return List<Product>
     */
    public List<ProductDTO> getProducts () {
        return productRepository.findAll();
    }

    /**
     * Returns a Product found by id
     * @param id of the Product to be found
     * @return Returns the Product if found
     */
    public Optional<ProductDTO> getById(Integer id) {
        return productRepository.findById(id);
    }

    /**
     * Method to add a Product to the list.
     * @param product to be added
     * @return Returns the added Product
     */
    public Product add(ProductDTO product){
        return productRepository.save(product);
    }

    /**
     * Method to delete a Product from the list.
     * @param productId id of the Product to be deleted
     */
    public void delete(Integer productId){
        productRepository.deleteById(productId);
    }

    /**
     * Method to update an existing Product.
     * @param product new Product data
     * @param id id of the Product to be updated
     * @return Returns the updated Product
     */
    public Product update(ProductDTO product, Integer id) {
        product.setId(id);
        return productRepository.save(product);
    }
}