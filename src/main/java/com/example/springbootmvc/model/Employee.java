package com.example.springbootmvc.model;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "UM_HR_EMP", schema = "UMEC")
public class Employee {

    @Id
    @Column(name = "EMP_NO", length = 50)
    private String empNo;

    @Column(name = "EMP_NAME", length = 50)
    private String empName;

    @Column(name = "EMP_NAME_ENG", length = 50)
    private String empNameEng;

    @Column(name = "SEX_M_OR_F", length = 1)
    private String sexMOrF;

    @Column(name = "AREA_FLAG", length = 50)
    private String areaFlag;

    @Column(name = "AD_ACCOUNT", length = 100)
    private String adAccount;

    @Column(name = "EMAIL", length = 60)
    private String email;

    @Column(name = "TITLE_DEGREE")
    private Integer titleDegree;

    @Column(name = "TITLE_NAME", length = 47)
    private String titleName;

    @Column(name = "DEPT_ID", length = 10)
    private String deptId;

    @Column(name = "DEPT_NAME", length = 80)
    private String deptName;

    @Temporal(TemporalType.DATE)
    @Column(name = "INDATE")
    private Date indate;

    @Temporal(TemporalType.DATE)
    @Column(name = "OUTDATE")
    private Date outdate;

    @Temporal(TemporalType.DATE)
    @Column(name = "CREATE_DATE")
    private Date createDate;

    @Temporal(TemporalType.DATE)
    @Column(name = "UPDATE_DATE")
    private Date updateDate;

    @Column(name = "ENABLE_FLAG", length = 1)
    private String enableFlag;

    @Temporal(TemporalType.DATE)
    @Column(name = "BIRTH")
    private Date birth;

    @Column(name = "JOB", length = 10)
    private String job;

    @Column(name = "CATEGORY", length = 50)
    private String category;

    @Column(name = "EMP_TYPE", length = 1)
    private String empType;

    @Column(name = "EDUCATION", length = 200)
    private String education;

    @Column(name = "EMP_NAME_CHN", length = 50)
    private String empNameChn;

    @Column(name = "BANKID", length = 30)
    private String bankId;

    @Column(name = "BRANCHID", length = 30)
    private String branchId;

    @Column(name = "BANKACCOUNT", length = 200)
    private String bankAccount;

    // Getters and Setters
    public String getEmpNo() {
        return empNo;
    }

    public void setEmpNo(String empNo) {
        this.empNo = empNo;
    }

    public String getEmpName() {
        return empName;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public String getEmpNameEng() {
        return empNameEng;
    }

    public void setEmpNameEng(String empNameEng) {
        this.empNameEng = empNameEng;
    }

    public String getSexMOrF() {
        return sexMOrF;
    }

    public void setSexMOrF(String sexMOrF) {
        this.sexMOrF = sexMOrF;
    }

    public String getAreaFlag() {
        return areaFlag;
    }

    public void setAreaFlag(String areaFlag) {
        this.areaFlag = areaFlag;
    }

    public String getAdAccount() {
        return adAccount;
    }

    public void setAdAccount(String adAccount) {
        this.adAccount = adAccount;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Integer getTitleDegree() {
        return titleDegree;
    }

    public void setTitleDegree(Integer titleDegree) {
        this.titleDegree = titleDegree;
    }

    public String getTitleName() {
        return titleName;
    }

    public void setTitleName(String titleName) {
        this.titleName = titleName;
    }

    public String getDeptId() {
        return deptId;
    }

    public void setDeptId(String deptId) {
        this.deptId = deptId;
    }

    public String getDeptName() {
        return deptName;
    }

    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }

    public Date getIndate() {
        return indate;
    }

    public void setIndate(Date indate) {
        this.indate = indate;
    }

    public Date getOutdate() {
        return outdate;
    }

    public void setOutdate(Date outdate) {
        this.outdate = outdate;
    }

    public Date getCreateDate() {
        return createDate;
    }

    public void setCreateDate(Date createDate) {
        this.createDate = createDate;
    }

    public Date getUpdateDate() {
        return updateDate;
    }

    public void setUpdateDate(Date updateDate) {
        this.updateDate = updateDate;
    }

    public String getEnableFlag() {
        return enableFlag;
    }

    public void setEnableFlag(String enableFlag) {
        this.enableFlag = enableFlag;
    }

    public Date getBirth() {
        return birth;
    }

    public void setBirth(Date birth) {
        this.birth = birth;
    }

    public String getJob() {
        return job;
    }

    public void setJob(String job) {
        this.job = job;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getEmpType() {
        return empType;
    }

    public void setEmpType(String empType) {
        this.empType = empType;
    }

    public String getEducation() {
        return education;
    }

    public void setEducation(String education) {
        this.education = education;
    }

    public String getEmpNameChn() {
        return empNameChn;
    }

    public void setEmpNameChn(String empNameChn) {
        this.empNameChn = empNameChn;
    }

    public String getBankId() {
        return bankId;
    }

    public void setBankId(String bankId) {
        this.bankId = bankId;
    }

    public String getBranchId() {
        return branchId;
    }

    public void setBranchId(String branchId) {
        this.branchId = branchId;
    }

    public String getBankAccount() {
        return bankAccount;
    }

    public void setBankAccount(String bankAccount) {
        this.bankAccount = bankAccount;
    }
}
