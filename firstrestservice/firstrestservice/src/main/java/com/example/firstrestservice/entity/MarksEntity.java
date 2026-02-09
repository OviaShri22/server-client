package com.example.firstrestservice.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "mark")
public class MarksEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @ManyToOne
    @JoinColumn(name = "studentid", nullable = false)
    private StudentEntity student;

    @Column
    private Integer testno;
	private Integer subject1;
    private Integer subject2;
    private Integer subject3;
    
    public Integer getTestno() {
		return testno;
	}
	public void setTestno(Integer testno) {
		this.testno = testno;
	}


    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public StudentEntity getStudent() { return student; }
    public void setStudent(StudentEntity student) { this.student = student; }

    public Integer getSubject1() { return subject1; }
    public void setSubject1(Integer subject1) { this.subject1 = subject1; }

    public Integer getSubject2() { return subject2; }
    public void setSubject2(Integer subject2) { this.subject2 = subject2; }

    public Integer getSubject3() { return subject3; }
    public void setSubject3(Integer subject3) { this.subject3 = subject3; }
}
