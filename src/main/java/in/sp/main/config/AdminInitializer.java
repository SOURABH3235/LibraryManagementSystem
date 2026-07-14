package in.sp.main.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import in.sp.main.entities.Admin;
import in.sp.main.repositories.AdminRepository;

@Component
public class AdminInitializer implements CommandLineRunner {

    private final AdminRepository adminRepository;
    private final PasswordEncoder passwordEncoder;

    public AdminInitializer(AdminRepository adminRepository,
                            PasswordEncoder passwordEncoder) {
        this.adminRepository = adminRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {

        if (!adminRepository.existsByUsername("admin")) {

            Admin admin = new Admin();

            admin.setUsername("admin");

            admin.setPassword(passwordEncoder.encode("admin123"));

            admin.setRole("ADMIN");

            adminRepository.save(admin);

            System.out.println("=========================================");
            System.out.println("Default Admin Created Successfully");
            System.out.println("Username : admin");
            System.out.println("Password : admin123");
            System.out.println("=========================================");

        }

    }

}