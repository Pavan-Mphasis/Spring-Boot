package com.example.CRUD;

import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/students")
public class StudentController {

    private Map<Integer, Student> studentDB = new HashMap<>();
    private int currentId = 1;

    // CREATE
    @PostMapping
    public String createStudent(@RequestBody Student student) {
        student.setId(currentId++);
        studentDB.put(student.getId(), student);
        return "Student created with ID: " + student.getId();
    }

    // READ ALL
    @GetMapping
    public Collection<Student> getAllStudents() {
        return studentDB.values();
    }

    // READ ONE
    @GetMapping("/{id}")
    public Student getStudent(@PathVariable int id) {
        return studentDB.get(id);
    }

    // UPDATE
    @PutMapping("/{id}")
    public String updateStudent(@PathVariable int id, @RequestBody Student student) {
        if (!studentDB.containsKey(id)) {
            return "Student not found";
        }
        student.setId(id);
        studentDB.put(id, student);
        return "Student updated with ID: " + id;
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id) {
        if (studentDB.remove(id) == null) {
            return "Student not found";
        }
        return "Student deleted with ID: " + id;
    }
}


