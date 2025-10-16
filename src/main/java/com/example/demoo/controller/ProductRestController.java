package com.example.demoo.controller;

import com.example.demoo.entity.Product;
import com.example.demoo.respository.ProductRespository;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "api/v1/products")
public class ProductRestController {
    @Autowired
    private ProductRespository productRespository;

    @RequestMapping(method = RequestMethod.GET)
    public List<Product> findAll() {
        List<Product> list = productRespository.findAll();
        return list;
    }

    @RequestMapping(method = RequestMethod.GET, path = "{id}")
    public Product getProduct(@PathVariable Long id) {
        Product product = productRespository.findById(id).get();
        return product;
    }

    @RequestMapping(method = RequestMethod.POST)
    public Product createProduct(@RequestBody Product product) {
        // validate
        System.out.println(product);
        Product savedProduct = productRespository.save(product);
        return savedProduct;
    }

    @RequestMapping(method = RequestMethod.PUT)
    public Product updateProduct(@RequestBody Product updateProduct, @PathVariable Long id) {
        Product existingProduct = productRespository.findById(id).get();
        if (existingProduct != null) {
            return null;
        }
        // validate
        System.out.println(updateProduct);
        Product savedProduct = productRespository.save(updateProduct);
        return savedProduct;
    }
}
