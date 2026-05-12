package org.example.lab11.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "Name can not be empty")
    @Size(min = 5, max = 30, message = "Name should be from 5 to 30 characters long")
    @Column(columnDefinition = "varchar(30) not null")
    private String username;

    @Email(message = "Email is not valid")
    @Size(max = 30, message = "Email can not be more then 30 character ")
    @Column(columnDefinition = "varchar(30) unique")
    private String email;

    @NotEmpty(message = "Password can not be empty")
    @Size(max = 30, message = "Password can not be more then 30 character")
    @Column(columnDefinition = "varchar(30) not null")
    @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$")
    private String password;

    @Column(columnDefinition = "datetime default current_timestamp",insertable = false)
    private LocalDate registration_date;
}