package org.example.lab11.Controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.lab11.ApiResponse.ApiException;
import org.example.lab11.ApiResponse.ApiResponse;
import org.example.lab11.Model.Comment;
import org.example.lab11.Service.CommentService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/comments")
@RequiredArgsConstructor
public class CommentController {

    private final CommentService commentService;

    @GetMapping("/get")
    public List<Comment> getComments(){
        return commentService.getComments();
    }

    @PostMapping("/add")
    public ResponseEntity<?> addComment(@RequestBody @Valid Comment comment, Errors errors){
        if(errors.hasErrors()){
           return ResponseEntity.status(400).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }
        commentService.addComment(comment);
        return ResponseEntity.status(200).body(new ApiResponse("Comment added"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateComment(@PathVariable Integer id, @RequestBody @Valid Comment comment, Errors errors){
        if(errors.hasErrors()){
            return ResponseEntity.status(400).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }
        commentService.updateComment(id,comment);
        return ResponseEntity.status(200).body(new ApiResponse("Comment updated"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteComment(@PathVariable Integer id){
        commentService.deleteComment(id);
        return ResponseEntity.status(200).body(new ApiResponse("Comment deleted"));
    }

    @GetMapping("/get-comment-post/{id}")
    public ResponseEntity<?> getCommentsByPostId(@PathVariable Integer id){
        if(commentService.getCommentForPost(id).isEmpty())
            return ResponseEntity.status(400).body(new ApiResponse("No comments found for this post"));
        return ResponseEntity.status(200).body(commentService.getCommentForPost(id));
    }

    @GetMapping("/get-user-comment/{id}")
    public ResponseEntity<?> getUserComments(@PathVariable Integer id){
        if(commentService.getUserComments(id).isEmpty())
            return ResponseEntity.status(400).body(new ApiResponse("No comments found for this user"));
        return ResponseEntity.status(200).body(commentService.getUserComments(id));
    }

    @DeleteMapping("/delete-user-comment/{postid}/{userid}")
    public ResponseEntity<?> deleteUserComments(@PathVariable Integer postid,@PathVariable Integer userid){
        commentService.deleteUserComments(postid,userid);
        return ResponseEntity.status(200).body(new ApiResponse("User comment deleted"));
    }


}
