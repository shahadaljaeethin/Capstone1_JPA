package com.example.Capstone1_JPA.Model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
@Table(name = "Userss")
@Data
@AllArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Size(min=6,message="username minimum length is 6")
    @Column(columnDefinition = "varchar(30) not null unique")
    private String username;
    @Pattern(regexp = "^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z0-9]{7,20}$")
    @Column(columnDefinition = "varchar(60) not null") //since it saved as hash (too long)
    private String password;

    @Email(message = "Invalid email address")
    @Column(columnDefinition = "varchar(40) not null unique")
    private String email;
    @Pattern(regexp = "^(admin|customer)$")
    @Column(columnDefinition = "varchar(8)  not null") //check(role='admin' or role='customer')
    private String role;
    @Positive(message = "balance amount must be in positive number")
    @Column(columnDefinition = "decimal not null")
    private Double balance;

}
