package com.example.healthapp.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import lombok.Data;

@Entity
@Table(name = "health_records", comment = "健康記録")
@Data
public class HealthRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(comment = "ID")
    private Long id;
    
    @Column(comment = "体脂肪率")
    private Double bodyFatPercentage;
    
    @Column(comment = "筋肉量")
    private Double muscleMass;

    @Column(comment = "記録日")
    private LocalDate recordDate;

    @Column(comment = "体重")
    private Double weight;
    
    @Column(comment = "摂取カロリー")
    private Integer caloriesIntake;
    
    @Column(comment = "消費カロリー")
    private Integer caloriesBurned;
    
    @Column(comment = "メモ")
    private String memo;

    @ManyToOne
    @JoinColumn(name = "user_id", comment = "ユーザーID")
    private User user;

}