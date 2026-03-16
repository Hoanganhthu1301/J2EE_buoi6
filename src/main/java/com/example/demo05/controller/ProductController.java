package com.example.demo05.controller;

import com.example.demo05.model.Product;
import com.example.demo05.repository.CategoryRepository;
import com.example.demo05.repository.ProductRepository;
import com.example.demo05.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Controller
public class ProductController {

    @Autowired
    private ProductService productService;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @GetMapping({"/", "/products"})
    public String listProducts(Model model) {
        model.addAttribute("products", productService.getAllProducts());
        return "products";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/product/add")
    public String showCreateForm(Model model) {
        model.addAttribute("product", new Product());
        model.addAttribute("categories", categoryRepository.findAll());
        return "create";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/product/add")
    public String saveProduct(@ModelAttribute("product") Product product,
                              @RequestParam("imageFile") MultipartFile file) {

        try {
            if (!file.isEmpty()) {
                String uploadDir = "src/main/resources/static/images/";
                String fileName = file.getOriginalFilename();

                Path uploadPath = Paths.get(uploadDir);
                if (!Files.exists(uploadPath)) {
                    Files.createDirectories(uploadPath);
                }

                Path path = uploadPath.resolve(fileName);
                Files.write(path, file.getBytes());

                product.setImage("/images/" + fileName);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        productService.save(product);
        return "redirect:/products";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/product/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Product product = productRepository.findById(id).orElse(null);

        if (product == null) {
            return "redirect:/products";
        }

        model.addAttribute("product", product);
        model.addAttribute("categories", categoryRepository.findAll());
        return "edit";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/product/update")
    public String updateProduct(@ModelAttribute("product") Product product,
                                @RequestParam("imageFile") MultipartFile file) {

        try {
            if (!file.isEmpty()) {
                String uploadDir = "src/main/resources/static/images/";
                String fileName = file.getOriginalFilename();

                Path uploadPath = Paths.get(uploadDir);
                if (!Files.exists(uploadPath)) {
                    Files.createDirectories(uploadPath);
                }

                Path path = uploadPath.resolve(fileName);
                Files.write(path, file.getBytes());

                product.setImage("/images/" + fileName);
            } else {
                Product oldProduct = productRepository.findById(product.getId()).orElse(null);
                if (oldProduct != null) {
                    product.setImage(oldProduct.getImage());
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        productService.save(product);
        return "redirect:/products";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/product/delete/{id}")
    public String deleteProduct(@PathVariable Long id) {
        productService.delete(id);
        return "redirect:/products";
    }

    @GetMapping("/403")
    public String accessDenied() {
        return "403";
    }
}