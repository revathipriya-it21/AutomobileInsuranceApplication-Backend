package com.hexa.Automobile.Insurance.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ClaimRequest {
    private Long policyId;
    private String description;
    private String status;
}
