package in.sp.main.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

import in.sp.main.entities.Admin;
import in.sp.main.entities.Student;
import in.sp.main.repositories.AdminRepository;
import in.sp.main.repositories.StudentRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        // ================= Check Admin =================

        Admin admin = adminRepository.findByUsername(username).orElse(null);

        if (admin != null) {

            return new CustomUserDetails(
                    admin.getUsername(),
                    admin.getPassword(),
                    admin.getRole()
            );
        }

        // ================= Check Student =================

        Student student = studentRepository.findByCollegeId(username).orElse(null);

        if (student != null) {

            return new CustomUserDetails(
                    student.getCollegeId(),
                    student.getPassword(),
                    student.getRole()
            );
        }

        throw new UsernameNotFoundException("User Not Found : " + username);
    }
}