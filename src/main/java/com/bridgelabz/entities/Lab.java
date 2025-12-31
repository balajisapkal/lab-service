package com.bridgelabz.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "labs")
@Data
public class Lab {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String labName;
    private Integer learners;
    private String labHead;
    private String mainMentor;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLabName() {
        return labName;
    }

    public void setLabName(String labName) {
        this.labName = labName;
    }

    public Integer getLearners() {
        return learners;
    }

    public void setLearners(Integer learners) {
        this.learners = learners;
    }

    public String getLabHead() {
        return labHead;
    }

    public void setLabHead(String labHead) {
        this.labHead = labHead;
    }

    public String getMainMentor() {
        return mainMentor;
    }

    public void setMainMentor(String mainMentor) {
        this.mainMentor = mainMentor;
    }

    public Lab(Long id, String labName, Integer learners, String labHead, String mainMentor) {
        this.id = id;
        this.labName = labName;
        this.learners = learners;
        this.labHead = labHead;
        this.mainMentor = mainMentor;
    }

    public Lab() {
    }
}

