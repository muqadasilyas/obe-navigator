package com.obenavigator.Entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Plo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long Id;
    @Column
    private String ploCode;
    @Column
    private String title;
    @ManyToOne
    @JoinColumn(name = "program_id",nullable = false)
    private Program program;
}
