package com.hotelbooking.userservice.user.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserPayload implements Serializable {

    private String name;

    private String emailId;

    private String password;

    private String designation;

    private String mobileNumber;

    private String age;

    private String gender;
}
