package com.example.bankingsystem.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Singular;
import lombok.experimental.FieldDefaults;
import org.antlr.v4.runtime.misc.NotNull;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserRequest {
     @NotBlank(message = "Bos ola bilmez")
     String name;

     @NotBlank(message = "Bos ola bimez")
     String surname;

     @Email(message = "Email duzgun formatta olmalidir")
     @NotBlank(message = "Bos ola bilmez")
     String email;

     @NotBlank(message = "Bos ola bilmez")
     @Pattern(regexp = "\\+?\\d{10,15}", message = "Telefon nömrəsi düzgün formatda olmalıdır")
     String phoneNumber;

     @NotBlank(message = "Bos ola bilmez")
     String address;

     @Size(max=7)
     @NotBlank(message = "Bos ola bilmez")
     String finCode;

     @Pattern(regexp = "^(?=.*[0-9])(?=.*[A-Z]).*$",
             message = "Password ən az 1 böyük hərf və 1 rəqəm içərməlidir")
     String password;

}
