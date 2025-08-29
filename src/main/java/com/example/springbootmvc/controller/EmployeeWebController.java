package com.example.springbootmvc.controller;

import com.example.springbootmvc.model.Employee;
import com.example.springbootmvc.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Date;
import java.util.List;

@Controller
@RequestMapping("/employees")
public class EmployeeWebController {

    private final EmployeeService employeeService;

    @Autowired
    public EmployeeWebController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // 顯示所有員工
    @GetMapping
    public String listEmployees(Model model) {
        List<Employee> employees = employeeService.getActiveEmployeesByArea("TW");
        model.addAttribute("employees", employees);
        return "employees/list";
    }

    // 顯示添加員工表單
    @GetMapping("/new")
    public String showAddForm(Model model) {
        model.addAttribute("employee", new Employee());
        return "employees/form";
    }

    // 顯示編輯員工表單
    @GetMapping("/edit/{empNo}")
    public String showEditForm(@PathVariable String empNo, Model model, RedirectAttributes redirectAttributes) {
        return employeeService.getEmployeeById(empNo)
                .map(employee -> {
                    model.addAttribute("employee", employee);
                    return "employees/form";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("error", "員工不存在");
                    return "redirect:/employees";
                });
    }

    // 保存或更新員工
    @PostMapping("/save")
    public String saveEmployee(@ModelAttribute Employee employee, RedirectAttributes redirectAttributes) {
        try {
            employeeService.saveEmployee(employee);
            redirectAttributes.addFlashAttribute("success", "員工資料已成功保存");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "保存員工資料時出錯: " + e.getMessage());
        }
        return "redirect:/employees";
    }

    // 員工離職處理頁面
    @GetMapping("/resign/{empNo}")
    public String showResignForm(@PathVariable String empNo, Model model, RedirectAttributes redirectAttributes) {
        return employeeService.getEmployeeById(empNo)
                .map(employee -> {
                    model.addAttribute("employee", employee);
                    return "employees/resign";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("error", "員工不存在");
                    return "redirect:/employees";
                });
    }

    // 處理員工離職
    @PostMapping("/resign/{empNo}")
    public String processResignation(@PathVariable String empNo, @RequestParam Date outdate, RedirectAttributes redirectAttributes) {
        try {
            employeeService.employeeResignation(empNo, outdate);
            redirectAttributes.addFlashAttribute("success", "員工離職處理成功");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "處理員工離職時出錯: " + e.getMessage());
        }
        return "redirect:/employees";
    }

    // 刪除員工
    @GetMapping("/delete/{empNo}")
    public String deleteEmployee(@PathVariable String empNo, RedirectAttributes redirectAttributes) {
        try {
            boolean deleted = employeeService.deleteEmployee(empNo);
            if (deleted) {
                redirectAttributes.addFlashAttribute("success", "員工資料已成功刪除");
            } else {
                redirectAttributes.addFlashAttribute("error", "員工不存在");
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "刪除員工資料時出錯: " + e.getMessage());
        }
        return "redirect:/employees";
    }
    
    // 搜索員工
    @GetMapping("/search")
    public String searchEmployees(@RequestParam(required = false) String name, Model model) {
        List<Employee> employees;
        if (name != null && !name.isEmpty()) {
            employees = employeeService.searchEmployeesByName(name);
        } else {
            employees = employeeService.getAllEmployees();
        }
        model.addAttribute("employees", employees);
        model.addAttribute("searchName", name);
        return "employees/list";
    }
}
