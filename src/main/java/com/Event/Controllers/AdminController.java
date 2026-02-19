package com.Event.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.ObjectUtils;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.Event.Dto.AdminDto;
import com.Event.Entities.Admins;
import com.Event.Services.AdminService;
import com.Event.Services.BookingService;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private BookingService bookingService;

    @Autowired
    private AdminService adminService;

    @GetMapping("/")
    public String dashboard(Model model) {
        model.addAttribute("bookings", bookingService.getAllBooking());
        return "admin/dashboard";
    }

    @GetMapping("/status/accept/{id}")
    public String updateStatusAccept(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        Boolean booking = bookingService.getStatusAcceptById(id);
        if (booking) {
            redirectAttributes.addFlashAttribute("successMsg", "Booking Accepted");
        } else {
            redirectAttributes.addFlashAttribute("errorMsg", "Booking not Accepted");
        }
        return "redirect:/admin/";
    }

    @GetMapping("/status/reject/{id}")
    public String updateStatusReject(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        Boolean booking = bookingService.getStatusRejectById(id);
        if (booking) {
            redirectAttributes.addFlashAttribute("errorMsg", "Booking Rejected");
        } else {
            redirectAttributes.addFlashAttribute("errorMsg", "Booking not Rejected");
        }
        return "redirect:/admin/";
    }

    @GetMapping("/register")
    public String registerAdmin(Model model) {
        AdminDto adminDto = new AdminDto();
        model.addAttribute("addAdmin", adminDto);
        return "admin/addAdmin";
    }

    @GetMapping("/profile")
    public String profile(Model model, HttpSession session) {
        Admins admins = (Admins) session.getAttribute("adminSave");
        model.addAttribute("addAdmin", admins);
        return "admin/profile";
    }

    @GetMapping("/messages")
    public String messages(Model model) {
        model.addAttribute("messages", bookingService.getAllMessage());
        return "admin/messages";
    }


    // ====================== Proccessing ==========================

    @PostMapping("/do-register")
    public String registerDoAdmin(@Valid @ModelAttribute("addAdmin") AdminDto adminDto, BindingResult result, RedirectAttributes redirectAttributes, Model model) {
        
        if (result.hasErrors()) {
            return "admin/addAdmin";
        }

        if (!adminDto.getPassword().equals(adminDto.getConfirmPassword())) {
            model.addAttribute("errorMsg", "Confirm password mis match !");
            return "admin/addAdmin";
        }

        if (adminService.findByEmail(adminDto.getEmail())) {
            model.addAttribute("errorMsg", "Email already exist");
            return "admin/addAdmin";
        }

        Boolean admin = adminService.saveAdmin(adminDto);

        if (admin) {
            redirectAttributes.addFlashAttribute("successMsg", "Admin added successfull.");
            return "redirect:/admin/register";
        } else {
            model.addAttribute("errorMsg", "Something went wrong");
            return "admin/addAdmin";
        }
        
    }

    @PostMapping("/update")
    public String updateProfile(@ModelAttribute("addAdmin") Admins updateAdmins, Model model, HttpSession session) {
        Admins existAdmin = (Admins) session.getAttribute("adminSave");
        Boolean admin = adminService.updateAdmin(updateAdmins, existAdmin);

        if (admin) {
            model.addAttribute("successMsg", "Admin update successfull.");
            return "admin/profile";
        } else {
            model.addAttribute("errorMsg", "Something went wrong");
            return "admin/profile";
        }
    }

    @PostMapping("/update-password")
    public String updatePassword(@RequestParam String currentPassword, @RequestParam String password, @RequestParam String confirmPassword, RedirectAttributes redirectAttributes, HttpSession session, Model model) {
        
        Admins existAdmin = (Admins) session.getAttribute("adminSave");

        if (!currentPassword.equals(existAdmin.getPassword())) {
            model.addAttribute("errorMsg", "Invalid current password !");
            model.addAttribute("addAdmin", existAdmin);
            return "admin/profile";
        }

        if (password.length() < 8 || password.length() > 15) {
            model.addAttribute("errorMsg", "Password length should be greater than 8 or less than 15 !");
            model.addAttribute("addAdmin", existAdmin);
            return "admin/profile";
        }

        if (!password.equals(confirmPassword)) {
            model.addAttribute("errorMsg", "Mis match confirm password !");
            model.addAttribute("addAdmin", existAdmin);
            return "admin/profile";
        }

        Boolean admin = adminService.updateAdminPassword(existAdmin, password);

        if (admin) {
            redirectAttributes.addFlashAttribute("successMsg", "Password update successfull.");
            return "redirect:/admin/profile";
        } else {
            model.addAttribute("errorMsg", "Something went wrong");
            model.addAttribute("addAdmin", existAdmin);
            return "admin/profile";
        }
    }

    @PostMapping("/do-forgot-password")
    public String forgotPassword(@RequestParam String email, @RequestParam String contact, Model model, RedirectAttributes redirectAttributes) {

        if (email.isEmpty() || contact.isEmpty()) {
            model.addAttribute("errorMsg", "Email & Mobile Number Required !");
            return "forgetPassword";
        }

        Admins admins = adminService.findByEmailAdmin(email);

        if (ObjectUtils.isEmpty(admins)) {
            model.addAttribute("errorMsg", "Email not exist !");
            return "forgetPassword";
        }

        if (!contact.equals(admins.getContact())) {
            model.addAttribute("errorMsg", "Mobile number not match !");
            return "forgetPassword";
        }
        redirectAttributes.addFlashAttribute("successMsg", "Your password is "+admins.getPassword());
        return "redirect:/login";
    }

}
