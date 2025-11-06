package com.pm.patientService.Controller;

import com.pm.patientService.dto.PatientRequestDTO;
import com.pm.patientService.dto.PatientResponseDTO;
import com.pm.patientService.service.PatientService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/patients")
@Tag(name = "Patient",description = "api for patients")
public class PatientController {

    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    @GetMapping
    @Operation(summary = "Get patients")
    public ResponseEntity<List<PatientResponseDTO>> getAllPatients() {
        List<PatientResponseDTO> result = patientService.getAllPatient();
        return ResponseEntity.ok().body(result);
    }

    @PostMapping("/create")
    @Operation(summary = "Create new Patients")
    public  ResponseEntity<PatientResponseDTO> createPatient(@Valid @RequestBody PatientRequestDTO patientRequestDTO){
        PatientResponseDTO patientResponseDTO = patientService.createPatient(patientRequestDTO);
        return ResponseEntity.ok().body(patientResponseDTO);

    }

    @PutMapping("/{id}")
    @Operation(summary = "Update the patients")
    public ResponseEntity<PatientResponseDTO> getPatientById(@Valid @PathVariable UUID id,@RequestBody  PatientRequestDTO patientRequestDTO){
        PatientResponseDTO patientResponseDTO = patientService.updatePatientDetails(id,patientRequestDTO);
        return ResponseEntity.ok().body(patientResponseDTO);
        
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete the patients")
    public ResponseEntity<String> deletePatientById(@PathVariable UUID id){
        patientService.deletePatient(id);
        return ResponseEntity.ok().body("delete the patient");
    }
}
