package com.baitapRestful.demobaitaprestful.controller;

import com.baitapRestful.demobaitaprestful.entity.Product;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("products")
public class ProductController {
    @GetMapping
    public ResponseEntity<String> getProducts(@RequestParam String idProduct) {
        return ResponseEntity.ok("Product ID: " + idProduct);
    }

    @PostMapping
    public ResponseEntity<String> addProduct(@RequestParam String nameProduct, @RequestParam String desc) {
        return ResponseEntity.ok("Product Name: " + nameProduct + " - " + desc);
    }

    @GetMapping("/{idProduct}")
    public ResponseEntity<String> getDetailProducts(@PathVariable String idProduct) {
        return ResponseEntity.ok("Detail products: " + idProduct);
    }

    @DeleteMapping("/{idProduct}")
    public ResponseEntity<Product> deleteProduct(@PathVariable String idProduct, @RequestParam String nameProduct) {
        Product product = new Product();
        product.setIdProduct(idProduct);
        product.setNameProduct(nameProduct);
        return ResponseEntity.ok(product);
    }

    @PutMapping
    public ResponseEntity<Product> updateProduct(@RequestBody Product product) {
        return ResponseEntity.ok(product);
    }
}
