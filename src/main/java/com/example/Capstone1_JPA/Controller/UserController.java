package com.example.Capstone1_JPA.Controller;
import com.example.Capstone1_JPA.Api.ApiResponse;

import com.example.Capstone1_JPA.Model.User;
import com.example.Capstone1_JPA.Service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
//
//    @PostMapping("/add")
//    public ResponseEntity<?> add(@RequestBody @Valid User u, Errors errors){
//        if(errors.hasErrors())
//            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
//
//        userService.addUser(u);
//        return ResponseEntity.status(200).body(new ApiResponse("User added"));
//    }
//
//    @GetMapping("/get")
//    public ResponseEntity<?> getAll(){
//        return ResponseEntity.status(200).body(userService.getAll());
//    }
//
//    @PutMapping("/update/{id}")
//    public ResponseEntity<?> update(@PathVariable String id,@RequestBody @Valid User u, Errors errors){
//        if(errors.hasErrors())
//            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
//
//        if(!userService.updateUser(id, u))
//            return ResponseEntity.status(400).body(new ApiResponse("User not found"));
//
//        return ResponseEntity.status(200).body(new ApiResponse("Updated"));
//    }
//
//    @DeleteMapping("/delete/{id}")
//    public ResponseEntity<?> delete(@PathVariable String id){
//        if(!userService.removeUser(id))
//            return ResponseEntity.status(400).body(new ApiResponse("User not found"));
//
//        return ResponseEntity.status(200).body(new ApiResponse("Deleted"));
//    }
//
//    @PutMapping("/rent/{productID}/{userID}")
//    public ResponseEntity<?> rentProduct(@PathVariable String productID,@PathVariable String userID){
//        String message = userService.rentProduct(productID,userID);
//        if(message.startsWith("Rented"))
//        return ResponseEntity.status(200).body(message);
//        return ResponseEntity.status(400).body(new ApiResponse(message));
//    }
//
//    @PostMapping("/sharing product/{prodID}")
//    public ResponseEntity<?> sharingProduct(@PathVariable String prodID,@RequestBody ArrayList<String> IDs){
//        String message = userService.sharingProduct(IDs,prodID);
//        if(message.equals("product is owned by the group successfully :)")) return ResponseEntity.status(200).body(new ApiResponse(message));
//        return ResponseEntity.status(400).body(new ApiResponse(message));
//    }
//    @GetMapping("/luck wheel/{id}")
//    public ResponseEntity<?> luckWheel(@PathVariable String id){
//        double result = userService.luckWheel(id);
//        if(result==-1) return ResponseEntity.status(400).body(new ApiResponse("user not found"));
//        if(result==0) return ResponseEntity.status(200).body(new ApiResponse("you missed the prize today :( but don't give up tomorrow"));
//         return ResponseEntity.status(200).body(new ApiResponse("Congratulations!! "+result+"SR added to your balance!"));
//    }
//
//    @PutMapping("/lock/{usrID}/{pdID}/{quantity}")
//    public ResponseEntity<?> lockStock(@PathVariable String pdID,@PathVariable String usrID,@PathVariable int quantity){
//     String message =   userService.lockStock(pdID,quantity,usrID);
//     if(message.equals("waiting for pay.."))
//       return ResponseEntity.status(200).body(new ApiResponse(message));
//     return ResponseEntity.status(400).body(new ApiResponse(message));
//    }
//    @PutMapping("/pay locked stocked/{userID}/{pdID}/{quant}")
//    public ResponseEntity<?> pay(@PathVariable String userID, @PathVariable String pdID, @PathVariable int quant){
//       String message =  userService.BuyProduct(userID,pdID,quant);
//       if(message.equals("paid successfully")) return ResponseEntity.status(200).body(message);
//        return ResponseEntity.status(400).body(message);
//    }
}
