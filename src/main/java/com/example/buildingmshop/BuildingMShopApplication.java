package com.example.buildingmshop;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class BuildingMShopApplication {

    public static void main(String[] args) {
        SpringApplication.run(BuildingMShopApplication.class, args);
    }

}
