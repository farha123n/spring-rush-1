package com.social.springRush.social_media.PostDto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Date;

@Data
public class PostResponseDto {
    private  String authorName;


    @NotBlank(message = "Content cannot be empty")
    @Size(max = 280, message = "Content should not exceed 280 characters")
    private   String content;
    private  LocalDateTime createdAt;
}
