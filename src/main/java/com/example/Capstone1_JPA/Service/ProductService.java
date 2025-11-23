package com.example.Capstone1_JPA.Service;

import com.example.Capstone1_JPA.Model.Category;
import com.example.Capstone1_JPA.Model.Merchant;
import com.example.Capstone1_JPA.Model.Product;
import com.example.Capstone1_JPA.Repository.CategoryRepository;
import com.example.Capstone1_JPA.Repository.MerchantRepository;
import com.example.Capstone1_JPA.Repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;
    private final CategoryRepository categoriesRepo;



    public boolean addProduct(Product p){
        Category category = categoriesRepo.getById(p.getCategoryID());
        if(category==null) return false;

    productRepository.save(p);
    return true;
       }


    public List<Product> getAll(){return productRepository.findAll();}
    public boolean updateProduct(Integer id, Product p){
        Product pr = productRepository.getById(id);
        if(pr==null) return false;
        pr.setName(p.getName());
        pr.setPrice(p.getPrice());
        pr.setCategoryID(p.getCategoryID());
        productRepository.save(pr);
        return true;
    }
    public boolean removeProduct(Integer id){
    Product pr = productRepository.getById(id);
        if(pr==null) return false;

        productRepository.delete(pr);
        return true;
    }





}
