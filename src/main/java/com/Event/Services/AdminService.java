package com.Event.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import com.Event.Dto.AdminDto;
import com.Event.Entities.Admins;
import com.Event.Repositories.AdminRepo;

@Service
public class AdminService {

    @Autowired
    private AdminRepo adminRepo;

    public Boolean saveAdmin(AdminDto adminDto) {
        Admins admins = Admins.builder()
            .name(adminDto.getName())
            .email(adminDto.getEmail())
            .contact(adminDto.getContact())
            .role("Admin")
            .password(adminDto.getPassword())
            .build();

        Admins admins2 = adminRepo.save(admins);
        if (ObjectUtils.isEmpty(admins2)) {
            return false;
        } else {
            return true;
        }
    }

    public Boolean findByEmail(String email) {
        if (ObjectUtils.isEmpty(adminRepo.findByEmail(email))) {
            return false;
        } else {
            return true;
        }
    }

    public Admins findByEmailAdmin(String email) {
        return adminRepo.findByEmail(email);
    }

    public Boolean updateAdmin(Admins updateAdmins, Admins existAdmins) {
        existAdmins = Admins.builder()
            .id(existAdmins.getId())
            .name(updateAdmins.getName())
            .email(updateAdmins.getEmail())
            .contact(updateAdmins.getContact())
            .role("Admin")
            .password(existAdmins.getPassword())
            .build();

        Admins admins2 = adminRepo.save(existAdmins);
        if (ObjectUtils.isEmpty(admins2)) {
            return false;
        } else {
            return true;
        }
    }

    public Boolean updateAdminPassword(Admins existAdmins, String password) {
        existAdmins = Admins.builder()
            .id(existAdmins.getId())
            .password(password)
            .name(existAdmins.getName())
            .email(existAdmins.getEmail())
            .role(existAdmins.getRole())
            .contact(existAdmins.getContact())
            .build();

        Admins admins2 = adminRepo.save(existAdmins);
        if (ObjectUtils.isEmpty(admins2)) {
            return false;
        } else {
            return true;
        }
    }
}
