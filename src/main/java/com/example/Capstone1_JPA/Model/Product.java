package com.example.Capstone1_JPA.Model;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor

@Data
@AllArgsConstructor
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Size(min=4,message="product name minimum length is 4")
    @Column(columnDefinition = "varchar(30) not null")
    private String name;
    @Positive(message = "Price must be a positive number")
    @Column(columnDefinition = "decimal not null")
    private Double price;
    @NotEmpty(message = "Enter the category id")
    private Integer categoryID;
}
