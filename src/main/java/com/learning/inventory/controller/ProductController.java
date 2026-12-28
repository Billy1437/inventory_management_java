package com.learning.inventory.controller;


import com.learning.inventory.model.Product;
import com.learning.inventory.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;




@RestController


public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService){
        this.productService = productService;
    }

    @GetMapping("/api/products")
    public List<Product> getProducts(){
        return productService.getProducts();
    }

    @GetMapping("/api/products/count")
    public Integer getCount(){
        return (productService.getProducts()).size();
    }

    @GetMapping("/api/products/name")
    public String getName(){
        return "T-Shirt";
    }


    @GetMapping("/api/products/sample")
    public Product getSample(){
        return new Product(1L,"Shirt",10000.0,24, "soot kyel");
    }
//
    @GetMapping("/api/products/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id){
        Product product = productService.getProductByid(id);

        if(product == null){
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(product);

    }
//this is search by parameter
//    @GetMapping("/api/products/search")
//    public List<Product> searchProducts(@RequestParam String category){
////        first list of producsts
//        List<Product> results = new ArrayList<>();
//
//        for(Product product : products){
//            if(product.getCategory().equalsIgnoreCase(category)){
//                results.add(product);
//            }
//        }
//        return results;
//
//    }

    @PostMapping("/api/products")
    public ResponseEntity<Product> createProduct(@RequestBody Product product){
        Product createdProduct = productService.createProduct(product);

        return ResponseEntity.status(HttpStatus.CREATED).body(createdProduct);

    }

    @PutMapping("/api/products/{id}")
    public ResponseEntity<Product> EditProduct(@PathVariable Long id, @RequestBody Product updatedProduct){
        Product product = productService.editProduct(id, updatedProduct);
        if(product == null){
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(product);
    }

    @DeleteMapping("/api/products/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id){
        boolean deleted = productService.deleteProduct(id);
        if(!deleted){
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();

    }






}
