package uz.pdp.crud.controller.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class StudentResponse {
    private int id;
    private String firstName;
    private String lastName;
    private String username;
    private String phone;
    private int course;
    private String group;
    private String major;
}
