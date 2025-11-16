package com.example.buildingmshop.service;


import com.example.buildingmshop.entity.Product;
import com.example.buildingmshop.entity.Shop;
import com.example.buildingmshop.exception.BusinessValidationException;
import com.example.buildingmshop.exception.ConflictException;
import com.example.buildingmshop.exception.NotFoundException;
import com.example.buildingmshop.repository.ProductRepository;
import com.example.buildingmshop.repository.ShopRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ProductService {
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private ShopRepository shopRepository;

    public Product createProduct(Product product, Long shopId) {
        String barcode = product.getBarcode();
        Shop shop = shopRepository.findByIdAndIsDeletedFalse(shopId).orElseThrow(
                () -> new NotFoundException("Shop","id", shopId)
        );
        if(barcode != null && productRepository.existsByBarcodeAndShop_IdAndIsDeletedFalse(barcode,shopId)){
            throw new ConflictException("product","barcode",barcode);
        }
        product.setShop(shop);
        return productRepository.save(product);
    }


    public Product updateProduct(Long shopId,Product updatedProduct) {

        Long productId = updatedProduct.getId();

        Product existingProduct = productRepository.findById(productId)
                .orElseThrow(() -> new NotFoundException("Product", productId));

        if (!existingProduct.getShop().getId().equals(shopId)) {
            throw new BusinessValidationException("Product", "update",
                    "product does not belong to this shop");
        }

        return productRepository.save(updatedProduct);
    }


//    public Product getProduct(String barcode) {
//        if(!productRepository.existsByBarcode(barcode)){
//            throw new NotFoundException("product","barcode",barcode);
//        }
//        return productRepository.findProductByBarcode(barcode);
//    }


    public List<Product> getAllProduct(Long shopId) {
        Shop shop = shopRepository.findById(shopId).orElseThrow(() -> new NotFoundException("Shop", "Id", shopId));
        return shop.getProducts();
    }

}
