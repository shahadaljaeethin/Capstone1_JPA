package com.example.Capstone1_JPA.Service;

import com.example.Capstone1_JPA.Model.Category;
import com.example.Capstone1_JPA.Model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
@Service
public class ProductService {
    ArrayList<Product> products = new ArrayList<>();
    //-
//    public void addProduct(Product p){
//       products.add(0,p);}
//    public ArrayList<Product> getAll(){return products;}
//    public boolean updateProduct(String id, Product p){
//        if(findIndex(id)==-1) return false;
//        products.set(findIndex(id),p);
//        return true;
//    }
//    public boolean removeProduct(String id){
//        if(findIndex(id)==-1) return false;
//        products.remove(findIndex(id));
//        return true;
//    }
//
//
//    //----------------------------
//    public int findIndex(String id){
//        for(int i=0;i<products.size();i++)if(products.get(i).getId().equals(id)) return i;
//        return -1;
//    }



}
