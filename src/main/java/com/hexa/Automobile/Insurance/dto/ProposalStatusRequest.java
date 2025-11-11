package com.hexa.Automobile.Insurance.dto;

import com.hexa.Automobile.Insurance.entity.Proposal;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProposalStatusRequest {
    private Proposal.Status status;
}
