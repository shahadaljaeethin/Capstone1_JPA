package com.example.Capstone1_JPA.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
@Data
@AllArgsConstructor
public class Merchant {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "fill merchant name")
    @Size(min=4,message="merchant's name minimum length is 4")
    @Column(columnDefinition = "varchar(25) not null")
    private String name;
}
