package com.example.Capstone1_JPA.Controller;
import com.example.Capstone1_JPA.Api.ApiResponse;

import com.example.Capstone1_JPA.Model.Product;
import com.example.Capstone1_JPA.Service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/v1/product")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping("/add")
    public ResponseEntity<?> add(@RequestBody @Valid Product p, Errors errors){
        if(errors.hasErrors())
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());

        if(productService.addProduct(p))
        return ResponseEntity.status(200).body(new ApiResponse("Product added"));
        return ResponseEntity.status(400).body(new ApiResponse("Category not found"));

    }

    @GetMapping("/get")
    public ResponseEntity<?> getAll(){
        return ResponseEntity.status(200).body(productService.getAll());
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> update(@PathVariable Integer id,@RequestBody @Valid Product p, Errors errors){
        if(errors.hasErrors())
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());

        if(!productService.updateProduct(id, p))
            return ResponseEntity.status(400).body(new ApiResponse("Product not found"));

        return ResponseEntity.status(200).body(new ApiResponse("Updated"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable Integer id){
        if(!productService.removeProduct(id))
            return ResponseEntity.status(400).body(new ApiResponse("Product not found"));

        return ResponseEntity.status(200).body(new ApiResponse("Deleted"));
    }
}
