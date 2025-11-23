package com.example.Capstone1_JPA.Service;

import com.example.Capstone1_JPA.Model.Merchant;
import com.example.Capstone1_JPA.Model.MerchantStock;
import com.example.Capstone1_JPA.Model.Product;
import com.example.Capstone1_JPA.Repository.MerchantRepository;
import com.example.Capstone1_JPA.Repository.MerchantStockRepository;
import com.example.Capstone1_JPA.Repository.ProductRepository;
import jakarta.persistence.criteria.CriteriaBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MerchantService {
    private final ProductService productService;
    private final MerchantStockService stockService;
    private final MerchantRepository merchRepo;
    private final ProductRepository productRepository;
    private final MerchantStockRepository merchantStockRepository;
    //
    //
    public void addMerchant(Merchant m){
        merchRepo.save(m);
    }
    public List<Merchant> getAll(){return merchRepo.findAll();}


    public boolean updateMerchant(Integer id, Merchant m){
        Merchant merchant = merchRepo.getById(id);
        if(merchant==null) return false;
        merchant.setName(m.getName());
        merchRepo.save(merchant);
        return true;
    }

    public boolean removeMerchant(Integer id){
        Merchant merchant= merchRepo.getById(id);
        if(merchant==null) return false;
        merchRepo.delete(merchant);
        return true;
    }
//============================================================


    public boolean marketing(Integer prodID,Integer mID){
        Merchant m=merchRepo.getById(mID);
        if(m==null) return false;

        Product product = productRepository.getById(prodID);
        if(product==null) return false;
        //-

        Product replace = new Product();
        replace.setCategoryID(product.getCategoryID());
        replace.setPrice(product.getPrice());
        replace.setName(product.getName());
        productRepository.delete(product);
        productRepository.save(replace);
              return true;
    }

    public boolean addStockToMerchant(Integer productID, Integer merchantID, int amount){

        List<MerchantStock> merchantStocks = merchantStockRepository.findAll();
        for (MerchantStock ms : merchantStocks) {
            if (ms.getProductID().equals(productID) && ms.getMerchantID().equals(merchantID)) {
                ms.setStock(ms.getStock() + amount);
                merchantStockRepository.save(ms);
                return true;
            }}
        return false;
    }

}
