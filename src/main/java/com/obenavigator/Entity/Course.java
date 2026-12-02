package com.obenavigator.Entity;

import com.obenavigator.Util.CourseType;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long Id;
    @Column
    private String courseCode;
    @Column
    private String title;
    @Enumerated(EnumType.STRING)
    @Column
    private CourseType courseType;
    @Column
    private Integer creditHours;
    @ManyToOne
    @JoinColumn(name = "program_id",nullable = false)
    private Program program;
}
