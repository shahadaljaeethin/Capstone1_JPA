package com.example.Capstone1_JPA.Controller;


import com.example.Capstone1_JPA.Api.ApiResponse;
import com.example.Capstone1_JPA.Model.Merchant;
import com.example.Capstone1_JPA.Service.MerchantService;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/merchant")
@RequiredArgsConstructor
public class MerchantController {

    private final MerchantService merchantService;

    @PostMapping("/add")
    public ResponseEntity<?> add(@RequestBody @Valid Merchant m, Errors errors){
        if(errors.hasErrors())
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());

        merchantService.addMerchant(m);
        return ResponseEntity.status(200).body(new ApiResponse("Merchant added"));
    }

    @GetMapping("/get")
    public ResponseEntity<?> getAll(){
        return ResponseEntity.status(200).body(merchantService.getAll());
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> update(@PathVariable Integer id, @RequestBody @Valid Merchant m, Errors errors){
        if(errors.hasErrors())
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());

        if(!merchantService.updateMerchant(id, m))
            return ResponseEntity.status(400).body(new ApiResponse("Merchant not found"));

        return ResponseEntity.status(200).body(new ApiResponse("Updated"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable Integer id){
        if(!merchantService.removeMerchant(id))
            return ResponseEntity.status(400).body(new ApiResponse("Merchant not found"));

        return ResponseEntity.status(200).body(new ApiResponse("Deleted"));
    }


    @PutMapping("/market/{pdID}/{mID}")
    public ResponseEntity<?> marketing(@PathVariable Integer pdID, @PathVariable Integer mID){
        if(merchantService.marketing(pdID,mID))
            return ResponseEntity.status(200).body(new ApiResponse("product ID#"+pdID+" got marketed"));
        return ResponseEntity.status(400).body(new ApiResponse("there is no product with ID#"+pdID));

    }

    @PutMapping("/add-stock/{productID}/{merchantID}/{amount}")
    public ResponseEntity<?> addStock(
            @PathVariable Integer productID,@PathVariable Integer merchantID,@PathVariable int amount){
            if (!merchantService.addStockToMerchant(productID, merchantID, amount))
            return ResponseEntity.status(400).body(new ApiResponse("product or merchant not found"));
        return ResponseEntity.status(200).body(new ApiResponse("Stock increased successfully"));
    }

}
