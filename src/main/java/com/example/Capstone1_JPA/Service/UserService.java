package com.example.Capstone1_JPA.Service;
import com.example.Capstone1_JPA.Model.MerchantStock;
import com.example.Capstone1_JPA.Model.Product;
import com.example.Capstone1_JPA.Model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;


@Service
@RequiredArgsConstructor
public class UserService {
//    ArrayList<User> users = new ArrayList<>();
//    private final MerchantStockService stockService;
//    private final ProductService productService;
//
//
//
//
//    public void addUser(User m){
//         users.add(m);}
//    public ArrayList<User> getAll(){return users;}
//    public boolean updateUser(String id, User m){
//        if(findIndexUser(id)==-1) return false;
//        users.set(findIndexUser(id),m);
//        return true;
//    }
//    public boolean removeUser(String id){
//        if(findIndexUser(id)==-1) return false;
//        users.remove(findIndexUser(id));
//        return true;
//    }
//
////==============================================================
//
//
//
//
//    public int findIndexUser(String id){
//        for(int i=0;i<users.size();i++)if(users.get(i).getId().equals(id)) return i;
//        return -1;
//    }
//
//
//
//    public Map<String, Timer> timers = new HashMap<>();
//
//    public String lockStock(String prodID, int quantity,String userID){
//        int index=-1;
//        for(int i=0;i<stockService.merchantStocks.size();i++)if(stockService.merchantStocks.get(i).getProductID().equals(prodID)){index=i; break;}
//        if(index==-1) return "product not found in merchant stock";
//
//        if(stockService.merchantStocks.get(index).getStock()==0) return "out of stock";
//        if(stockService.merchantStocks.get(index).getStock()<quantity) return "stock is less than quantity";
//
//        MerchantStock ms = stockService.merchantStocks.get(index);
//        ms.setStock(ms.getStock()-quantity);
//        //-
//        Timer t = new Timer();
//        timers.put(userID, t);
//        t.schedule(new TimerTask() {
//            @Override
//            public void run() {
//                ms.setStock(ms.getStock() + quantity);
//                System.out.println("Times out");
//                timers.remove(t);
//            }
//        }, 20 * 1000);
//        return "waiting for pay..";  }
//
//    public String BuyProduct(String userID,String prodID,int quantity){
//        if(findIndexUser(userID)==-1) return "user not found";
//        Product product = new Product(-1,"",0.0,"");
//        for(Product p: productService.products)if(p.getId().equals(prodID)){product=p;}
//        if(product.getId().equals("-1")) return "product not found";
//        double price = product.getPrice()*quantity;
//
//        users.get(findIndexUser(userID)).setBalance(users.get(findIndexUser(userID)).getBalance()-price);
//        if(timers.get(userID)!=null){
//        Timer timer = timers.get(userID);
//        timer.cancel();
//        timer.purge();
//        timers.remove(timer);}
//        return "paid successfully";
//    }
//
//    public double luckWheel(String id){
//        if(findIndexUser(id)==-1) return -1;
//        Random random = new Random();
//        int chance = random.nextInt(100);
//        //chance of 4% to win a prize
//        if(chance==5)  {users.get(findIndexUser(id)).setBalance(users.get(findIndexUser(id)).getBalance()+5); return 5;}
//        if(chance==10) {users.get(findIndexUser(id)).setBalance(users.get(findIndexUser(id)).getBalance()+10); return 10;}
//        if(chance==15) {users.get(findIndexUser(id)).setBalance(users.get(findIndexUser(id)).getBalance()+15); return 15;}
//        if(chance==20) {users.get(findIndexUser(id)).setBalance(users.get(findIndexUser(id)).getBalance()+20); return 20;}
//
//        return 0;
//    }
//
//
//    public String sharingProduct(ArrayList<String> IDs,String prodID){
//        if(productService.findIndex(prodID)==-1) return "the product not found";
//        for(String id:IDs) if(findIndexUser(id)==-1) return "a user not found";
//
//    double price= productService.products.get(productService.findIndex(prodID)).getPrice();
//    double devidePrice = price/IDs.size();
//    for(String id:IDs) if(users.get(findIndexUser(id)).getBalance()<devidePrice) return "a user does not have enough balance..";
//
//    for(String id:IDs) users.get(findIndexUser(id)).setBalance(users.get(findIndexUser(id)).getBalance()-devidePrice);
//
//       if(stockService.takeStock(1,prodID))
//        return "product is owned by the group successfully :)";
//        return "merchant stock of product id #"+prodID+" is not created yet";
//    }
//
//    public String rentProduct(String productID,String userID){
//        if(findIndexUser(userID)==-1) return "User not found";
//        if(productService.findIndex(productID)==-1) return "product not found";
//        Product product = productService.products.get(findIndexUser(productID));
//
//        double price = product.getPrice();
//        if(price<60) return "product is not for rent";
//
//        if(price<200){
//            price = price * 0.2;
//            users.get(findIndexUser(userID)).setBalance(users.get(findIndexUser(userID)).getBalance()-price);
//            stockService.takeStock(1,productID);
//            return "Rented successfully by 20% of it's price"; }//rent 20%
//        price = price * 0.1;
//        users.get(findIndexUser(userID)).setBalance(users.get(findIndexUser(userID)).getBalance()-price);
//        stockService.takeStock(1,productID);
//        return "Rented successfully by 10% of it's price"; //rent 10% of total price
//
//    }

}
