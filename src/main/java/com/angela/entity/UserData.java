package com.angela.entity;


import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

@Data
public class UserData {

    @ExcelProperty("name")
    private String name;

    @ExcelProperty("age")
    private Integer age;

    @ExcelProperty("phone")
    private String phone;
}
