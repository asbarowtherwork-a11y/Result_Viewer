package com.result.view.dto;


import com.fasterxml.jackson.annotation.JsonFormat;
import com.result.view.entity.Mark;
import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class StudentForm {

    @NotBlank(message = "Name is required")
    private String name;
    @NotBlank(message = "Roll number is required")
    private String rollNumber;
    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email")
    private String email;
    @NotBlank(message = "Address is required")
    private String address;
    @NotBlank(message = "School name is required")
    private String schoolName;
    //@NotBlank(message = "DOB is required")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dateOfBirth;
    private String photoName;
    @NotBlank(message = "Standard is required")
    private String standard;
    @NotBlank(message = "Fathers name is required")
    private String fatherName;
    @NotBlank(message = "Gender is required")
    private String gender;

    private List<MarksForm> marks=new ArrayList<>();
}
