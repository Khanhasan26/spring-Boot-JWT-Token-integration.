package com.task1.project.hospitalManagement.contoller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.task1.project.hospitalManagement.dto.AddPatientRequestDto;
import com.task1.project.hospitalManagement.service.PatientService;

import org.springframework.ui.Model;
import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class PageController {

     private final PatientService patientService;

     @GetMapping("/patients/all")
    public String getAllPatients(Model model) {

        model.addAttribute(
                "patients",
                patientService.getAllPatients());

        return "patients";
    }

    @GetMapping("/patients/edit/{id}")
    public String editPatient(@PathVariable Long id,
                              Model model) {

        model.addAttribute(
                "patient",
                patientService.getPatientById(id));

        return "update-patient";
    }

    @PostMapping("/patients/update/{id}")
    public String updatePatient(
            @PathVariable Long id,
            @ModelAttribute AddPatientRequestDto dto) {

        patientService.updatePatient(id, dto);

        return "redirect:/patients/all";
    }

    @GetMapping("/patients/delete/{id}")
    public String deletePatient(@PathVariable Long id) {

        patientService.deletePatientById(id);

        return "redirect:/patients/all";
    }
    
}
