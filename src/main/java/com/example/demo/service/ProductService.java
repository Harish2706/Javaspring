package com.example.demo.service;

import com.example.demo.model.Product;
import com.example.demo.repository.Productrepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class ProductService {
    @Autowired
    Productrepo repo;
//    List<Product>products = new ArrayList<>(Arrays.asList(new Product(101,"Iphone",50000),
//            new Product(102,"Iphone11",70000),
//            new Product(103,"Iphone5",10000)));
    public List<Product> getProducts(){
       return repo.findAll();
    }
    public Product getproductbyid(int prodid){
        return repo.findById(prodid).orElse(new Product());
    }
    public void addproduct(Product prod){
        repo.save(prod);
    }

    public void updateproduct(Product prod) {
       repo.save(prod);
    }

    public void deleteproduct(int prodid) {
      repo.deleteById(prodid);
    }
}
