package com.asif.cse.doctor_prescription;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AppUserController {
    
    @Autowired
    private AppUserServiceImplement appuserServiceImplement;
    
    //user list page
    @GetMapping("/appUsers")
    public String showUsers(Model model){
        model.addAttribute("appUserList", appuserServiceImplement.getAllAppUser());
        return "appUsers";
    }
    
        
    @GetMapping("/addAppUser")
    public String addAppUser(Model model) {
        AppUser appUser = new AppUser();
        
        model.addAttribute("appUser", appUser);
        return "addAppUser";
    }
    
    //Save App users
    @PostMapping("/saveAppUsers")
    public String saveAppUsers(@ModelAttribute("AppUser") AppUser appUser) {
        appuserServiceImplement.save(appUser);
        return "redirect:/appUsers";
    }
}
