package com.kl.spring_product.services;

import com.kl.spring_product.models.Product;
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
    public List<Product> getProducts () {
        return productRepository.findAll();
    }

    /**
     * Returns a Product found by id
     * @param id of the Product to be found
     * @return Returns the Product if found
     */
    public Optional<Product> getById(Integer id) {
        return productRepository.findById(id);
    }

    /**
     * Method to add a Product to the list.
     * @param product to be added
     * @return Returns the added Product
     */
    public Product add(Product product){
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
    public Product update(Product product, Integer id) {
        product.setId(id);
        return productRepository.save(product);
    }
}