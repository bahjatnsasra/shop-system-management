package com.example.buildingmshop.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.buildingmshop.entity.Shop;

import java.util.Optional;

public interface ShopRepository extends JpaRepository<Shop, Long> {
    boolean existsByEmail(String email);
    Optional<Shop> findByIdAndIsDeletedFalse(Long shopId);
}
