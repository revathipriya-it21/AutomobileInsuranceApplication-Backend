package com.hexa.Automobile.Insurance.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class PolicyResponse {
    private Long id;
    private String policyNumber;
    private String startDate;
    private String endDate;
}
