package com.example.firstrestservice;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.ResponseEntity;

import com.example.firstrestservice.entity.MarksEntity;
import com.example.firstrestservice.entity.StudentEntity;
import com.example.p1.Mcontroller;

@SpringBootTest
class FirstrestserviceApplicationTests {

    @Autowired
    @Qualifier("c1Controller")
    public Mcontroller ob;

    // f1
    @Test
    void testWelcomeMessage() {
        ResponseEntity<String> response = ob.f1();
        assertEquals("welcome to Spring rest services", response.getBody());
    }

    // f2
    @Test
    void testGetAllStudents() {
        List<StudentEntity> students = ob.f2();
        assertNotNull(students);
        assertTrue(students.size() >= 5);
    }

    // f3
    @Test
    void testGetStudentByIdFound() {
        Optional<StudentEntity> student = ob.f3(1001);
        assertTrue(student.isPresent());
    }

    @Test
    void testGetStudentByIdNotFound() {
        Optional<StudentEntity> student = ob.f3(9999);
        assertTrue(student.isEmpty());
    }

    // f4
    @Test
    void testGetStudentByFirstnameFound() {
        ResponseEntity<StudentEntity> response = ob.f4("Alice");
        assertEquals(200, response.getStatusCodeValue());
        assertEquals("Alice", response.getBody().getFirstname());
    }

    @Test
    void testGetStudentByFirstnameNotFound() {
        ResponseEntity<StudentEntity> response = ob.f4("Unknown");
        assertEquals(404, response.getStatusCodeValue());
    }

    // f5
    @Test
    void testGetStudentByFullNameFound() {
        ResponseEntity<StudentEntity> response = ob.f5("charlie", "chaplin");
        assertEquals(200, response.getStatusCodeValue());
        assertEquals("charlie", response.getBody().getFirstname());
    }

    @Test
    void testGetStudentByFullNameNotFound() {
        ResponseEntity<StudentEntity> response = ob.f5("No", "Name");
        assertEquals(404, response.getStatusCodeValue());
    }

    // f6
    @Test
    void testAddStudentSuccessAndDelete() {
        StudentEntity newStudent = new StudentEntity();
        newStudent.setStudentid(2001);
        newStudent.setFirstname("Temp");
        newStudent.setLastname("User");
        ResponseEntity<String> response = ob.f6(newStudent);
        assertEquals("Record added", response.getBody());

        // cleanup
        ResponseEntity<String> delResponse = ob.f7(2001);
        assertEquals("Record Deleted", delResponse.getBody());
    }

    @Test
    void testAddStudentDuplicateId() {
        StudentEntity duplicate = new StudentEntity();
        duplicate.setStudentid(1001); // already exists
        duplicate.setFirstname("Danny");
        duplicate.setLastname("S");
        ResponseEntity<String> response = ob.f6(duplicate);
        assertEquals(400, response.getStatusCodeValue());
    }

    // f7
    @Test
    void testDeleteStudentNotFound() {
        ResponseEntity<String> response = ob.f7(9999);
        assertEquals(404, response.getStatusCodeValue());
    }

    @Test
    void testDeleteStudentException() {
        ResponseEntity<String> response = ob.f7(-1);
        assertEquals(400, response.getStatusCodeValue());
    }

    // f8
    @Test
    void testUpdateStudentFound() {
        StudentEntity student = new StudentEntity();
        student.setStudentid(1002);
        student.setFirstname("AliceUpdated");
        student.setLastname("M");
        ResponseEntity<String> response = ob.f8(student);
        assertEquals("Record Updated", response.getBody());
    }

    @Test
    void testUpdateStudentNotFound() {
        StudentEntity student = new StudentEntity();
        student.setStudentid(9999);
        student.setFirstname("Ghost");
        student.setLastname("User");
        ResponseEntity<String> response = ob.f8(student);
        assertEquals(404, response.getStatusCodeValue());
    }

    @Test
    void testUpdateStudentException() {
        ResponseEntity<String> response = ob.f8(null);
        assertEquals(400, response.getStatusCodeValue());
    }

    // f9
    @Test
    void testFindPatternPositive() {
        List<StudentEntity> students = ob.f9("Da");
        assertTrue(students.stream().anyMatch(s -> s.getFirstname().equals("Danny")));
    }

    @Test
    void testFindPatternNegative() {
        List<StudentEntity> students = ob.f9("ZZZ");
        assertTrue(students.isEmpty());
    }

    // f10
    @Test
    void testGetStudentCase() {
        List<String> names = ob.f10();
        assertNotNull(names);
        assertTrue(names.size() >= 5);
    }

    // f12
    @Test
    void testAddMarksSuccess() {
        MarksEntity marks = new MarksEntity();
        marks.setTestno(2);
        marks.setSubject1(90);
        marks.setSubject2(85);
        marks.setSubject3(88);

        StudentEntity student = new StudentEntity();
        student.setStudentid(1003); // James
        marks.setStudent(student);

        ResponseEntity<String> response = ob.f12(marks);
        assertEquals("Record added", response.getBody());
    }

    @Test
    void testAddMarksInvalidStudent() {
        MarksEntity marks = new MarksEntity();
        marks.setTestno(3);
        marks.setSubject1(90);
        marks.setSubject2(85);
        marks.setSubject3(80);

        StudentEntity student = new StudentEntity();
        student.setStudentid(9999); // non-existent student
        marks.setStudent(student);

        ResponseEntity<String> response = ob.f12(marks);
        assertEquals(400, response.getStatusCodeValue());
    }

    // f11
    @Test
    void testGetMarksByTestNoFound() {
        List<String[]> marks = ob.f11(1);
        assertNotNull(marks);
        assertTrue(marks.size() >= 3);
    }

    @Test
    void testGetMarksByTestNoNotFound() {
        List<String[]> marks = ob.f11(999);
        assertNotNull(marks);
        assertTrue(marks.isEmpty());
    }
}
