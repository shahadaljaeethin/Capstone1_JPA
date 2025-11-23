package com.example.Capstone1_JPA.Service;

import com.example.Capstone1_JPA.Model.Merchant;
import com.example.Capstone1_JPA.Model.MerchantStock;
import com.example.Capstone1_JPA.Model.Product;
import com.example.Capstone1_JPA.Repository.MerchantRepository;
import com.example.Capstone1_JPA.Repository.MerchantStockRepository;
import com.example.Capstone1_JPA.Repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
@Service
@RequiredArgsConstructor
public class MerchantStockService {
    private final MerchantRepository merchRepo;
    private final MerchantStockRepository merchantStockRepository;
    private final ProductRepository productRepository;

    public boolean addMerchantStock(MerchantStock m){
    Merchant merch = merchRepo.getById(m.getMerchantID());
    if(merch==null) return false;
        Product pr = productRepository.getById(m.getProductID());
        if(pr==null) return false;

        merchantStockRepository.save(m);
        return true;
    }


    public List<MerchantStock> getAll(){
        return merchantStockRepository.findAll();
    }

    public boolean updateMerchantStock(Integer id, MerchantStock m){
    MerchantStock ms = merchantStockRepository.getById(id);
    if(null==ms) return false;
    Product pr = productRepository.getById(m.getProductID());
    if(pr==null) return false;
    ms.setStock(m.getStock());
    ms.setMerchantID(m.getMerchantID());
    ms.setProductID(m.getProductID());
        merchantStockRepository.save(ms);
        return true;
    }

    public boolean removeMerchantStock(Integer id){
    MerchantStock ms = merchantStockRepository.getById(id);
    if(ms==null) return false;
        merchantStockRepository.delete(ms);
        return true;
    }

//-==================-


    public boolean restock(int quantity,Integer id){
        MerchantStock ms = merchantStockRepository.getById(id);
        if(ms==null) return false;
        ms.setStock(ms.getStock()+quantity);
        merchantStockRepository.save(ms);
        return true;
    }

    public boolean takeStock(int quantity,Integer prodID){
        Product product = productRepository.getById(prodID);
        if(product==null) return false;

        List<MerchantStock>merchantStocks = merchantStockRepository.findAll();
        for (MerchantStock ms : merchantStocks) {
            if (ms.getProductID()==prodID) {
                ms.setStock(ms.getStock() + quantity);
                merchantStockRepository.save(ms);
                return true;
            }}
        return false;
    }






}
