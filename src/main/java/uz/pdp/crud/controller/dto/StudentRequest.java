package uz.pdp.crud.controller.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class StudentRequest {
    private String firstName;
    private String lastName;
    private String username;
    private String password;
    private String phone;
    private int course;
    private String group;
    private String major;
}
