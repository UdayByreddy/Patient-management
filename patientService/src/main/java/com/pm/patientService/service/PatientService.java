package com.pm.patientService.service;

import com.pm.patientService.dto.PatientRequestDTO;
import com.pm.patientService.dto.PatientResponseDTO;
import com.pm.patientService.exception.EmailAlredyExistsException;
import com.pm.patientService.exception.PatientNotFoundException;
import com.pm.patientService.grpc.BillingServiceGrpcCilent;
import com.pm.patientService.mapper.PatientMapper;
import com.pm.patientService.model.Patient;
import com.pm.patientService.repository.PatientRespository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
public class PatientService {


    private final PatientRespository patientRespository;

    private  final BillingServiceGrpcCilent billingServiceGrpcCilent;

    public PatientService(PatientRespository patientRespository,BillingServiceGrpcCilent billingServiceGrpcCilent) {
        this.patientRespository = patientRespository;
        this.billingServiceGrpcCilent = billingServiceGrpcCilent;
    }

    public List<PatientResponseDTO> getAllPatient(){
        List<Patient> patients = patientRespository.findAll();
        List<PatientResponseDTO> patientResponseDTOS = patients.stream()
                .map(patient -> PatientMapper.toDTO(patient)).toList();
        return  patientResponseDTOS;
    }
    public PatientResponseDTO createPatient(PatientRequestDTO patientRequestDTO){
        if(patientRespository.existsByEmail(patientRequestDTO.getEmail())){
            throw new EmailAlredyExistsException("Email already there");
        }
        Patient patient = patientRespository.save(PatientMapper.toPatient(patientRequestDTO));

        billingServiceGrpcCilent.createdBillingAccount(
                patient.getId().toString(),
                patient.getEmail(),
                patient.getName()
        );

        return PatientMapper.toDTO(patient);
    }

    public PatientResponseDTO updatePatientDetails(UUID id,PatientRequestDTO patientRequestDTO){
        Patient patient = patientRespository.findById(id).orElseThrow(
                ()-> new PatientNotFoundException("Patient not found"+id)
        );
        if(patientRespository.existsByEmailAndIdNot(patientRequestDTO.getEmail(),id)){
            throw new EmailAlredyExistsException("Email already there");
        }
        patient.setName(patientRequestDTO.getName());
        patient.setEmail(patientRequestDTO.getEmail());
        patient.setAddress(patientRequestDTO.getAddress());
        patient.setDateOfBirth(LocalDate.parse(patientRequestDTO.getDateOfBirth()));
        Patient updatePatient = patientRespository.save(patient);
        return PatientMapper.toDTO(updatePatient);
    }

    public void deletePatient(UUID id){
        patientRespository.deleteById(id);
    }
}
