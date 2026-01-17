package com.example.Library.Management.controller;
import com.example.Library.Management.dto.StudentRequestDTO;
import com.example.Library.Management.dto.StudentResponseDTO;
import com.example.Library.Management.exception.StudentNotFoundException;
import com.example.Library.Management.service.StudentServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.text.ParseException;
import java.util.List;

@RestController
@RequestMapping("students")
public class StudentController {
    @Autowired
    StudentServiceImpl studentService;

    @PostMapping("/add")
    public ResponseEntity<String> addStudent(@RequestBody StudentRequestDTO request) throws ParseException {
        studentService.addStudent(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body("Student save successfully.");
    }

    @GetMapping("/{studId}")
    public ResponseEntity<StudentResponseDTO> findStudent(@PathVariable int studId) {
        try{
            StudentResponseDTO dto = studentService.findStudent(studId);
            return ResponseEntity.ok(dto);
        } catch (StudentNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/getall")
    public ResponseEntity<List<StudentResponseDTO>> findAll() {
        return ResponseEntity.ok(studentService.findAll());
    }

    @PutMapping("/{studId}")
    public ResponseEntity<StudentResponseDTO> updateMobile(@RequestParam String mobileno, @PathVariable int studId) {
        try{
            StudentResponseDTO dto = studentService.updateMobile(studId, mobileno);
            return ResponseEntity.ok(dto);
        } catch (StudentNotFoundException e) {
            return ResponseEntity.notFound().build();
        }

    }

    @GetMapping("/mail")
    public  ResponseEntity <StudentResponseDTO> findByMail(@PathVariable String mail){
        try{
            StudentResponseDTO dto = studentService.findByMail(mail);
            return ResponseEntity.ok(dto);
        } catch (StudentNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{studId}")
    public ResponseEntity<String> deleteById(@PathVariable int studId){
        try{
            studentService.deleteById(studId);
            return ResponseEntity.ok("Student successfully deleted.");
        } catch (StudentNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }
}