package com.blog.Blop_App_Api.config;

import com.blog.Blop_App_Api.entity.Role;
import com.blog.Blop_App_Api.entity.User;
import com.blog.Blop_App_Api.repository.RoleRepository;
import com.blog.Blop_App_Api.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
public class DataInitializer implements CommandLineRunner {

    private RoleRepository roleRepository;
    private UserRepository userRepository;
    private PasswordEncoder passwordEncoder;

    public DataInitializer(RoleRepository roleRepository, UserRepository userRepository,
                           PasswordEncoder passwordEncoder) {
        this.roleRepository = roleRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        if(roleRepository.findByName("ROLE_USER").isEmpty()) {
            Role userRole = new Role();
            userRole.setName("ROLE_USER");
            roleRepository.save(userRole);
        }
        if(roleRepository.findByName("ROLE_ADMIN").isEmpty()) {
            Role userRole = new Role();
            userRole.setName("ROLE_ADMIN");
            roleRepository.save(userRole);
        }
        if (userRepository.findByUsername("admin").isEmpty()) {
            User admin = new User();
            admin.setName("Quản trị viên");
            admin.setUsername("admin");
            admin.setEmail("admin@blog.com");
            Role adminRole = roleRepository.findByName("ROLE_ADMIN").get();
            admin.setPassword(passwordEncoder.encode("123456"));

            admin.setRoles(Set.of(adminRole));
            userRepository.save(admin);

            System.out.println(">>> Created admin account");
        }
    }
}
