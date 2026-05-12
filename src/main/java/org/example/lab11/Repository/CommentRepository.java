package org.example.lab11.Repository;

import jakarta.transaction.Transactional;
import org.example.lab11.Model.Comment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment,Integer> {

    Comment findCommentById(Integer id);

    @Query("select c from Comment c where c.postid=?1")
    List<Comment> getCommentByPostId(Integer id);

    @Query("select c from Comment c where c.userid=?1")
    List<Comment> getUserComments(Integer id);

    @Query("select c from Comment c where c.postid=?1 and c.userid=?2")
    Comment getCommentByPostIdAndUserId(Integer postid,Integer userid);

    @Transactional
    @Modifying
    @Query("delete from Comment c where c.postid=?1 and c.userid=?2")
    int deleteByUserId(Integer postid,Integer userid);
}
