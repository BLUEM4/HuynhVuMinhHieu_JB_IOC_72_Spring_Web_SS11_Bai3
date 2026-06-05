package com.ss11.patient_logging.controller;

import com.ss11.patient_logging.dto.PatientDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/patients")
@Slf4j
public class PatientController {

    @PostMapping
    public ResponseEntity<String> addPatient(@RequestBody PatientDTO patientDTO) {

        // 1. Ghi log INFO khi có người gọi API
        log.info("Tiếp nhận yêu cầu thêm bệnh nhân mới: {}", patientDTO.getFullName());

        // 2. Kiểm tra logic tuổi và ghi log
        if (patientDTO.getAge() > 120) {
            log.warn("CẢNH BÁO: Bệnh nhân '{}' có số tuổi nhập vào không hợp lý ({} tuổi)!",
                    patientDTO.getFullName(), patientDTO.getAge());
        }

        // 3. Trả về phản hồi
        return new ResponseEntity<>("Đã xử lý yêu cầu tiếp nhận bệnh nhân!", HttpStatus.CREATED);
    }
}
