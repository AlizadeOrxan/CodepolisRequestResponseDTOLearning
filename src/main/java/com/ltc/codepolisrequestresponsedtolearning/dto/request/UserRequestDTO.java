package com.ltc.codepolisrequestresponsedtolearning.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserRequestDTO {

    @NotBlank(message = "Mutleq shekilde ad daxil edilmelidir .")
            @Size(min = 3,max = 50,message = "Minimum 3 herfden ve Max 50 herfden ibaret olmalidir" )
    String userName;

    @NotBlank(message = "Mutleq shekilde ad daxil edilmelidir .")
    @Size(min = 3,max = 50,message = "Minimum 3 herfden ve Max 50 herfden ibaret olmalidir surname" )
    String surName;

    @Email(message = "Email formatina uygun olaraq daxil edin")
    @NotBlank(message = "Email bosh olmali deyil")
    String email;

    @NotBlank(message = "Adress yazilmalidir")
    String address;

    @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$",message = "Ən azı 8 simvol\n" +
            "\n" +
            "1 kiçik hərf (a-z)\n" +
            "\n" +
            "1 böyük hərf (A-Z)\n" +
            "\n" +
            "1 rəqəm (0-9)\n" +
            "\n" +
            "1 xüsusi simvol (@$!%*?&)")
    String password;

    @Pattern(regexp = "^(\\+994|0)(50|51|55|70|77|99)[2-9][0-9]{6}$",
            message = "Düzgün Azərbaycan nömrəsi daxil edin")
    String phoneNumber;





}
