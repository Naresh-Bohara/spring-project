package com.bwa.springbootproject.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.bwa.springbootproject.model.Product;
import com.bwa.springbootproject.repository.ProductRepository;
import com.bwa.springbootproject.service.ProductService;

@Service
public class ProductServiceImpl implements ProductService {
	
	 @Autowired
	 private ProductRepository productRepo;

	@Override
	public String loadProductsFromAPI() {
        RestTemplate temp = new RestTemplate();
        Product[] products = temp.getForObject("https://fakestoreapi.com/products", Product[].class);
        
        if (products != null) {
            productRepo.saveAll(List.of(products));
            return "Products loaded successfully!";
        } else {
            return "Failed to fetch products from API.";
        }
    }

}
