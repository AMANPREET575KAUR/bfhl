package com.chitkara.bfhl.controller;

import com.chitkara.bfhl.dto.ApiResponse;
import com.chitkara.bfhl.dto.RequestDTO;
import com.chitkara.bfhl.service.LogicService;
import com.chitkara.bfhl.service.AiService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class BfhlController {

    private final LogicService logicService;
    private final AiService aiService;


    private static final String EMAIL = "amanpreet1687.be23@chitkara.edu.in";

    public BfhlController(LogicService logicService, AiService aiService) {
        this.logicService = logicService;
        this.aiService = aiService;
    }

    @PostMapping("/bfhl")
    public ResponseEntity<ApiResponse> handle(@RequestBody RequestDTO req) {

        try {
            Object data;

            // Fibonacci
            if (req.getFibonacci() != null) {
                data = logicService.fibonacci(req.getFibonacci());

                // Prime numbers
            } else if (req.getPrime() != null) {
                data = logicService.primes(req.getPrime());

                // LCM
            } else if (req.getLcm() != null) {
                data = logicService.lcm(req.getLcm());

                // HCF
            } else if (req.getHcf() != null) {
                data = logicService.hcf(req.getHcf());

                // AI Question
            } else if (req.getAi() != null) {
                data = aiService.askGemini(req.getAi());

                // Invalid request
            } else {
                return ResponseEntity
                        .badRequest()
                        .body(new ApiResponse(false, EMAIL, "Invalid request"));
            }

            // Success response
            return ResponseEntity.ok(
                    new ApiResponse(true, EMAIL, data)
            );

        } catch (Exception e) {
            // Server error
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse(false, EMAIL, "Server Error"));
        }
    }

    @GetMapping("/health")
    public ApiResponse health() {
        return new ApiResponse(true, EMAIL, null);
    }
}
