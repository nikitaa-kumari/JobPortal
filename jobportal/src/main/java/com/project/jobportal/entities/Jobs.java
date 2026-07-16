package com.project.jobportal.entities;
import java.time.LocalDate;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name= "jobs")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Jobs {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer jobId;

    @Column(nullable = false)
    private String jobRole;

    @Column(nullable = false)
    private String jobDescription;

    @Column(nullable = false)
    private Integer jobSalary;

    @Column(nullable = false)
    private String jobExperience;

    @Column(nullable = false)
    private String jobCompanyName;

    @Column(nullable = false)
    private String jobLocation;

    @Column(nullable = false)
    private LocalDate jobCreatedAt;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

}
