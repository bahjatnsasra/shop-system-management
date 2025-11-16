package com.example.buildingmshop.controller;
import com.example.buildingmshop.entity.Customer;
import com.example.buildingmshop.entity.Product;
import com.example.buildingmshop.entity.Shop;
import com.example.buildingmshop.service.ShopService;
import com.example.buildingmshop.service.CustomerService;
import com.example.buildingmshop.service.ProductService;



import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/shops")
@CrossOrigin(origins = "*")
public class ShopController {
    @Autowired
    private ShopService shopService;
    @Autowired
    private CustomerService  customerService;
    @Autowired
    private ProductService  productService;

    @PostMapping
    public ResponseEntity<Shop> createShop(@Valid @RequestBody Shop shop) {
        Shop createdShop = shopService.createShop(shop);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdShop);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Shop> updateShop(@PathVariable Long id, @Valid @RequestBody Shop updatedShop) {
        Shop shop = shopService.updateShop(id,updatedShop);
        return ResponseEntity.status(HttpStatus.CREATED).body(shop);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteShop(@PathVariable Long id) {
        shopService.deleteShop(id);
        return ResponseEntity.ok(String.format("Shop with id: %d has been deleted", id));
    }


    @PostMapping("/{shopId}/customers")
    public ResponseEntity<Customer> addCustomer(@Valid @RequestBody Customer customer, @PathVariable Long  shopId) {
        Customer newCustomer = customerService.createCustomer(customer, shopId);
        return ResponseEntity.status(HttpStatus.CREATED).body(newCustomer);
    }

    @GetMapping("/{shopId}/customers")
    public ResponseEntity<List<Customer>> getAllCustomers(@PathVariable Long shopId) {
        List<Customer> allCustomer = customerService.getAllCustomers(shopId);
        return ResponseEntity.status(HttpStatus.OK).body(allCustomer);
    }


    @GetMapping("/{shopId}")
    public ResponseEntity<Shop> getAllShops(@PathVariable Long shopId) {
        Shop shop = shopService.getShop(shopId);
        return ResponseEntity.status(HttpStatus.OK).body(shop);
    }

    @PostMapping("/{shopId}/products")
    public ResponseEntity<Product> addProduct(@Valid @RequestBody Product product, @PathVariable Long  shopId) {
        Product newProduct = productService.createProduct(product, shopId);
        return ResponseEntity.status(HttpStatus.CREATED).body(newProduct);
    }

    @GetMapping("/{shopId}/products")
    public ResponseEntity<List<Product>> getAllProduct(@PathVariable Long shopId) {
        List<Product> allProducts = productService.getAllProduct(shopId);
        return ResponseEntity.status(HttpStatus.OK).body(allProducts);
    }

    @PutMapping("/{shopId}/products")
    public ResponseEntity<Product> updateProduct(@Valid @RequestBody Product product, @PathVariable Long shopId) {
        Product updatedProduct = productService.updateProduct(shopId, product);
        return ResponseEntity.status(HttpStatus.CREATED).body(updatedProduct);
    }

}
