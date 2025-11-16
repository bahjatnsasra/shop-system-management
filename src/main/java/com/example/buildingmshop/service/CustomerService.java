package com.example.buildingmshop.service;


import com.example.buildingmshop.entity.Customer;
import com.example.buildingmshop.entity.Shop;
import com.example.buildingmshop.exception.ConflictException;
import com.example.buildingmshop.exception.NotFoundException;
import com.example.buildingmshop.repository.CustomerRepository;
import com.example.buildingmshop.repository.ShopRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class CustomerService {
    @Autowired
    private CustomerRepository customerRepository;
    @Autowired
    private ShopRepository shopRepository;

    public Customer createCustomer(Customer customer, Long  shopId) {
        String name  = customer.getName();
        Shop shop = shopRepository.findById(shopId).orElseThrow(
                () -> new NotFoundException("Shop", shopId)
        );
        customer.setShop(shop);
        if(customerRepository.existsByName(name)){
            throw new ConflictException("Customer", "name", name);
        }
        return customerRepository.save(customer);
    }

    public void deleteCustomer(Long  customerId) {
        Customer deletedCustomer = customerRepository.findById(customerId).orElseThrow(
                () -> new NotFoundException("Customer", customerId)
        );
        deletedCustomer.setIsDeleted(true);
        customerRepository.save(deletedCustomer);
    }

    public Customer getCustomer(Long  customerId) {
        return customerRepository.findById(customerId).orElseThrow(
                () -> new NotFoundException("Customer", customerId)
        );
    }

    public List<Customer> getAllCustomers(Long  shopId) {
        Shop shop = shopRepository.findById(shopId).orElseThrow(
                () -> new NotFoundException("Shop", shopId)
        );

        return shop.getCustomers();
    }
}
