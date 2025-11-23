package com.example.Capstone1_JPA.Service;

import com.example.Capstone1_JPA.Model.Category;
import com.example.Capstone1_JPA.Repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {
private final CategoryRepository categoriesRepo;

    public void addCategory(Category c){
        categoriesRepo.save(c);
    }

    public List<Category> getAll(){
        return categoriesRepo.findAll();
    }

    public boolean updateCate(Integer id,Category category){
        Category willUPD = categoriesRepo.getById(id);
        if(willUPD==null) return false;
        //-
        willUPD.setName(category.getName());
        categoriesRepo.save(willUPD);
        return true;
    }

    public boolean removeCategory(Integer id){
        Category cat = categoriesRepo.getById(id);
        if(cat==null) return false;
        categoriesRepo.delete(cat);
        return true;
    }
//==============================================================




}
