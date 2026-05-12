package org.example.lab11.Model;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @NotNull(message = "Category id can not be empty")
    @Column(columnDefinition = "int")
    private Integer categoryid;

    @Size(min = 5,message = "Title should be at least 5 characters long")
    @Column(columnDefinition = "varchar(30) not null ")
    private String title;

    @Size(min = 30,message = "Content should be at least 30 characters long")
    private String content;

    @NotNull(message = "userid name can not be empty")
    @Column(columnDefinition = "int not null")
    private Integer userid;

    @Column(columnDefinition = "datetime default current_timestamp",insertable = false)
    private LocalDate publish_date;
}
