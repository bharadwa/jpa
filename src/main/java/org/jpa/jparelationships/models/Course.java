package org.jpa.jparelationships.models;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity(name="courses")
public class Course extends  BaseModel{

    private String name;
    private String description;
    private int durationInHours;

}