package org.example.bai03.controller;

import jakarta.validation.Valid;
import org.example.bai03.dto.WithdrawRequestDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

public class Bai03 {
    @PostMapping("/withdraw")
    public ResponseEntity<?> withdraw(
            @Valid @RequestBody WithdrawRequestDTO request) {

        return ResponseEntity.ok("Rút tiền thành công");
    }
}
