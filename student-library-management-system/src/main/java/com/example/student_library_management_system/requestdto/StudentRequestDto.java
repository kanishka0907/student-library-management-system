package com.example.student_library_management_system.requestdto;


import lombok.Data;

@Data

public class StudentRequestDto {

    // DTO - Data Transfer Object -it is used to input into APIs and send response back to frontend

    private String name;
    private String email;
    private String mobile;
    private String dept;
    private String sem;
    private String gender;
    private String address;
    private String dob;
}
