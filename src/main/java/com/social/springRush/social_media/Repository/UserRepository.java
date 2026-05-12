package com.social.springRush.social_media.Repository;

import com.social.springRush.social_media.Entity.User;
import jakarta.persistence.Id;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
