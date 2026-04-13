package com.example.restservice;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import java.util.stream.Collector;
import java.util.stream.Collectors;

@Service
public class EmployeeService {

    private final EmployeeMapper employeeMapper;

    public EmployeeService(EmployeeMapper employeeMapper) {
        this.employeeMapper = employeeMapper;
    }

    // 一覧取得
    public List<Employee> findAll() {
        return employeeMapper.findAll();
    }

    // 1件取得
    public Employee findById(int id) {
        return employeeMapper.findById(id);
    }

    // 登録
    public void insert(Employee employee) {
        employeeMapper.insert(employee);
    }

    // 削除
    public void delete(int id) {
        employeeMapper.delete(id);
    }

    // 部署名と名前で検索（@Param）
    public List<Employee> findByDepartmentAndName(String department, String name) {
        return employeeMapper.findByDepartmentAndName(department, name);
    }

    // 部署ごとに社員をグループ化（StreamとMapを使用）
    public Map<String, List<Employee>> groupByDepartment() {
        return employeeMapper.findAll()
                .stream()
                .collect(Collectors.groupingBy(Employee::getDepartment));
    }

    // 部署ごとの社員数を集計（StreamとMapを使用）
    public Map<String, Long> countByDepartment() {
        return employeeMapper.findAll()
                .stream()
                .collect(Collectors.groupingBy(
                    Employee::getDepartment,
                    Collectors.counting()
                ));
    }
    // 部署名で「営業部」と一致する社員を取得
    public List<Employee> findSalesEmployees() {
        return  employeeMapper.findAll().stream()
                .filter(e -> e.getDepartment().equals("営業部")).collect(Collectors.toList());
    }

    public Map<Integer, String> getIdNameMap() {
        return employeeMapper.findAll()
                .stream()
                .collect(Collectors.toMap(
                    Employee::getId,
                    Employee::getName)
                );
    }

    public void printAllNames() {
        List<Employee> employees = employeeMapper.findAll();
        for(Employee e: employees) {
            System.out.println(e.getName());
        }
    }

    public void printAllNames1() {
        List<Employee> employees = employeeMapper.findAll();
        for(int i = 0; i < employees.size(); i++) {
            System.out.println(employees.get(i).getName());
        }
    }

    public void printCountByDepartment() {
        List<Employee> employees = employeeMapper.findAll();
        Map<String, Integer> countMap = new HashMap<>();

        for(Employee e : employees) {
            String dept = e.getDepartment();
            if(countMap.containsKey(dept)) {
                countMap.put(dept, countMap.get(dept) + 1);
            } else {
                countMap.put(dept, 1);
            }
        }

        for(Map.Entry<String, Integer> entry : countMap.entrySet()) {
            System.out.println(entry.getKey() + ":" + entry.getValue() + "人");
        }
    }
}