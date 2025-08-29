# Spring Boot MVC 範本專案

這是一個基礎的 Spring Boot MVC 專案範本，包含基本的控制器 (Controller) 和視圖 (View)。

## 專案結構

```
springbootmvc/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── example/
│   │   │           └── springbootmvc/
│   │   │               ├── controller/
│   │   │               │   ├── HomeController.java
│   │   │               │   └── EmployeeController.java
│   │   │               ├── model/
│   │   │               │   └── Employee.java
│   │   │               ├── repository/
│   │   │               │   └── EmployeeRepository.java
│   │   │               ├── service/
│   │   │               │   └── EmployeeService.java
│   │   │               └── SpringBootMvcApplication.java
│   │   └── resources/
│   │       ├── static/
│   │       │   └── css/
│   │       │       └── style.css
│   │       ├── templates/
│   │       │   ├── home.html
│   │       │   ├── greeting.html
│   │       │   └── employee/
│   │       │       ├── list.html
│   │       │       ├── form.html
│   │       │       └── detail.html
│   │       └── application.properties
└── pom.xml
```

## 功能

- 主頁: `/` - 顯示歡迎訊息
- 問候頁面: `/greeting` - 可自訂名稱的問候頁面
- 員工管理:
    - 列表: `/employees` - 顯示所有員工
    - 詳情: `/employees/{id}` - 顯示特定員工資訊
    - 新增: `/employees/new` - 新增員工表單
    - 編輯: `/employees/{id}/edit` - 編輯員工資訊

## 使用技術

- Spring Boot
- Spring MVC
- Thymeleaf (模板引擎)
- Maven (構建工具)
- Spring Data JPA (員工資料存取)

## 如何運行

### 前提條件

- Java Development Kit (JDK) 17 或更高版本
- Maven 3.6 或更高版本

### 運行步驟

1. 在專案根目錄下打開命令提示字元或終端機
2. 執行以下命令來啟動應用：

```
mvn spring-boot:run
```

3. 在瀏覽器中訪問 [http://localhost:8080](http://localhost:8080)

### 打包成 JAR 檔

執行以下命令來建構 JAR 檔：

```
mvn clean package
```

然後可以使用以下命令來運行 JAR 檔：

```
java -jar target/springbootmvc-0.0.1-SNAPSHOT.jar
```

## 擴展專案

### 新增控制器

在 `com.example.springbootmvc.controller` 包下創建新的控制器類。

### 新增視圖

在 `src/main/resources/templates` 目錄下添加新的 HTML 模板。

### 新增靜態資源

在 `src/main/resources/static` 目錄下添加靜態資源（如 CSS、JavaScript、圖片等）。

### 員工功能實現

員工管理功能展示了完整的 CRUD (Create, Read, Update, Delete) 操作：

1. 建立 Employee 模型類別
2. 實現 EmployeeRepository 介面進行資料訪問
3. 開發 EmployeeService 處理業務邏輯
4. 實現 EmployeeController 處理 HTTP 請求和響應
5. 設計相應的 Thymeleaf 視圖模板

### 如何 debug

1. 本地除錯 Spring Boot 應用程式：

+ 在 VS Code 中選擇左側的 "Run and Debug" (執行與除錯) 圖標

+ 從下拉選單中選擇 "Debug Spring Boot Application"

+ 點擊綠色的播放按鈕開始除錯

2. 連接到袁端 Spring Boot 應用程式

+ 首先，您需要以遠端除錯模式啟動您的 Spring Boot 應用程式

```bash
mvn spring-boot:run -Dspring-boot.run.jvmArguments="-Xdebug -Xrunjdwp:transport=dt_socket,server=y,suspend=n,address=5005"
```

+ 然後，在VS Code中選擇"Debug(Attach)" - Remote Spring Boot Application

+ 點擊開始除錯以連接到遠端程序

