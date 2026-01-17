package com.example.Library.Management.service;

import com.example.Library.Management.dto.StudentRequestDTO;
import com.example.Library.Management.dto.StudentResponseDTO;
import com.example.Library.Management.model.Student;

import java.text.ParseException;
import java.util.List;

public interface StudentService {
    String addStudent(StudentRequestDTO dto) throws ParseException;
    StudentResponseDTO findStudent(int studId);
    List<StudentResponseDTO> findAll();
    StudentResponseDTO updateMobile(int studId, String mobileno);
    StudentResponseDTO findByMail(String mail);
    String deleteById(int studId);
}
