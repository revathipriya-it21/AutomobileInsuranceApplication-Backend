package com.hexa.Automobile.Insurance.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PaymentRequest {
    private Long policyId;
    private Double amount;
    private String status;
}
