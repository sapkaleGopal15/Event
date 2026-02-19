package com.Event.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.ObjectUtils;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.Event.Dto.BookingDto;
import com.Event.Dto.UsersMessageDto;
import com.Event.Entities.Admins;
import com.Event.Services.AdminService;
import com.Event.Services.BookingService;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/")
public class PageController {

    @Autowired
    private BookingService bookingService;

    @Autowired
    private AdminService adminService;

    @GetMapping
    public String home() {
        return "home";
    }

    @GetMapping("home")
    public String index() {
        return "home";
    }

    @GetMapping("booking")
    public String booking(Model model) {
        BookingDto bookingDto = new BookingDto();
        model.addAttribute("booking", bookingDto);
        return "booking";
    }

    @GetMapping("services")
    public String services() {
        return "services";
    }

    @GetMapping("contact")
    public String contact(Model model) {
        UsersMessageDto usersMessage = new UsersMessageDto();
        model.addAttribute("messages", usersMessage);
        return "contact";
    }

    @GetMapping("gallery")
    public String gallery() {
        return "gallery";
    }

    @GetMapping("videos")
    public String videos() {
        return "videos";
    }

    @GetMapping("login")
    public String login() {
        return "login";
    }

    @GetMapping("forget-password")
    public String forgetPassword() {
        return "forgetPassword";
    }

    @GetMapping("logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }

    // ================== Proccessing ===========================

    @PostMapping("booking")
    public String eventBooking(@Valid @ModelAttribute("booking") BookingDto bookingDto, BindingResult result, RedirectAttributes redirectAttributes, Model model) {
        
        if ("Other".equals(bookingDto.getEventType())) {
            if (!ObjectUtils.isEmpty(bookingDto.getOtherEventType())) {
                if (result.hasErrors()) {
                    model.addAttribute("Other", "Other");
                    return "booking";
                }
                if (bookingDto.getOtherEventType().isEmpty()) {
                    model.addAttribute("errorMsg", "Please enter other event type");
                    model.addAttribute("Other", "Other");
                    return "booking";
                }
                Boolean booking = bookingService.booking(bookingDto);;
                if (booking) {
                    redirectAttributes.addFlashAttribute("successMsg", "Booking send successful, Manager call you");
                    return "redirect:/booking";
                } else {
                    model.addAttribute("errorMsg", "Something went wrong");
                    return "booking";
                }
            }
            model.addAttribute("errorMsg", "Please enter other event type");
            model.addAttribute("Other", "Other");
            return "booking";
        } 

        if (result.hasErrors()) {
            return "booking";
        }

        bookingDto.setOtherEventType("None");
        Boolean booking = bookingService.booking(bookingDto);

        if (booking) {
            redirectAttributes.addFlashAttribute("successMsg", "Booking send successful, Manager call you");
            return "redirect:/booking";
        } else {
            model.addAttribute("errorMsg", "Something went wrong");
            return "booking";
        }
    }

    @PostMapping("do-login")
    public String doLogin(@RequestParam String email, @RequestParam String password, RedirectAttributes redirectAttributes, Model model, HttpSession session) {
        if (email.isEmpty() || password.isEmpty()) {
            model.addAttribute("errorMsg", "Email and Password required !");
            return "login";
        }

        if (!adminService.findByEmail(email)) {
            model.addAttribute("errorMsg", "Email not exist !");
            return "login";
        }

        Admins admins = adminService.findByEmailAdmin(email);

        if (!admins.getPassword().equals(password)) {
            model.addAttribute("errorMsg", "Invalid password !");
            return "login";
        }
        session.setAttribute("adminSave", admins);
        redirectAttributes.addFlashAttribute("successMsg", "Login successfull.");
        return "redirect:/admin/";
    }

    @PostMapping("save-message")
    public String saveMessage(@Valid @ModelAttribute("messages") UsersMessageDto usersMessage, BindingResult result, Model model, RedirectAttributes redirectAttributes) {
        
        if (result.hasErrors()) {
            return "contact";
        }

        if (bookingService.saveMessage(usersMessage)) {
            redirectAttributes.addFlashAttribute("successMsg", "Message send successful.");
            return "redirect:/contact";
        } else{
            model.addAttribute("errorMsg", "Something went wrong !");
            return "contact";
        }
    }

}
