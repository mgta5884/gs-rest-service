package com.example.restservice;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.validation.annotation.Validated;
import java.util.List;

@Controller
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // 一覧画面表示 GET /employees
    @GetMapping
    public String findAll(Model model) {
        // 全社員リスト
        List<Employee> employees = employeeService.findAll();
        model.addAttribute("employees", employees);

        // 部署ごとにグループ化（Map）
        model.addAttribute("groupByDepartment",
            employeeService.groupByDepartment());

        // 部署ごとの人数（Map）
        model.addAttribute("countByDepartment",
            employeeService.countByDepartment());

        // 営業部の社員（Stream）
        model.addAttribute("salesEmployees",
            employeeService.findSalesEmployees());

        // IDと名前のMap
        model.addAttribute("idNameMap",
            employeeService.getIdNameMap());

        return "employees";
    }

    // 部署と名前で検索 GET /employees/search
    @GetMapping("/search")
    public String search(
        @RequestParam String department,
        @RequestParam String name,
        Model model
    ) {
        List<Employee> employees =
            employeeService.findByDepartmentAndName(department, name);
        model.addAttribute("employees", employees);
        return "employees";
    }

    // 登録 POST /employees
    @PostMapping
    @ResponseBody
    public String insert(@RequestBody @Validated Employee employee) {
        employeeService.insert(employee);
        return "登録しました";
    }

    // 削除 DELETE /employees/{id}
    @DeleteMapping("/{id}")
    @ResponseBody
    public String delete(@PathVariable int id) {
        employeeService.delete(id);
        return "削除しました";
    }
}