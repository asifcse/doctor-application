package com.asif.cse.doctor_prescription;
import java.text.SimpleDateFormat;
import java.util.Date;

import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class PrescriptionController {
    
    @Autowired
    private PrescriptionServiceImplement prescriptionServiceImplement;

    @GetMapping("/")
    public String viewHomePage(Model model) {
        return "index";
    }
    @GetMapping("/home")
    public String viewHomePage(Model model, HttpSession session) {
        if(session.getAttribute("userName") !=null && session.getAttribute("password") !=null){
            model.addAttribute("prescriptionList", prescriptionServiceImplement.getAllPrescription());

            return "home";
        }else{

            return "loginProcess";
        }

    }
    
    @GetMapping("/createPrescription")
    public String addPrescription(Model model, HttpSession session) {
        if(session.getAttribute("userName") !=null && session.getAttribute("password") !=null){
            Prescription prescription = new Prescription();
            List<String> gender = new ArrayList<>();
            gender.add("Male");
            gender.add("Female");
            Date now = new Date();
            SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
            String formattedCreatedDate = formatter.format(now);
            prescription.setCreatedDate(formattedCreatedDate);
            model.addAttribute("gender",gender);
            model.addAttribute("prescription", prescription);
            return "createPrescription";
        }else{
            return "loginProcess";
        }

    }

    @PostMapping("/save")
    public String savePrescription(@ModelAttribute("prescription") Prescription prescription, HttpSession session) {

        if(session.getAttribute("userName") !=null && session.getAttribute("password") !=null){
            prescriptionServiceImplement.save(prescription);
            return "redirect:/home";
        }else{
            return "loginProcess";
        }

    }

    @GetMapping("/updatePrescription/{id}")
    public String updateForm(@PathVariable(value = "id") long id, Model model,  HttpSession session) {

        if(session.getAttribute("userName") !=null && session.getAttribute("password") !=null){
            Prescription prescription = prescriptionServiceImplement.getById(id);
            List<String> gender = new ArrayList<>();
            gender.add("Male");
            gender.add("Female");
            model.addAttribute("gender",gender);
            model.addAttribute("prescription", prescription);
            return "updatePrescription";
        }else{
            return "loginProcess";
        }
    }

    @GetMapping("/deletePrescription/{id}")
    public String deleteThroughId(@PathVariable(value = "id") long id, HttpSession session) {

        if(session.getAttribute("userName") !=null && session.getAttribute("password") !=null){
            prescriptionServiceImplement.deleteViaId(id);
            return "redirect:/home";
        }else{
            return "loginProcess";
        }

    }
}
