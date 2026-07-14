package in.sp.main.services;

import java.util.List;

import in.sp.main.entities.Admin;

public interface AdminService {

    void saveAdmin(Admin admin);

    Admin getAdminByUsername(String username);

    List<Admin> getAllAdmins();

    boolean existsByUsername(String username);

}