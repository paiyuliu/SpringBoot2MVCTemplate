package com.example.springbootmvc.controller;

import com.example.springbootmvc.model.Employee;
import com.example.springbootmvc.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeRestController {

    private final EmployeeService employeeService;

    @Autowired
    public EmployeeRestController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // 獲取所有員工
    @GetMapping
    public ResponseEntity<List<Employee>> getAllEmployees() {
        List<Employee> employees = employeeService.getAllEmployees();
        return new ResponseEntity<>(employees, HttpStatus.OK);
    }

    // 根據ID獲取員工
    @GetMapping("/{empNo}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable String empNo) {
        return employeeService.getEmployeeById(empNo)
                .map(employee -> new ResponseEntity<>(employee, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    // 根據部門獲取員工
    @GetMapping("/department/{deptId}")
    public ResponseEntity<List<Employee>> getEmployeesByDepartment(@PathVariable String deptId) {
        List<Employee> employees = employeeService.getEmployeesByDepartment(deptId);
        return new ResponseEntity<>(employees, HttpStatus.OK);
    }

    // 獲取在職員工
    @GetMapping("/active")
    public ResponseEntity<List<Employee>> getActiveEmployees() {
        List<Employee> employees = employeeService.getActiveEmployees();
        return new ResponseEntity<>(employees, HttpStatus.OK);
    }

    // 根據姓名搜索員工
    @GetMapping("/search")
    public ResponseEntity<List<Employee>> searchEmployeesByName(@RequestParam String name) {
        List<Employee> employees = employeeService.searchEmployeesByName(name);
        return new ResponseEntity<>(employees, HttpStatus.OK);
    }

    // 根據職稱等級和部門查詢
    @GetMapping("/search/title-dept")
    public ResponseEntity<List<Employee>> getEmployeesByTitleAndDepartment(
            @RequestParam Integer titleDegree,
            @RequestParam String deptId) {
        List<Employee> employees = employeeService.getEmployeesByTitleAndDepartment(titleDegree, deptId);
        return new ResponseEntity<>(employees, HttpStatus.OK);
    }

    // 添加新員工
    @PostMapping
    public ResponseEntity<Employee> createEmployee(@RequestBody Employee employee) {
        Employee savedEmployee = employeeService.saveEmployee(employee);
        return new ResponseEntity<>(savedEmployee, HttpStatus.CREATED);
    }

    // 更新員工信息
    @PutMapping("/{empNo}")
    public ResponseEntity<Employee> updateEmployee(@PathVariable String empNo, @RequestBody Employee employee) {
        return employeeService.updateEmployee(empNo, employee)
                .map(updatedEmployee -> new ResponseEntity<>(updatedEmployee, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    // 刪除員工
    @DeleteMapping("/{empNo}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable String empNo) {
        boolean deleted = employeeService.deleteEmployee(empNo);
        if (deleted) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // 員工離職處理
    @PatchMapping("/{empNo}/resign")
    public ResponseEntity<Employee> employeeResignation(
            @PathVariable String empNo,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) Date outdate) {
        return employeeService.employeeResignation(empNo, outdate)
                .map(employee -> new ResponseEntity<>(employee, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
}
