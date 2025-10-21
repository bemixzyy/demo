package com.example.demoo.repository;

import com.example.demoo.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findProductsByPriceBetween(double startPrice, double endPrice);

    @Query (value = "select * from products where status = 1",  nativeQuery = true)
    List<Product> findActiveProduct();

    @Query(value = "select * from products where name like %:product%",  nativeQuery = true)
    List<Product> searchProductByName(@Param("product") String name);
}
