package com.task1.project.hospitalManagement.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor

public class PatientDto {
    private long id;

    private String name;

    private String email;

    private String gender;
}
