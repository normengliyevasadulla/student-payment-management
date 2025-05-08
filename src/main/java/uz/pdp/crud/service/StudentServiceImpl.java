package uz.pdp.crud.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import uz.pdp.crud.controller.dto.StudentRequest;
import uz.pdp.crud.controller.dto.StudentResponse;
import uz.pdp.crud.entity.RoleEntity;
import uz.pdp.crud.entity.StudentEntity;
import uz.pdp.crud.entity.enums.UserRole;
import uz.pdp.crud.exception.RecordNotFoundException;
import uz.pdp.crud.repository.RoleRepository;
import uz.pdp.crud.repository.StudentRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {
    private final StudentRepository studentRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public StudentResponse create(StudentRequest dto) {
        StudentEntity studentEntity = StudentEntity.builder()
                .firstName(dto.getFirstName())
                .lastName(dto.getLastName())
                .username(dto.getUsername())
                .password(passwordEncoder.encode(dto.getPassword()))
                .phone(dto.getPhone())
                .group(dto.getGroup())
                .major(dto.getMajor())
                .roles(List.of(getRole()))
                .course(dto.getCourse())
                .build();
        StudentEntity save = studentRepository.save(studentEntity);
        return StudentResponse.builder()
                .id(save.getId())
                .firstName(save.getFirstName())
                .lastName(save.getLastName())
                .username(save.getUsername())
                .phone(save.getPhone())
                .group(save.getGroup())
                .major(save.getMajor())
                .course(save.getCourse())
                .build();

    }

    private RoleEntity getRole() {
        return roleRepository.findByRole(UserRole.USER).orElseThrow(() -> new RecordNotFoundException("Role not found"));
    }

    @Override
    public List<StudentResponse> list() {
        List<StudentEntity> students = studentRepository.findAll();
        return students.stream().map(this::mapToResponse).toList();
    }

    @Override
    public StudentResponse getById(int id) {
        StudentEntity student = studentRepository.findById(id)
                .orElseThrow(() -> new RecordNotFoundException("Student not found with id: " + id));
        return mapToResponse(student);
    }

    @Override
    public StudentResponse update(int id, StudentRequest dto) {
        StudentEntity student = studentRepository.findById(id)
                .orElseThrow(() -> new RecordNotFoundException("Student not found with id: " + id));

        student.setFirstName(dto.getFirstName());
        student.setLastName(dto.getLastName());
        student.setUsername(dto.getUsername());
        student.setPhone(dto.getPhone());
        student.setGroup(dto.getGroup());
        student.setMajor(dto.getMajor());
        student.setCourse(dto.getCourse());

        if (dto.getPassword() != null && !dto.getPassword().isBlank()) {
            student.setPassword(passwordEncoder.encode(dto.getPassword()));
        }

        StudentEntity updated = studentRepository.save(student);
        return mapToResponse(updated);
    }

    @Override
    public void delete(int id) {
        StudentEntity student = studentRepository.findById(id)
                .orElseThrow(() -> new RecordNotFoundException("Student not found with id: " + id));
        studentRepository.delete(student);
    }

    @Override
    public Page<StudentEntity> getAll(int page, int size) {
        return studentRepository.findAll(PageRequest.of(page, size));
    }

    private StudentResponse mapToResponse(StudentEntity entity) {
        return StudentResponse.builder()
                .id(entity.getId())
                .firstName(entity.getFirstName())
                .lastName(entity.getLastName())
                .username(entity.getUsername())
                .phone(entity.getPhone())
                .group(entity.getGroup())
                .major(entity.getMajor())
                .course(entity.getCourse())
                .build();
    }
}
