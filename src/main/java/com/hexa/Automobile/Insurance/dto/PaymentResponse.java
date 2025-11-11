package com.hexa.Automobile.Insurance.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaymentResponse {
    private Long id;
    private Long policyId;
    private Double amount;
    private String status;
    private LocalDateTime paymentDate;
}
