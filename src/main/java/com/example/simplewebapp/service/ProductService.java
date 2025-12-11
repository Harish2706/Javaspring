package com.example.simplewebapp.service;

import com.example.simplewebapp.model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
@Service
public class ProductService {
    List<Product>products = new ArrayList<>(Arrays.asList(new Product(101,"Iphone",50000),
            new Product(102,"Iphone11",70000),
            new Product(103,"Iphone5",10000)));
    public List<Product> getProducts(){
       return products;
    }
    public Product getproductbyid(int prodid){
        return products.stream().filter(p -> p.getProdid() == prodid).findFirst().get();
    }
    public void addproduct(Product prod){
        products.add(prod);
    }
}
