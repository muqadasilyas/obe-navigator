package com.obenavigator.Entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "clo_plo_mappings",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"clo_id", "plo_id"})})
public class CloPloMapping {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;
    @ManyToOne
    @JoinColumn(name = "clo_id",nullable = false)
    private Clo clo;
    @ManyToOne
    @JoinColumn(name = "plo_id",nullable = false)
    private Plo plo;



}
