package com.example.bankingsystem.entity;

import com.example.bankingsystem.enums.ActionType;
import com.example.bankingsystem.enums.Status;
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

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static jakarta.persistence.EnumType.*;
import static jakarta.persistence.GenerationType.*;
import static lombok.AccessLevel.*;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "transactions_logs")
@FieldDefaults(level = PRIVATE)
public class TransactionLogEntity {
    @Id
    @GeneratedValue(strategy = IDENTITY)
    Long id;
    BigDecimal amount;

    @Enumerated(EnumType.STRING)
    Status status;
    @Enumerated(EnumType.STRING)
    ActionType actionType;


    Long fromAccountId;
    Long toAccountId;

    @CreationTimestamp
    LocalDateTime created;


}
