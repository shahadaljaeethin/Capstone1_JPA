package com.example.Capstone1_JPA.Model;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor

@Data
@AllArgsConstructor
@Table(name = "Merchant_Stock")
public class MerchantStock {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @NotEmpty(message = "fill product id of this Merchant-Stock")
    private Integer productID;
    @NotEmpty(message = "fill merchant id of this Merchant-Stock")
    private Integer merchantID;
    @Min(value = 10,message = "stock minimum is 10")
    @Column(columnDefinition = "int not null")
    private Integer stock;

}
