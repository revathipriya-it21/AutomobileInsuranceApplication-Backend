package com.hexa.Automobile.Insurance.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ProposalResponse {
    private Long id;
    private String vehicleDetails;
    private String status;
    private String createdAt;
}
