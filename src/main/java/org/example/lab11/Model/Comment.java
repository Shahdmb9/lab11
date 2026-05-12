package org.example.lab11.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Comment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @NotEmpty(message = "Comment content can not be empty")
    @Column(columnDefinition = "varchar(200) not null")
    private String content;
    @NotNull(message = "User id can not be empty")
    @Column(columnDefinition = "int not null")
    private Integer userid;
    @NotNull(message = "Post id can not be empty")
    @Column(columnDefinition = "int not null")
    private Integer postid;
    @Column(columnDefinition = "datetime default current_timestamp",insertable = false)
    private LocalDate comment_date;
}
