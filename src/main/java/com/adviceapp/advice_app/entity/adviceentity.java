package com.adviceapp.advice_app.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "advice")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class adviceentity {

    @Id
    @GeneratedValue()
    private Long id ;


    @Column(name = "text")
    private String text;






}
