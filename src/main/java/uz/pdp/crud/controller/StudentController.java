package uz.pdp.crud.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;
import uz.pdp.crud.controller.dto.StudentRequest;
import uz.pdp.crud.controller.dto.StudentResponse;
import uz.pdp.crud.entity.StudentEntity;
import uz.pdp.crud.service.StudentServiceImpl;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class StudentController {
    private final StudentServiceImpl studentService;

    @PostMapping("/add")
    public StudentResponse add(@RequestBody StudentRequest request) {
        return studentService.create(request);
    }

    @GetMapping
    public Page<StudentEntity> getAll(@RequestParam(defaultValue = "0") int page,
                                      @RequestParam(defaultValue = "20") int size) {
        return studentService.getAll(page, size);
    }

    @GetMapping("/{id}")
    public StudentResponse getById(@PathVariable int id) {
       return studentService.getById(id);
    }

    @PutMapping("/{id}")
    public StudentResponse update(@PathVariable int id, @RequestBody @Valid StudentRequest dto) {
        return studentService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id) {
        studentService.delete(id);
    }

    @GetMapping("/list")
    public List<StudentResponse> list(){
       return studentService.list();
    }

}
