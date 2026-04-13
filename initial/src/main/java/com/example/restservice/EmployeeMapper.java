package com.example.restservice;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface EmployeeMapper {

    // 一覧取得
    List<Employee> findAll();

    // 1件取得
    Employee findById(int id);

    // メール取得
    Employee findByEmail(String email);

    // 登録
    void insert(Employee employee);

    // 削除
    void delete(int id);

    // 部署名と名前で検索（@Paramを使った複数条件検索）
    List<Employee> findByDepartmentAndName(
        @Param("department") String department,
        @Param("name") String name
    );
}