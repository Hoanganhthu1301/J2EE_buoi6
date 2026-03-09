package com.example.demo05.service;

import com.example.demo05.model.Product;
import com.example.demo05.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repo;

    public List<Product> getAll(){
        return repo.findAll();
    }

    public void save(Product p){
        repo.save(p);
    }

    public Product getById(Long id){
        return repo.findById(id).orElse(null);
    }

    public void delete(Long id){
        repo.deleteById(id);
    }
}