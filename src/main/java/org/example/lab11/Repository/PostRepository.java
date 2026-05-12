package org.example.lab11.Repository;

import jakarta.transaction.Transactional;
import org.example.lab11.Model.Post;
import org.example.lab11.Model.User;
import org.springframework.cglib.core.Local;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.awt.print.Pageable;
import java.time.LocalDate;
import java.util.Date;
import java.util.List;

public interface PostRepository extends JpaRepository<Post, Integer> {

    Post findPostById(Integer id);

    @Query("select p from Post p where p.userid=?1")
    List<Post> getPostByUserid(Integer id);

    @Query("select p from Post p where p.categoryid=?1")
    List<Post> getPostByCategoryid(Integer id);

    @Query("select p from Post p where p.title like %?1%")
    List<Post> getPostByTitleContaining(String title);

    @Query("select p from Post p where p.publish_date < ?1")
    List<Post> getPostBeforeDate(LocalDate date);

    @Query("select p from Post p where p.publish_date between ?1 and ?2")
    List<Post> getPostBetweenDate(LocalDate startDate, LocalDate endDate);

    @Query("select p from Post p where p.publish_date = ?1")
    List<Post> getTodayPosts(LocalDate date);


    @Query("SELECT p.userid FROM Post p GROUP BY p.userid ORDER BY COUNT(p.userid) DESC LIMIT 1")
    Integer getUserIdWithTheMostPosts();


    @Query("select p from Post p where p.id = ?1 and p.userid=?2")
    Post findPostByIdAndUserId(Integer id,Integer userid);

}
