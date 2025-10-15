package com.example.demo.eshop.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PeopleDto {
    private Long id;
    private String firstNameCustomer;
    private String lastNameCustomer;
    private String email;
    private String age;
}

