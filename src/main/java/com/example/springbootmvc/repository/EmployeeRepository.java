package com.example.springbootmvc.repository;

import com.example.springbootmvc.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, String> {

    // 根據部門查詢員工
    List<Employee> findByDeptId(String deptId);
    
    // 查詢在職員工
    List<Employee> findByEnableFlag(String enableFlag);
    
    // 根據姓名模糊查詢
    List<Employee> findByEmpNameContaining(String name);
    
    // 自定義查詢 - 根據職稱等級和部門查詢
    @Query("SELECT e FROM Employee e WHERE e.titleDegree = :titleDegree AND e.deptId = :deptId")
    List<Employee> findByTitleDegreeAndDeptId(@Param("titleDegree") Integer titleDegree, @Param("deptId") String deptId);

    @Query("SELECT e FROM Employee e WHERE e.areaFlag = :areaFlag AND e.enableFlag = :enableFlag")
    List<Employee> findByAreaFlagAndEnableFlag(@Param("areaFlag") String areaFlag, @Param("enableFlag") String enableFlag);
}
