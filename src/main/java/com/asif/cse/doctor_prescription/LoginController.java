package com.asif.cse.doctor_prescription;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import jakarta.servlet.http.HttpSession;


@Controller
public class LoginController {

    @Autowired
    private AppUserServiceImplement appUserServiceImplement;

    @GetMapping("/login")
    public String addAppUser(Model model) {
        AppUser appUser = new AppUser();

        model.addAttribute("appUser", appUser);

        return "login";
    }
    
    //Save App users
    @PostMapping("/loginProcess")
    public String apploginProcess(@ModelAttribute("appUser") AppUser appUser,HttpSession session) {
        AppUser appUserDb = appUserServiceImplement.getIndividualUser(appUser.getUserName());
        session.setAttribute("userName",appUserDb.getUserName());
        session.setAttribute("password",appUserDb.getPassword());
        return "redirect:/home";
    }
    @GetMapping("/logOut")
    public String logOutUser(HttpSession session) {
        session.invalidate();

        return "index";
    }
}
