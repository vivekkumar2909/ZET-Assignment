package com.example.demo;

import jakarta.persistence.*;
import jakarta.validation.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.web.bind.annotation.*;

import java.lang.annotation.*;

// =====================
// MAIN APPLICATION
// =====================
@SpringBootApplication
public class DemoApplication {
    public static void SecondQuestion(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }
}

// =====================
// ENTITY
// =====================
@Entity
class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @UniqueUsername
    @Column(unique = true)
    private String username;

    // getters & setters
    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}

// =====================
// REPOSITORY
// =====================
interface UserRepository extends JpaRepository<User, Long> {
    boolean existsByUsername(String username);
}

// =====================
// CUSTOM ANNOTATION
// =====================
@Documented
@Constraint(validatedBy = UniqueUsernameValidator.class)
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
@interface UniqueUsername {
    String message() default "Username already exists";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}

// =====================
// VALIDATOR
// =====================
class UniqueUsernameValidator
        implements ConstraintValidator<UniqueUsername, String> {

    @Autowired
    private UserRepository userRepository;

    @Override
    public boolean isValid(String username,
            ConstraintValidatorContext context) {
        if (username == null) {
            return true;
        }
        return !userRepository.existsByUsername(username);
    }
}

// =====================
// CONTROLLER
// =====================
@RestController
@RequestMapping("/users")
class UserController {

    private final UserRepository repository;

    UserController(UserRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public User saveUser(@Valid @RequestBody User user) {
        return repository.save(user);
    }
}
