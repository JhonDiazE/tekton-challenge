package com.tekton.sample.hexagonal.infra.inputadapter.http;

import com.tekton.sample.hexagonal.application.port.input.CalculationUseCase;
import com.tekton.sample.hexagonal.domain.model.CallHistory;
import com.tekton.sample.hexagonal.infra.inputadapter.http.dto.ResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.*;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.constraints.NotNull;

@RestController
@RequestMapping("/api/calc")
@RequiredArgsConstructor
@Validated
public class CalculationController {

    private final CalculationUseCase calculationUseCase;

    @GetMapping("/sum")
    public ResponseEntity<?> sumAndApply(
            @RequestParam @NotNull Double num1,
            @RequestParam @NotNull Double num2) {
            double result = calculationUseCase.sumAndApplyPercentage(num1, num2);
            return ResponseEntity.ok().body(new ResponseDTO(result));

    }

    @GetMapping("/history")
    public ResponseEntity<Page<CallHistory>> history(Pageable pageable) {
        Page<CallHistory> page = calculationUseCase.getHistory(pageable);
        return ResponseEntity.ok(page);
    }

}
