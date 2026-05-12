package org.example.lab11.Service;


import lombok.RequiredArgsConstructor;
import org.example.lab11.ApiResponse.ApiException;
import org.example.lab11.Model.Category;
import org.example.lab11.Model.Comment;
import org.example.lab11.Model.Post;
import org.example.lab11.Model.User;
import org.example.lab11.Repository.CommentRepository;
import org.example.lab11.Repository.PostRepository;
import org.example.lab11.Repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentService {

    final private CommentRepository commentRepository;
    final private UserRepository userRepository;
    final private PostRepository postRepository;

    public List<Comment> getComments(){
        return commentRepository.findAll();
    }

    public void addComment(Comment comment){
        User user=userRepository.findUserById(comment.getUserid());
        Post post=postRepository.findPostById(comment.getPostid());
        if(user==null){
            throw new ApiException("User not found");
        }
        if(post==null){
            throw new ApiException("post not found");
        }
        commentRepository.save(comment);
    }

    public void deleteComment(Integer id){
        Comment comment=commentRepository.findCommentById(id);
        if(comment==null){
            throw new ApiException("Comment not found");
        }
        commentRepository.delete(comment);
    }

    public void updateComment(Integer id,Comment comment){
        Comment oldComment=commentRepository.findCommentById(id);
        if(oldComment==null){
            throw new ApiException("Comment not found");
        }
        oldComment.setContent(comment.getContent());
        commentRepository.save(oldComment);
    }

    //extra
    public List<Comment> getCommentForPost(Integer id){
        return commentRepository.getCommentByPostId(id);
    }

    public List<Comment> getUserComments(Integer id){
        return commentRepository.getUserComments(id);
    }

    //delete user comment for post
    public void deleteUserComments(Integer postId,Integer userId){
        Comment comment=commentRepository.getCommentByPostIdAndUserId(postId,userId);
        if(comment == null)
            throw new ApiException("User dose not have comment in this post");

        commentRepository.deleteByUserId(postId,userId);
    }
}
