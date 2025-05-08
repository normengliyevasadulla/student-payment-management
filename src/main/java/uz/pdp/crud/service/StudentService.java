package uz.pdp.crud.service;

import org.springframework.data.domain.Page;
import uz.pdp.crud.controller.dto.StudentRequest;
import uz.pdp.crud.controller.dto.StudentResponse;
import uz.pdp.crud.entity.StudentEntity;

import java.util.List;

public interface StudentService {
    StudentResponse create(StudentRequest dto);
    List<StudentResponse> list();
    StudentResponse getById(int id);
    StudentResponse update(int id, StudentRequest dto);
    void delete(int id);
    Page<StudentEntity> getAll(int page, int size);
}
