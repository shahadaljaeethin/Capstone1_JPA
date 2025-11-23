package com.example.Capstone1_JPA.Controller;

import com.example.Capstone1_JPA.Api.ApiResponse;
import com.example.Capstone1_JPA.Model.MerchantStock;
import com.example.Capstone1_JPA.Service.MerchantStockService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/v1/merchant-stock")
@RequiredArgsConstructor
public class MerchantStockController {

    private final MerchantStockService stockService;

    @PostMapping("/add")
    public ResponseEntity<?> add(@RequestBody @Valid MerchantStock s, Errors errors){
        if(errors.hasErrors())
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());

        if(stockService.addMerchantStock(s))
        return ResponseEntity.status(200).body(new ApiResponse("Merchant stock added"));
        return ResponseEntity.status(400).body(new ApiResponse("Product or Merchant not found"));
    }

    @GetMapping("/get")
    public ResponseEntity<?> getAll(){
        return ResponseEntity.status(200).body(stockService.getAll());
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> update(@PathVariable Integer id, @RequestBody @Valid MerchantStock s, Errors errors){
        if(errors.hasErrors())
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());

        if(!stockService.updateMerchantStock(id, s))
            return ResponseEntity.status(400).body(new ApiResponse("Stock not found"));

        return ResponseEntity.status(200).body(new ApiResponse("Updated"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable Integer id){
        if(!stockService.removeMerchantStock(id))
            return ResponseEntity.status(400).body(new ApiResponse("Stock not found"));

        return ResponseEntity.status(200).body(new ApiResponse("Deleted"));
    }
}
