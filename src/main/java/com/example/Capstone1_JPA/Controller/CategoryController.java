package com.example.Capstone1_JPA.Controller;


import com.example.Capstone1_JPA.Api.ApiResponse;
import com.example.Capstone1_JPA.Model.Category;
import com.example.Capstone1_JPA.Service.CategoryService;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/category")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @PostMapping("/add")
    public ResponseEntity<?> add(@RequestBody @Valid Category c, Errors errors){
        if(errors.hasErrors())
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());

        categoryService.addCategory(c);
        return ResponseEntity.status(200).body(new ApiResponse("Category added"));
    }

    @GetMapping("/get")
    public ResponseEntity<?> getAll(){
        return ResponseEntity.status(200).body(categoryService.getAll());
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> update(@PathVariable Integer id, @RequestBody @Valid Category c, Errors errors){
        if(errors.hasErrors())
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());

        if(!categoryService.updateCate(id, c))
            return ResponseEntity.status(400).body(new ApiResponse("Category not found"));

        return ResponseEntity.status(200).body(new ApiResponse("Updated"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable Integer id){
        if(!categoryService.removeCategory(id))
            return ResponseEntity.status(400).body(new ApiResponse("Category not found"));

        return ResponseEntity.status(200).body(new ApiResponse("Deleted"));
    }
}
