package com.example.qms.dto.request;

import com.example.qms.models.OrganizationType;
import lombok.Data;

@Data
public class OrganizationDTO {
    private Long id;
    private String name;
    private OrganizationType type;
}