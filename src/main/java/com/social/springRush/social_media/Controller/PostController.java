package com.social.springRush.social_media.Controller;

import com.social.springRush.social_media.Entity.Post;
import com.social.springRush.social_media.PostDto.PostRequestDto;
import com.social.springRush.social_media.PostDto.PostResponseDto;
import com.social.springRush.social_media.Service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/posts")
@RestController
public class PostController {
    @Autowired
    PostService postService;

    @PostMapping("/")
    public Post createPost(@RequestBody PostRequestDto postRequestDto){
      return  postService.createPost(postRequestDto);
    }
    @GetMapping("/")
    public List<PostResponseDto> getAllPost(){
        return postService.getPosts();
    }
    @PutMapping("/{id}")
    public String deleteUser(@PathVariable Long id){
        return postService.deleteUser(id);
    }
}
