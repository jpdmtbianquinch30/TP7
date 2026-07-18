package com.exam.jee.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProduitsDto {

    private Long id;
    private String ref;
    private String name;
    private double stock;
    private UsersDto user;
}