package com.example.restapi.controller.student;

import com.example.restapi.model.student.Student;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private List<Student> students = new ArrayList<>();
    private Long nextId = 1L;

    public StudentController() {
        initializeSampleStudents();
    }

    private void initializeSampleStudents() {
        students.add(new Student(nextId++, "John", "Doe", "john.doe@university.edu", "Computer Science", 3.8));
        students.add(new Student(nextId++, "Jane", "Smith", "jane.smith@university.edu", "Mathematics", 3.9));
        students.add(new Student(nextId++, "Mike", "Johnson", "mike.johnson@university.edu", "Physics", 3.4));
        students.add(new Student(nextId++, "Sarah", "Williams", "sarah.williams@university.edu", "Computer Science", 3.6));
        students.add(new Student(nextId++, "David", "Brown", "david.brown@university.edu", "Chemistry", 3.2));
        students.add(new Student(nextId++, "Emily", "Davis", "emily.davis@university.edu", "Biology", 3.7));
    }

    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {
        return ResponseEntity.ok(students);
    }

    @GetMapping("/{studentId}")
    public ResponseEntity<Student> getStudentById(@PathVariable Long studentId) {
        Optional<Student> student = students.stream()
                .filter(s -> s.getStudentId().equals(studentId))
                .findFirst();
        
        return student.map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/major/{major}")
    public ResponseEntity<List<Student>> getStudentsByMajor(@PathVariable String major) {
        List<Student> filteredStudents = students.stream()
                .filter(student -> student.getMajor().equalsIgnoreCase(major))
                .collect(Collectors.toList());
        
        return ResponseEntity.ok(filteredStudents);
    }

    @GetMapping("/filter")
    public ResponseEntity<List<Student>> filterStudentsByGpa(@RequestParam Double gpa) {
        List<Student> filteredStudents = students.stream()
                .filter(student -> student.getGpa() >= gpa)
                .collect(Collectors.toList());
        
        return ResponseEntity.ok(filteredStudents);
    }

    @PostMapping
    public ResponseEntity<Student> registerNewStudent(@RequestBody Student student) {
        student.setStudentId(nextId++);
        students.add(student);
        return new ResponseEntity<>(student, HttpStatus.CREATED);
    }

    @PutMapping("/{studentId}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long studentId, @RequestBody Student updatedStudent) {
        Optional<Student> existingStudent = students.stream()
                .filter(s -> s.getStudentId().equals(studentId))
                .findFirst();
        
        if (existingStudent.isPresent()) {
            Student student = existingStudent.get();
            student.setFirstName(updatedStudent.getFirstName());
            student.setLastName(updatedStudent.getLastName());
            student.setEmail(updatedStudent.getEmail());
            student.setMajor(updatedStudent.getMajor());
            student.setGpa(updatedStudent.getGpa());
            
            return ResponseEntity.ok(student);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
