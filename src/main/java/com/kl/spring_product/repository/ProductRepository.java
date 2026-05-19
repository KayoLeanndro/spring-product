package com.kl.spring_product.repository;

import com.kl.spring_product.exception.ResourceNotFoundException;
import com.kl.spring_product.models.Product;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class ProductRepository {

    private List<Product> products = new ArrayList<>();
    private Integer lastId = 0;

    /**
     * Returns a list of Products
     * @return List<Product>
     */
    public List<Product> getProducts(){
        return this.products;
    }

    /**
     * Returns a Product found by id
     * @param id of the Product to be found
     * @return Returns the Product if found
     */
    public Optional<Product> getById(Integer id) {
        return products.stream().filter(product -> Objects.equals(product.getId(), id)).findFirst();
    }

    /**
     * Method to add a Product to the list.
     * @param product to be added
     * @return Returns the added Product
     */
    public Product add(Product product){
        ++this.lastId;
        product.setId(this.lastId);
        products.add(product);
        return product;
    }

    /**
     * Method to delete a Product from the list.
     * @param productId id of the Product to be deleted
     */
    public void delete(Integer productId){
        Product existingProduct = getById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        this.products.removeIf(product -> Objects.equals(product.getId(), existingProduct.getId()));
    }

    /**
     * Method to update an existing Product.
     * @param product new Product data
     * @param id id of the Product to be updated
     * @return Returns the updated Product
     */
    public Product update(Product product, Integer id) {
        Product existingProduct = getById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        updateDataProductHelper(existingProduct, product);

        return existingProduct;
    }

    private void updateDataProductHelper(Product existingProduct, Product newProduct) {
        existingProduct.setName(newProduct.getName());
        existingProduct.setQuantity(newProduct.getQuantity());
        existingProduct.setValue(newProduct.getValue());
        existingProduct.setObservation(newProduct.getObservation());
    }
}