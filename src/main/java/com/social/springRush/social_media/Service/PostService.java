package com.social.springRush.social_media.Service;

import UserDto.UserRequestDto;
import com.social.springRush.social_media.Entity.Post;
import com.social.springRush.social_media.Entity.User;
import com.social.springRush.social_media.PostDto.PostRequestDto;
import com.social.springRush.social_media.PostDto.PostResponseDto;
import com.social.springRush.social_media.Repository.PostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PostService {
    @Autowired
    PostRepository postRepository;


    public Post convertToPost(PostRequestDto postRequestDto){
        Post post=new Post();
        post.setAuthorName(postRequestDto.getAuthorName());
        post.setContent(postRequestDto.getContent());
        return post;
    }
    public PostResponseDto convertToPostResponse(Post post){
        PostResponseDto postResponseDto=new PostResponseDto();
        postResponseDto.setAuthorName(post.getAuthorName());
        postResponseDto.setContent(post.getContent());
        postResponseDto.setCreatedAt(post.getCreatedAt());
        return postResponseDto;
    }
    public Post createPost(PostRequestDto postRequestDto){
        Post post=convertToPost(postRequestDto);

        return postRepository.save(post);
    }
    public List<PostResponseDto> getPosts(){
        List<Post> posts=postRepository.findAll();
        List<PostResponseDto> postResponseDtos=posts.stream().filter(post->!post.isDeleted()).map(p->convertToPostResponse(p)).toList();
        return postResponseDtos;
    }
    public String deleteUser(Long id){
        Post post=postRepository.findById(id).orElse(null);
        if(post.equals(null)){
            return "no user found";
        }
        post.setDeleted(true);
        postRepository.save(post);
        return "user deleted successfully";
    }
}
