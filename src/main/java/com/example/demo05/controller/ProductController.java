package com.example.demo05.controller;

import com.example.demo05.model.Product;
import com.example.demo05.repository.CategoryRepository;
import com.example.demo05.service.ProductService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import com.example.demo05.repository.ProductRepository;
import java.nio.file.*;

@Controller
public class ProductController {

    @Autowired
    private ProductService service;
    @Autowired
    ProductRepository repo;

    @Autowired
    private CategoryRepository categoryRepository;

    @GetMapping("/")
    public String listProducts(Model model){
        model.addAttribute("products", service.getAll());
        return "products";
    }

    @GetMapping("/create")
    public String createForm(Model model){
        model.addAttribute("product", new Product());
        model.addAttribute("categories", categoryRepository.findAll());
        return "create";
    }

    @PostMapping("/save")
    public String saveProduct(Product product,
                              @RequestParam("imageFile") MultipartFile file){

        try{
            if(!file.isEmpty()){

                String uploadDir="src/main/resources/static/images/";

                String fileName=file.getOriginalFilename();

                Path path=Paths.get(uploadDir+fileName);

                Files.write(path,file.getBytes());

                product.setImage("/images/"+fileName);
            }

        }catch(Exception e){
            e.printStackTrace();
        }

        service.save(product);

        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id){
        service.delete(id);
        return "redirect:/";
    }
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model){

        Product p = repo.findById(id).orElse(null);

        model.addAttribute("product", p);

        model.addAttribute("categories", categoryRepository.findAll());

        return "edit";
    }
}