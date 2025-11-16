package com.example.buildingmshop.service;
import com.example.buildingmshop.entity.Shop;
import com.example.buildingmshop.exception.ConflictException;
import com.example.buildingmshop.exception.NotFoundException;
import com.example.buildingmshop.exception.BusinessValidationException;
import com.example.buildingmshop.repository.ShopRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
@Transactional
public class ShopService {
    @Autowired
    private ShopRepository shopRepository;

    public Shop createShop(Shop shop) {
        if (shopRepository.existsByEmail(shop.getEmail())) {
            throw new ConflictException("Shop", "email", shop.getEmail());
        }
        return shopRepository.save(shop);
    }


    public Shop updateShop(Long id,Shop updatedShop) {
        shopRepository.findById(id).
                orElseThrow(() -> new NotFoundException("Shop", "id", id));
        return shopRepository.save(updatedShop);
    }


    public void deleteShop(Long id) {
        Shop shop = shopRepository.findById(id).
                orElseThrow(() -> new NotFoundException("Shop", "id", id));
        if (shop.getIsDeleted()) {
            throw new BusinessValidationException("Shop", "delete", "shop is already deleted");
        }
        shop.setIsActive(false);
        shop.setIsDeleted(true);

        shopRepository.save(shop);
    }

    public Shop getShop(Long shopId) {
        return shopRepository.findById(shopId).orElseThrow(() -> new NotFoundException("Shop", "id", shopId));
    }
}
