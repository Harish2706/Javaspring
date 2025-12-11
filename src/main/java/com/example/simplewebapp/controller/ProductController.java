package com.example.simplewebapp.controller;

import com.example.simplewebapp.model.Product;
import com.example.simplewebapp.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
public class ProductController {
    @Autowired
    ProductService service;

    @GetMapping("/products")
    public List<Product> getProducts() {
        return service.getProducts();
    }

    @GetMapping("/products/{prodid}")
    public Product getproductbyid(@PathVariable int prodid) {
        return service.getproductbyid(prodid);
    }

    @PostMapping("/products")
    public void addproduct(@RequestBody Product prod) {
        System.out.println(prod);
        service.addproduct(prod);
    }

    @PutMapping("/products")
    public void updateproduct(@RequestBody Product prod) {

        service.updateproduct(prod);
    }

    @DeleteMapping("/products/{prodid}")
    public void deleteprodbyid(@PathVariable  int prodid){
        service.deleteproduct(prodid);
    }
}
