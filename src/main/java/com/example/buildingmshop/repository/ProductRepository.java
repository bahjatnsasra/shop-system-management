package com.example.buildingmshop.repository;
import com.example.buildingmshop.entity.Product;
import com.example.buildingmshop.entity.Shop;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ProductRepository extends JpaRepository<Product, Long>{
    Product findProductByBarcode(String barcode);
    Boolean existsByBarcodeAndShop_IdAndIsDeletedFalse(String barcode, Long shop);
}
