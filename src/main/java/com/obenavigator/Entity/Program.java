package com.obenavigator.Entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Program {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long Id;
    @Column(nullable = false,unique = true)
    private String programCode;
    @Column (nullable = false)
    private String programName;
}
