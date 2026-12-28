package com.learning.inventory.model;

public class Product {

    private Long id;
    private String name;
    private Double price;
    private Integer quantity;
    private String category;

    public Product(){

    }
    public Product(Long id,String name, Double price,
                   Integer quantity,String category){
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.category = category;
    }

    public Long getId(){
        return id;

    }
    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getCategory(){
        return category;
    }

    public void setId(Long id){
        this.id = id;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setPrice(Double price){
        this.price = price;
    }
    public void setQuantity(Integer quantity){
        this.quantity = quantity;
    }
    public void setCategory(String category){
        this.category = category;
    }


}
