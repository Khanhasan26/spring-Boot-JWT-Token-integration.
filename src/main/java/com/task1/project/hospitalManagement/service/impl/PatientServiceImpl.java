package com.task1.project.hospitalManagement.service.impl;

import java.util.List;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.task1.project.hospitalManagement.dto.AddPatientRequestDto;
import com.task1.project.hospitalManagement.dto.PatientDto;
import com.task1.project.hospitalManagement.entity.Patient;
import com.task1.project.hospitalManagement.repository.PatientRepository;
import com.task1.project.hospitalManagement.service.PatientService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PatientServiceImpl implements PatientService{

    private final PatientRepository patientRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<PatientDto> getAllPatients() {
        List<Patient> patients = patientRepository.findAll();
        List<PatientDto>patientDtoList = patients.stream().map(patient -> new PatientDto(patient.getId(),patient.getName(),patient.getEmail(),patient.getGender())).toList();
        return patientDtoList;
    }

    @Override
    public PatientDto getPatientById(Long id) {
         Patient patient = patientRepository.findById(id).orElseThrow(()-> new IllegalArgumentException("Patient not found with ID: " +id));
         PatientDto patientDto = modelMapper.map(patient, PatientDto.class);
         return patientDto;
        
    }

    @Override
    public PatientDto createNewPatient(AddPatientRequestDto addPatientRequestDto) {
        Patient newPatient = modelMapper.map(addPatientRequestDto, Patient.class);
        Patient patient = patientRepository.save(newPatient);
        PatientDto patientDto = modelMapper.map(patient, PatientDto.class);
        return patientDto;
        
    }

    @Override
    public void deletePatientById(Long id) {
        if(!patientRepository.existsById(id)){
            throw new IllegalArgumentException("Patient doest not exists by id:"+id);
        }
        patientRepository.deleteById(id);  
    }

    @Override
    public PatientDto updatePatient(Long id, AddPatientRequestDto addPatientRequestDto) {
        Patient patient = patientRepository.findById(id).orElseThrow(()-> new IllegalArgumentException("Patient not found with ID: " +id));
             modelMapper.map(addPatientRequestDto, patient);

      patient = patientRepository.save(patient);
      return modelMapper.map(patient , PatientDto.class);
        
    }
    
}
