package com.example.demoo.respository;

import com.example.demoo.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.web.bind.annotation.RestController;

@RestController
public interface ProductRespository extends JpaRepository<Product, Long> {

}
