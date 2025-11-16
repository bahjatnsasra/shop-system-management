package com.example.buildingmshop.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.util.List;

@Entity
@Table(name = "products")
public class Product extends BaseEntity {

    @NotBlank(message = "Product name is required")
    @Size(min = 2, max = 100, message = "Product name must be between 2 and 100 characters")
    @Column(name = "name", nullable = false, length = 100)
    private String name;


    @Column(name = "barcode", length = 50)
    private String barcode;

    @NotNull(message = "Cost price is required")
    @Positive(message = "Cost price must be positive")
    @Column(name = "cost_price", nullable = false, precision = 10, scale = 2)
    private BigDecimal costPrice;

    @NotNull(message = "Profit  is required")
    @Column(name = "profit", nullable = false, precision = 5, scale = 2)
    private BigDecimal profit;

    @NotNull(message = "Selling price is required")
    @Positive(message = "Selling price must be positive")
    @Column(name = "selling_price", nullable = false, precision = 10, scale = 2)
    private BigDecimal sellingPrice;

    @NotNull(message = "Stock quantity is required")
    @Column(name = "stock_quantity", nullable = false)
    private Integer stockQuantity = 0;

    @Column(name = "min_stock_level")
    private Integer minStockLevel = 0;

    @Column(name = "unit", length = 20)
    private String unit; // e.g., "pieces", "kg", "m", "liters"

    // Relationships
    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "shop_id", nullable = false)
    private Shop shop;

    @OneToMany(mappedBy = "product", fetch = FetchType.LAZY)
    private List<OrderItem> orderItems;

    // Constructors
    public Product() {}

    public Product(String name, BigDecimal costPrice, BigDecimal profit, Shop shop) {
        this.name = name;
        this.costPrice = costPrice;
        this.profit = profit;
        this.shop = shop;
        calculateSellingPrice();
    }

    // Business Logic
    public void calculateSellingPrice() {
        if (costPrice != null && profit != null) {
            this.sellingPrice = costPrice.add(profit);
        }
    }


    public boolean isLowStock() {
        return stockQuantity <= minStockLevel;
    }

    @JsonProperty("shopId")
    public Long getShopId() {
        return shop != null ? shop.getId() : null;
    }
    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }


    public String getBarcode() { return barcode; }
    public void setBarcode(String barcode) { this.barcode = barcode; }


    public BigDecimal getCostPrice() { return costPrice; }
    public void setCostPrice(BigDecimal costPrice) {
        this.costPrice = costPrice;
        calculateSellingPrice();
    }

    public BigDecimal getProfit() { return profit; }
    public void setprofit(BigDecimal profit) {
        this.profit = profit;
        calculateSellingPrice();
    }

    public BigDecimal getSellingPrice() { return sellingPrice; }
    public void setSellingPrice(BigDecimal sellingPrice) { this.sellingPrice = sellingPrice; }

    public Integer getStockQuantity() { return stockQuantity; }
    public void setStockQuantity(Integer stockQuantity) { this.stockQuantity = stockQuantity; }

    public Integer getMinStockLevel() { return minStockLevel; }
    public void setMinStockLevel(Integer minStockLevel) { this.minStockLevel = minStockLevel; }

    public String getUnit() { return unit; }
    public void setUnit(String unit) { this.unit = unit; }


    public Shop getShop() { return shop; }
    public void setShop(Shop shop) { this.shop = shop; }

    public List<OrderItem> getOrderItems() { return orderItems; }
    public void setOrderItems(List<OrderItem> orderItems) { this.orderItems = orderItems; }
}