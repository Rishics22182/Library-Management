package com.example.Library.Management.service;

import com.example.Library.Management.dto.StudentRequestDTO;
import com.example.Library.Management.dto.StudentResponseDTO;
import com.example.Library.Management.enums.Status;
import com.example.Library.Management.exception.StudentNotFoundException;
import com.example.Library.Management.model.Card;
import com.example.Library.Management.model.Student;
import com.example.Library.Management.repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
public class StudentServiceImpl implements StudentService{
    @Autowired
    StudentRepo studentRepo;

    @Override
    public String addStudent(StudentRequestDTO dto) throws ParseException {
        Student student = new Student();
        student.setAge(dto.getAge());
        student.setName(dto.getName());
        student.setDepartment(dto.getDepartment());
        student.setMobilno(dto.getMobileno());
        student.setMail(dto.getMail());

        Card card = new Card();
        card.setCardStatus(Status.ACTIVATED);
        SimpleDateFormat formate = new SimpleDateFormat("yyyy-mm-dd");
        Date date = formate.parse(LocalDateTime.now().plusYears(4).toString());
        card.setExpiryDate(date);

        card.setStudent(student);
        student.setCard(card);

        studentRepo.save(student);
        return "Student save successfully.";
    }

    @Override
    public StudentResponseDTO findStudent(int studId) {
        Student student = studentRepo.findById(studId)
                .orElseThrow(() -> new StudentNotFoundException("Student not found with id: " + studId));
        return toStudentResponseDTO(student);
    }


    @Override
    public List<StudentResponseDTO> findAll() {
        List<Student> students = studentRepo.findAll();

        List<StudentResponseDTO> dtoList = new ArrayList<>();
        for (Student student : students) {
            StudentResponseDTO dto = toStudentResponseDTO(student);
            dtoList.add(dto);
        }

        return dtoList;
    }

    @Override
    public StudentResponseDTO updateMobile(int studId, String mobileno) {
        Student student = studentRepo.findById(studId)
                .orElseThrow(() -> new StudentNotFoundException("Student not found with id: " + studId));

        student.setMobilno(mobileno);
        Student saved = studentRepo.save(student);
        return toStudentResponseDTO(saved);
    }

    @Override
    public StudentResponseDTO findByMail(String mail) {
        Student student = studentRepo.findByMail(mail);
        if (student == null) {
            throw new StudentNotFoundException("Student not found with mail: " + mail);
        }
        return toStudentResponseDTO(student);
    }

    @Override
    public String deleteById(int studId) {
        studentRepo.deleteById(studId);
        return "Student deleted successfully.";
    }

    private StudentResponseDTO toStudentResponseDTO(Student student) {
        if (student == null) return null;

        StudentResponseDTO dto = new StudentResponseDTO();
        dto.setStuId(student.getStuId());
        dto.setName(student.getName());
        dto.setAge(student.getAge());
        dto.setMobileno(student.getMobilno());
        dto.setDepartment(student.getDepartment());
        dto.setMail(student.getMail());

        Card card = student.getCard();
        if (card != null) {
            dto.setCardId(card.getCardId());
            dto.setCardStatus(card.getCardStatus());
            dto.setExpiryDate(card.getExpiryDate());
        }

        return dto;
    }
}
