package com.example.newdto.dto;


import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@ToString


public class StudentDto {
    public Long id;
    public String name;
    public String surname;
}
