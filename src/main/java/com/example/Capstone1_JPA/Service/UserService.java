package com.example.Capstone1_JPA.Service;
import com.example.Capstone1_JPA.Model.MerchantStock;
import com.example.Capstone1_JPA.Model.Product;
import com.example.Capstone1_JPA.Model.User;
import com.example.Capstone1_JPA.Repository.MerchantRepository;
import com.example.Capstone1_JPA.Repository.MerchantStockRepository;
import com.example.Capstone1_JPA.Repository.ProductRepository;
import com.example.Capstone1_JPA.Repository.UserRepository;
import jakarta.persistence.criteria.CriteriaBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;


@Service
@RequiredArgsConstructor
public class UserService {
    private final MerchantRepository merchRepo;
    private final MerchantStockRepository merchantStockRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final MerchantStockService stockService;



    public void addUser(User m){
        userRepository.save(m);
      }
    public List<User> getAll(){return userRepository.findAll();}


    public boolean updateUser(Integer id, User m){
       User user = userRepository.getById(id);
       if(user==null) return false;
       user.setUsername(m.getUsername());
       user.setRole(m.getRole());
       user.setBalance(m.getBalance());
       user.setEmail(m.getEmail());
       user.setPassword(m.getPassword());
       userRepository.save(user);
        return true;
    }
    public boolean removeUser(Integer id){
        User user = userRepository.getById(id);
        if(user==null) return false;
        userRepository.delete(user);
        return true;
    }

//==============================================================





    public Map<Integer, Timer> timers = new HashMap<>();

    public String lockStock(Integer prodID, int quantity,Integer userID){

        List<MerchantStock> merchantStocks = merchantStockRepository.findAll();
        for (MerchantStock ms : merchantStocks) {
            if (ms.getProductID()==prodID ) {
                if(ms.getStock()==0) return "out of stock";
                if(ms.getStock()<quantity) return "stock is less than quantity";
                ms.setStock(ms.getStock()-quantity);
                merchantStockRepository.save(ms);


                Timer t = new Timer();
                timers.put(userID, t);
                t.schedule(new TimerTask() {
                    @Override
                    public void run() {
                        System.out.println("Times out");
                        ms.setStock(ms.getStock() + quantity);
                        merchantStockRepository.save(ms);
                        timers.remove(t);
                    }
                }, 20 * 1000);
                return "waiting for pay..";

            }}  return "product not found in merchant stock";


         }

    public String BuyProduct(Integer userID,Integer prodID,int quantity){
        User user = userRepository.getById(userID);
        if(user==null) return "user not found";

        Product product = productRepository.getById(prodID);
        if(product==null) return "product not found";

        double price = product.getPrice()*quantity;
        double balance = user.getBalance();
        if(balance<price) return "balance not enough";

        user.setBalance(balance-price);
        userRepository.save(user);

        if(timers.get(userID)!=null){
        Timer timer = timers.get(userID);
        timer.cancel();
        timer.purge();
        timers.remove(timer);}

        return "paid successfully";
    }

    public double luckWheel(Integer id){
        User user = userRepository.getById(id);
        if(user==null) return -1;
        Random random = new Random();
        int chance = random.nextInt(100);

        //chance of 4% to win a prize
        if(chance==5)  {user.setBalance(user.getBalance()+5);  userRepository.save(user); return 5;}
        if(chance==10) {user.setBalance(user.getBalance()+10); userRepository.save(user); return 10;}
        if(chance==15) {user.setBalance(user.getBalance()+15); userRepository.save(user); return 15;}
        if(chance==20) {user.setBalance(user.getBalance()+20); userRepository.save(user); return 20;}

        return 0;
    }


    public String sharingProduct(ArrayList<Integer> IDs,Integer prodID){
        Product pr = productRepository.getById(prodID);
        if(pr==null) return "the product not found";
        ArrayList<User> sharingGroup = new ArrayList<>();
        for(Integer id:IDs)
        {sharingGroup.add(userRepository.getById(id));}
        for(User user:sharingGroup)
        {if(user==null) return "a user not found";}


    double price= pr.getPrice();
    double devidePrice = price/sharingGroup.size();
        for(User user:sharingGroup)
            if(user.getBalance()<devidePrice) return "a user does not have enough balance..";
        if(stockService.takeStock(1,prodID)) {
            for (User user : sharingGroup) {
                user.setBalance(user.getBalance() - devidePrice);
                userRepository.save(user);
            }
            return "product is owned by the group successfully :)";

        }
        return "merchant stock of product id #"+prodID+" is not created yet";

    }

    public String rentProduct(Integer productID,Integer userID){
        User user = userRepository.getById(userID);
        if(user==null) return "User not found";
        Product product = productRepository.getById(productID);
        if(product==null) return "product not found";


        double price = product.getPrice();
        if(price<60) return "product is not for rent";

        if(price<200){
            price = price * 0.2;
            if(price>user.getBalance()) return "balance not enough";

            user.setBalance(user.getBalance()-price);
            stockService.takeStock(1,productID);
            userRepository.save(user);
            return "Rented successfully by 20% of it's price"; }//rent 20%

         price = price * 0.1;
        if(price>user.getBalance()) return "balance not enough";
        user.setBalance(user.getBalance()-price);
        stockService.takeStock(1,productID);
        userRepository.save(user);
        return "Rented successfully by 10% of it's price"; //rent 10% of total price

    }

}
