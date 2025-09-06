package com.gucci.entities;

import com.gucci.enums.Country;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;
import java.time.LocalDateTime;

@AllArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class User {
    String title;
    String name;
    String email;
    String password;
    LocalDateTime dateOfBirth;
    String firstName;
    String lastName;
    String company;
    String address;
    String address2;
    Country country;
    String state;
    String city;
    String zipcode;
    String mobileNumber;

}
