package com.example.firstrestservice.DAO;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.firstrestservice.entity.MarksEntity;

@Repository

public interface MarksDAO extends JpaRepository<MarksEntity, Long> {

    
    @Query(value =  "SELECT s.firstname, s.lastname,COALESCE(m.subject1, 'Absent') AS subject1,COALESCE(m.subject2, 'Absent') AS subject2,COALESCE(m.subject3, 'Absent') AS subject3 FROM studentdetails s LEFT JOIN mark m ON s.studentid = m.studentid AND m.testno = :testnum",
           nativeQuery = true)
    public List<String[]> getFirstTestMarks(@Param("testnum") Integer testnum);
}
