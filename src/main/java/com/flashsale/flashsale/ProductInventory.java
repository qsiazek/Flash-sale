package com.flashsale.flashsale;

import java.util.List;
import java.util.ArrayList;

public class ProductInventory {

    //tworzenie listy produktów
    private List<Product> products= new ArrayList<>();
    // pobieranie
    public void addProduct(Product product1){
        products.add(product1);
    }



    public List<Product> getAllProducts() {
        return products;
    }

    public Product findProductsById(int id){
        for(Product product : products)
        {
           if(product.getId()==id){
               return product;
           }
        }
        return null;


    }
    Product product1 = new Product(int quantity);

    public int decreaseAvalible(int avalible){
        product1.getAvailability()= product1.getAvailability() - quantity
        return avalible;
    }




}
