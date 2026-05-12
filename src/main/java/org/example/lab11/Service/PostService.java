package org.example.lab11.Service;


import lombok.RequiredArgsConstructor;
import org.example.lab11.ApiResponse.ApiException;
import org.example.lab11.Model.Category;
import org.example.lab11.Model.Post;
import org.example.lab11.Model.User;
import org.example.lab11.Repository.CategoryRepository;
import org.example.lab11.Repository.PostRepository;
import org.example.lab11.Repository.UserRepository;
import org.springframework.boot.servlet.filter.OrderedFormContentFilter;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.awt.print.Pageable;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PostService {

    private final PostRepository postRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;
    private final OrderedFormContentFilter formContentFilter;

    public List<Post> getPosts(){
        return postRepository.findAll();
    }

    public void addPost(Post post){
        User user=userRepository.findUserById(post.getUserid());
        Category category=categoryRepository.findCategoryById(post.getCategoryid());
        if(user==null){
            throw new ApiException("User not found");
        }
        if(category==null){
            throw new ApiException("Category not found");
        }
        postRepository.save(post);
    }

    public void deletePost(Integer id){
        Post post = postRepository.findPostById(id);
        if(post == null){
            throw new ApiException("Post not found");
        }
        postRepository.delete(post);
    }

    public void updatePost(Integer id,Post post){
        Post oldPost = postRepository.findPostById(id);
        Category category=categoryRepository.findCategoryById(post.getCategoryid());
        if(category==null){
            throw new ApiException("Category not found");
        }
        if(oldPost == null){
            throw new ApiException("Post not found");
        }
        oldPost.setTitle(post.getTitle());
        oldPost.setContent(post.getContent());
        oldPost.setCategoryid(post.getCategoryid());
        postRepository.save(oldPost);
    }

    //extra

    public List<Post> getPostsByUserid(Integer id){
        User user=userRepository.findUserById(id);
        if(user==null){
            throw new ApiException("User not found");
        }
        return postRepository.getPostByUserid(id);
    }

    public List<Post> getPostsByCategoryid(Integer id){
        Category category=categoryRepository.findCategoryById(id);
        if(category==null){
            throw new ApiException("Category not found");
        }
        return postRepository.getPostByCategoryid(id);
    }

    public List<Post> getPostsByTitle(String title){
        return postRepository.getPostByTitleContaining(title);
    }

    public List<Post> getPostsBeforeDate(LocalDate date){
        return postRepository.getPostBeforeDate(date);
    }

    public List<Post> getPostBetweenDate(LocalDate startDate, LocalDate endDate){
        if(startDate.isAfter(endDate)){
            throw new ApiException("Start date must be before end date");
        }
        return postRepository.getPostBetweenDate(startDate, endDate);
    }

    public List<Post> getTodayPosts(LocalDate date){
        return postRepository.getTodayPosts(date);
    }

    public User getUserWithTheMostPosts(){
        Integer userId =postRepository.getUserIdWithTheMostPosts();
        User user= userRepository.findUserById(userId);
        return user;
    }

    public void updateUserPost(Integer userid,Integer postid,Post post){
        Post oldPost=postRepository.findPostByIdAndUserId(userid,postid);
        if(oldPost==null){
            throw new ApiException("this post is not yours");
        }
        oldPost.setTitle(post.getTitle());
        oldPost.setContent(post.getContent());
        oldPost.setCategoryid(post.getCategoryid());
        postRepository.save(oldPost);
    }



}
