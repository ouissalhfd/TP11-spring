package ma.fstg.securityy.config;

import ma.fstg.securityy.entities.Role;
import ma.fstg.securityy.entities.User;
import ma.fstg.securityy.repositories.RoleRepository;
import ma.fstg.securityy.repositories.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class DatabaseInitializer {

    @Bean
    CommandLineRunner init(RoleRepository roleRepo, UserRepository userRepo, BCryptPasswordEncoder encoder) {
        return args -> {
            Role adminRole = roleRepo.save(new Role(null, "ROLE_ADMIN"));
            Role userRole = roleRepo.save(new Role(null, "ROLE_USER"));

            User admin = new User(null, "admin", encoder.encode("admin"), true, List.of(adminRole, userRole));
            User user = new User(null, "user", encoder.encode("user"), true, List.of(userRole));

            userRepo.saveAll(List.of(admin, user));
        };
    }
}