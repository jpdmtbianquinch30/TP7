package com.exam.jee.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AchatsDto {

    private Long id;
    private Date dateP;
    private double quantity;
    private ProduitsDto product;
    private UsersDto user;
}