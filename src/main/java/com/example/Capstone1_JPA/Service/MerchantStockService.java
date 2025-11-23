package com.example.Capstone1_JPA.Service;

import com.example.Capstone1_JPA.Model.Merchant;
import com.example.Capstone1_JPA.Model.MerchantStock;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
@Service
public class MerchantStockService {

//    public ArrayList<MerchantStock> merchantStocks = new ArrayList<>();
//
//
//    public void addMerchantStock(MerchantStock m){merchantStocks.add(m);}
//    public ArrayList<MerchantStock> getAll(){return merchantStocks;}
//    public boolean updateMerchantStock(String id, MerchantStock m){
//        if(findIndex(id)==-1) return false;
//        merchantStocks.set(findIndex(id),m);
//        return true;
//    }
//    public boolean removeMerchantStock(String id){
//        if(findIndex(id)==-1) return false;
//        merchantStocks.remove(findIndex(id));
//        return true;
//    }
//
////-==================-
//    public  int findIndex(String id){
//        for(int i=0;i<merchantStocks.size();i++)if(merchantStocks.get(i).getId().equals(id)) return i;
//        return -1;
//    }
//
//    public boolean restock(int quantity,String id){
//        if(findIndex(id)==-1) return false;
//        merchantStocks.get(findIndex(id)).setStock(merchantStocks.get(findIndex(id)).getStock()+quantity);
//        return true;
//    }
//
//    public boolean takeStock(int quantity,String prodID){
//        int index=-1;
//        for(int i=0;i<merchantStocks.size();i++)if(merchantStocks.get(i).getProductID().equals(prodID))index=i;
//        if(index==-1) return false;
//        merchantStocks.get(index).setStock(merchantStocks.get(index).getStock()-quantity);
//
//        return true;
//    }
//
//
//
//

//
}
