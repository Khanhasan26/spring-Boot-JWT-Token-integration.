package com.task1.project.hospitalManagement.contoller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.task1.project.hospitalManagement.dto.AddPatientRequestDto;
import com.task1.project.hospitalManagement.dto.PatientDto;
import com.task1.project.hospitalManagement.service.PatientService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/patients")
public class PatientController {
    
    private final PatientService patientService;


    @GetMapping
    public ResponseEntity<List<PatientDto>> getAllPatients(){
        return ResponseEntity.ok(patientService.getAllPatients());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<PatientDto> getPatientById(@PathVariable Long id){
        return ResponseEntity.ok(patientService.getPatientById(id));
    }

    @PostMapping
    public ResponseEntity<PatientDto> createNewPatient(@RequestBody AddPatientRequestDto addPatientRequestDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(patientService.createNewPatient(addPatientRequestDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePatient(@PathVariable Long id){
        patientService.deletePatientById(id);
        return ResponseEntity.noContent().build();
        
    }

    @PutMapping("/{id}")
    public ResponseEntity<PatientDto> updatePatient (@PathVariable Long id, @RequestBody AddPatientRequestDto addPatientRequestDto){
        return ResponseEntity.ok(patientService.updatePatient(id, addPatientRequestDto));
    }




    
   



}
