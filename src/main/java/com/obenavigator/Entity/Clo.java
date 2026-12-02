package com.obenavigator.Entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Clo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;
    @Column
    private String cloCode;
    @Column
    private String description;
    @Column
    private String cognitionLevel;
    @ManyToOne
    @JoinColumn(name = "course_id",nullable = false)
    private Course course;

}
