package com.example.taskmaster.enitity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Data
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String description;

    private LocalDate dueDate;

    private String status;

    @ManyToOne
    private User assignedTo;

    @ManyToOne
    private User createdBy;

    @ManyToOne
    private Team team;
}