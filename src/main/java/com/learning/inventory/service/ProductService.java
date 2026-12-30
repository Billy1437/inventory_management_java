package com.learning.inventory.service;

import com.learning.inventory.exception.ProductNotFoundException;
import com.learning.inventory.model.Product;
import com.learning.inventory.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;



@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository){
        this.productRepository = productRepository;
    }
    private Long nextId = 4L;


    private final List<Product> products = new ArrayList<>(List.of(

            new Product(1L, "T-Shirt", 15000.0, 20, "Clothing"),
            new Product(2L, "Jeans", 35000.0, 10, "Clothing"),
            new Product(3L, "Sneakers", 45000.0, 5, "Shoes")

    ));


    public List<Product> getProducts(){
        return productRepository.findAll();
    }

    public Product getProductByid(Long id){
        for (Product product : products){
            if(product.getId().equals(id)){
                return product;
            }
        }
        throw new ProductNotFoundException(id);

    }


    public Product createProduct(Product product){
        product.setId(null);
        return productRepository.save(product);
    }

    public Product editProduct(Long id, Product updatedProduct){
        Product product = getProductByid(id);



        product.setName(updatedProduct.getName());
        product.setCategory(updatedProduct.getCategory());
        product.setPrice(updatedProduct.getPrice());
        product.setQuantity(updatedProduct.getQuantity());
        return product;


    }

    public void deleteProduct(Long id){
        Product product = getProductByid(id);

        products.remove(product);

    }


    public List<Product> getProductsByCategory(String category){
        return productRepository.findByCategory(category);
    }



}
