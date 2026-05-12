package org.example.lab11.Controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.lab11.ApiResponse.ApiException;
import org.example.lab11.ApiResponse.ApiResponse;
import org.example.lab11.Model.Post;
import org.example.lab11.Service.PostService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/api/v1/posts")
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;

    @GetMapping("/get")
    public List<Post> getPosts(){
        return postService.getPosts();
    }


    @PostMapping("/add")
    public ResponseEntity<?> addPost(@RequestBody @Valid Post post, Errors errors){
        if(errors.hasErrors()){
           return ResponseEntity.status(400).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }
        postService.addPost(post);
        return ResponseEntity.status(200).body(new ApiResponse("Post added"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updatePost(@PathVariable Integer id,@RequestBody @Valid Post post,Errors errors){
        if(errors.hasErrors()){
            return ResponseEntity.status(400).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }
        postService.updatePost(id,post);
        return ResponseEntity.status(200).body(new ApiResponse("Post updated"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deletePost(@PathVariable Integer id){
        postService.deletePost(id);
        return ResponseEntity.status(200).body(new ApiResponse("Post deleted"));
    }

    @GetMapping("/get-user-posts/{id}")
    public ResponseEntity<?> getPostsByUserid(@PathVariable Integer id){
        if(postService.getPostsByUserid(id).isEmpty())
            return ResponseEntity.status(400).body(new ApiResponse("No posts found for this user"));
       return ResponseEntity.status(200).body(postService.getPostsByUserid(id));
    }

    @GetMapping("/get-category-posts/{id}")
    public ResponseEntity<?> getPostsByCategoryid(@PathVariable Integer id){
        if(postService.getPostsByCategoryid(id).isEmpty())
            return ResponseEntity.status(400).body(new ApiResponse("No posts found for this category"));
       return ResponseEntity.status(200).body(postService.getPostsByCategoryid(id));
    }

    @GetMapping("/get-title-posts/{title}")
    public ResponseEntity<?> getPostsByTitle(@PathVariable String title){
        if(postService.getPostsByTitle(title).isEmpty())
            return ResponseEntity.status(400).body(new ApiResponse("No posts found for this title"));
       return ResponseEntity.status(200).body(postService.getPostsByTitle(title));
    }

    @GetMapping("/get-post-before-date/{date}")
    public ResponseEntity<?> getPostBeforeDate(@PathVariable LocalDate date){
        if(postService.getPostsBeforeDate(date).isEmpty())
            return ResponseEntity.status(400).body(new ApiResponse("No posts found before this date"));
        return ResponseEntity.status(200).body(postService.getPostsBeforeDate(date));
    }

    @GetMapping("/get-post-between-date/{startDate}/{endDate}")
    public ResponseEntity<?> getPostBetweenDate(@PathVariable LocalDate startDate, @PathVariable LocalDate endDate){
        if(postService.getPostBetweenDate(startDate, endDate).isEmpty())
            return ResponseEntity.status(400).body(new ApiException("No posts found between these dates"));
        return ResponseEntity.status(200).body(postService.getPostBetweenDate(startDate, endDate));
    }

    @GetMapping("/get-today-posts")
    public ResponseEntity<?> getTodayPosts(){
        if(postService.getTodayPosts(LocalDate.now()).isEmpty())
            return ResponseEntity.status(400).body(new ApiResponse("No posts found for today"));
        return ResponseEntity.status(200).body(postService.getTodayPosts(LocalDate.now()));
    }

    @GetMapping("/get-user-with-most-posts")
    public ResponseEntity<?> getUserWithTheMostPosts(){
        return ResponseEntity.status(200).body(postService.getUserWithTheMostPosts());
    }

    @PutMapping("/update-user-post/{userid}/{postid}")
    public ResponseEntity<?> updateUserPost(@PathVariable Integer userid,@PathVariable Integer postid,@RequestBody @Valid Post post,Errors errors){
        if(errors.hasErrors()){
            return ResponseEntity.status(400).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }
        postService.updateUserPost(userid,postid,post);
        return ResponseEntity.status(200).body(new ApiResponse("Post updated"));

    }
}
