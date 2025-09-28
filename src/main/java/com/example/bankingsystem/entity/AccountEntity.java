package com.example.bankingsystem.entity;

import com.example.bankingsystem.enums.Currency;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.logging.Level;

import static jakarta.persistence.EnumType.*;
import static jakarta.persistence.GenerationType.*;
import static java.math.BigDecimal.*;
import static lombok.AccessLevel.*;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = PRIVATE)
@Table(name = "accounts")
public class AccountEntity {
    @Id
    @GeneratedValue(strategy = IDENTITY)
    Long id;

    String accountNumber;

    @Enumerated(value = STRING)
    Currency currency;

    BigDecimal balance= ZERO;

    Boolean isActive;

    Long userId;

    @CreationTimestamp
    LocalDate created;
    @UpdateTimestamp
    LocalDateTime updated;


}
