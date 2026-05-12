package com.social.springRush.social_media.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Builder;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.springframework.boot.context.properties.bind.DefaultValue;

import java.time.LocalDateTime;
import java.util.Date;

@Data
@Entity
public class Post {
    @Id
     @GeneratedValue(strategy = GenerationType.IDENTITY)
   private Long id;
   private String authorName;


    @NotBlank(message = "Content cannot be empty")
    @Size(max = 280, message = "Content should not exceed 280 characters")
  private  String content;


    @CreationTimestamp
    private LocalDateTime createdAt;

  private  boolean isDeleted=false;

}
