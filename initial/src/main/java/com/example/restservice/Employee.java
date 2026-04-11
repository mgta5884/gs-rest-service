package com.example.restservice;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class Employee {

    private int id;

    @NotBlank(message = "名前は必須です")
    private String name;

    @NotBlank(message = "部署は必須です")
    private String department;

    @Email(message = "メールアドレスの形式が正しくありません")
    private String email;

    // Getter
    public int getId() { return id; }
    public String getName() { return name; }
    public String getDepartment() { return department; }
    public String getEmail() { return email; }

    // Setter
    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setDepartment(String department) { this.department = department; }
    public void setEmail(String email) { this.email = email; }
}