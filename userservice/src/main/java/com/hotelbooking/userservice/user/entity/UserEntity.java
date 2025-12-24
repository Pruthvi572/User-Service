package com.hotelbooking.userservice.user.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "users")
public class UserEntity {

    @Id
    @Column(name = "userid", nullable = false, length = 255)
    private String userId;

    @Column(name = "name", length = 255)
    private String name;

    @Column(name = "emailid", length = 255)
    private String emailId;

    @Column(name = "password", length = 255)
    private String password;

    @Column(name = "designation", length = 255)
    private String designation;

    @Column(name = "mobilenumber", length = 255)
    private String mobileNumber;

    @Column(name = "age", length = 10)
    private String age;

    @Column(name = "gender", length = 255)
    private String gender;

}
