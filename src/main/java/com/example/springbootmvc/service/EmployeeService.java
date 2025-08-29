package com.example.springbootmvc.service;

import com.example.springbootmvc.model.Employee;
import com.example.springbootmvc.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    @Autowired
    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    // 獲取所有員工
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    // 根據ID獲取員工
    public Optional<Employee> getEmployeeById(String empNo) {
        return employeeRepository.findById(empNo);
    }

    // 根據部門獲取員工
    public List<Employee> getEmployeesByDepartment(String deptId) {
        return employeeRepository.findByDeptId(deptId);
    }

    // 獲取在職員工
    public List<Employee> getActiveEmployees() {
        return employeeRepository.findByEnableFlag("Y");
    }

    // 根據姓名搜索員工
    public List<Employee> searchEmployeesByName(String name) {
        return employeeRepository.findByEmpNameContaining(name);
    }

    // 添加新員工
    @Transactional
    public Employee saveEmployee(Employee employee) {
        // 設置創建日期
        if (employee.getCreateDate() == null) {
            employee.setCreateDate(new Date());
        }
        // 更新日期
        employee.setUpdateDate(new Date());
        return employeeRepository.save(employee);
    }

    // 更新員工信息
    @Transactional
    public Optional<Employee> updateEmployee(String empNo, Employee employeeDetails) {
        return employeeRepository.findById(empNo)
                .map(employee -> {
                    // 更新基本信息
                    employee.setEmpName(employeeDetails.getEmpName());
                    employee.setEmpNameEng(employeeDetails.getEmpNameEng());
                    employee.setEmpNameChn(employeeDetails.getEmpNameChn());
                    employee.setSexMOrF(employeeDetails.getSexMOrF());
                    employee.setAreaFlag(employeeDetails.getAreaFlag());
                    employee.setAdAccount(employeeDetails.getAdAccount());
                    employee.setEmail(employeeDetails.getEmail());
                    employee.setTitleDegree(employeeDetails.getTitleDegree());
                    employee.setTitleName(employeeDetails.getTitleName());
                    employee.setDeptId(employeeDetails.getDeptId());
                    employee.setDeptName(employeeDetails.getDeptName());
                    employee.setIndate(employeeDetails.getIndate());
                    employee.setOutdate(employeeDetails.getOutdate());
                    employee.setEnableFlag(employeeDetails.getEnableFlag());
                    employee.setBirth(employeeDetails.getBirth());
                    employee.setJob(employeeDetails.getJob());
                    employee.setCategory(employeeDetails.getCategory());
                    employee.setEmpType(employeeDetails.getEmpType());
                    employee.setEducation(employeeDetails.getEducation());
                    employee.setBankId(employeeDetails.getBankId());
                    employee.setBranchId(employeeDetails.getBranchId());
                    employee.setBankAccount(employeeDetails.getBankAccount());
                    
                    // 更新日期
                    employee.setUpdateDate(new Date());
                    
                    return employeeRepository.save(employee);
                });
    }

    // 刪除員工
    @Transactional
    public boolean deleteEmployee(String empNo) {
        return employeeRepository.findById(empNo)
                .map(employee -> {
                    employeeRepository.delete(employee);
                    return true;
                })
                .orElse(false);
    }

    // 員工離職處理
    @Transactional
    public Optional<Employee> employeeResignation(String empNo, Date outdate) {
        return employeeRepository.findById(empNo)
                .map(employee -> {
                    employee.setOutdate(outdate);
                    employee.setEnableFlag("N");
                    employee.setUpdateDate(new Date());
                    return employeeRepository.save(employee);
                });
    }

    // 根據職稱等級和部門查詢
    public List<Employee> getEmployeesByTitleAndDepartment(Integer titleDegree, String deptId) {
        return employeeRepository.findByTitleDegreeAndDeptId(titleDegree, deptId);
    }

    // 根據區域獲取在職員工
    public List<Employee> getActiveEmployeesByArea(String areaFlag) {
        return employeeRepository.findByAreaFlagAndEnableFlag(areaFlag, "Y");
    }
}
