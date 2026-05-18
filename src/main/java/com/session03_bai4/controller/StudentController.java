package com.session03_bai4.controller;


import com.session03_bai4.model.Student;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/sinhvien")
public class StudentController {

    @GetMapping(
            produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE}
    )
    public List<Student> getDanhSachSinhVien() {
        List<Student> danhSach = new ArrayList<>();

        danhSach.add(new Student("SV001", "Nguyen Van An", 8.5));
        danhSach.add(new Student("SV002", "Tran Thi Bich", 7.8));
        danhSach.add(new Student("SV003", "Le Hoang Nam", 9.0));

        return danhSach;
    }
}
