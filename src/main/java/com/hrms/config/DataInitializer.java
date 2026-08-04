//package com.hrms.config;
//
//import com.hrms.entity.Department;
//import com.hrms.entity.Employee;
//import com.hrms.entity.Role;
//import com.hrms.repository.DepartmentRepository;
//import com.hrms.repository.EmployeeRepository;
//import com.hrms.repository.RoleRepository;
//import org.springframework.boot.CommandLineRunner;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.stereotype.Component;
//import org.springframework.transaction.annotation.Transactional;
//import java.util.HashSet;
//import java.util.Set;
//
//@Component
//public class DataInitializer implements CommandLineRunner {
//
//    private final RoleRepository roleRepository;
//    private final DepartmentRepository departmentRepository;
//    private final EmployeeRepository employeeRepository;
//    private final PasswordEncoder passwordEncoder;
//
//    public DataInitializer(RoleRepository roleRepository,
//                           DepartmentRepository departmentRepository,
//                           EmployeeRepository employeeRepository,
//                           PasswordEncoder passwordEncoder) {
//        this.roleRepository = roleRepository;
//        this.departmentRepository = departmentRepository;
//        this.employeeRepository = employeeRepository;
//        this.passwordEncoder = passwordEncoder;
//    }
//
//    @Override
//    @Transactional
//    public void run(String... args) {
//        // Create Roles
//        createRoleIfNotFound("ADMIN");
//        createRoleIfNotFound("HR");
//        createRoleIfNotFound("MANAGER");
//        createRoleIfNotFound("EMPLOYEE");
//
//        // Create Departments
//        Department itDept = createDepartmentIfNotFound("IT", "Information Technology", "John Doe");
//        Department hrDept = createDepartmentIfNotFound("HR", "Human Resources", "Jane Smith");
//        Department financeDept = createDepartmentIfNotFound("Finance", "Finance Department", "Bob Johnson");
//
//        // Create Admin User
//        if (!employeeRepository.existsByEmail("admin@hrms.com")) {
//            Employee admin = new Employee();
//            admin.setEmployeeId("ADMIN001");
//            admin.setFirstName("Admin");
//            admin.setLastName("User");
//            admin.setEmail("admin@hrms.com");
//            admin.setPassword(passwordEncoder.encode("admin123"));
//            admin.setDesignation("System Administrator");
//            admin.setDepartment(itDept);
//
//            Set<Role> adminRoles = new HashSet<>();
//            roleRepository.findByName("ADMIN").ifPresent(adminRoles::add);
//            roleRepository.findByName("HR").ifPresent(adminRoles::add);
//            admin.setRoles(adminRoles);
//
//            employeeRepository.save(admin);
//            System.out.println("✅ Admin user created: admin@hrms.com / admin123");
//        }
//
//        // Create HR User
//        if (!employeeRepository.existsByEmail("hr@hrms.com")) {
//            Employee hr = new Employee();
//            hr.setEmployeeId("HR001");
//            hr.setFirstName("HR");
//            hr.setLastName("Manager");
//            hr.setEmail("hr@hrms.com");
//            hr.setPassword(passwordEncoder.encode("hr123"));
//            hr.setDesignation("HR Manager");
//            hr.setDepartment(hrDept);
//
//            Set<Role> hrRoles = new HashSet<>();
//            roleRepository.findByName("HR").ifPresent(hrRoles::add);
//            hr.setRoles(hrRoles);
//
//            employeeRepository.save(hr);
//            System.out.println("✅ HR user created: hr@hrms.com / hr123");
//        }
//
//        System.out.println("✅ Data initialization completed!");
//    }
//
//    private void createRoleIfNotFound(String roleName) {
//        if (!roleRepository.findByName(roleName).isPresent()) {
//            Role role = new Role();
//            role.setName(roleName);
//            role.setDescription(roleName + " Role");
//            roleRepository.save(role);
//            System.out.println("✅ Role created: " + roleName);
//        }
//    }
//
//    private Department createDepartmentIfNotFound(String name, String description, String headName) {
//        Department department = departmentRepository.findByName(name);
//        if (department == null) {
//            department = new Department();
//            department.setName(name);
//            department.setDescription(description);
//            department.setHeadName(headName);
//            department = departmentRepository.save(department);
//            System.out.println("✅ Department created: " + name);
//        }
//        return department;
//    }
//}










package com.hrms.config;

import com.hrms.entity.Department;
import com.hrms.entity.Employee;
import com.hrms.entity.Role;
import com.hrms.repository.DepartmentRepository;
import com.hrms.repository.EmployeeRepository;
import com.hrms.repository.RoleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import java.util.HashSet;
import java.util.Set;

@Component
public class DataInitializer implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final DepartmentRepository departmentRepository;
    private final EmployeeRepository employeeRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(RoleRepository roleRepository,
                           DepartmentRepository departmentRepository,
                           EmployeeRepository employeeRepository,
                           PasswordEncoder passwordEncoder) {
        this.roleRepository = roleRepository;
        this.departmentRepository = departmentRepository;
        this.employeeRepository = employeeRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public void run(String... args) {
        // Create Roles - Simple check
        createRoleIfNotFound("ADMIN");
        createRoleIfNotFound("HR");
        createRoleIfNotFound("MANAGER");
        createRoleIfNotFound("EMPLOYEE");

        // Create Departments - Simple check
        Department itDept = getOrCreateDepartment("IT", "Information Technology", "John Doe");
        Department hrDept = getOrCreateDepartment("HR", "Human Resources", "Jane Smith");
        Department financeDept = getOrCreateDepartment("Finance", "Finance Department", "Bob Johnson");

        // Create Users
        createUser("admin@hrms.com", "ADMIN001", "Admin", "User", "admin123", "System Administrator", itDept, new String[]{"ADMIN", "HR"});
        createUser("hr@hrms.com", "HR001", "HR", "Manager", "hr123", "HR Manager", hrDept, new String[]{"HR"});
        createUser("manager@hrms.com", "MGR001", "Manager", "User", "manager123", "Department Manager", itDept, new String[]{"MANAGER"});
        createUser("employee@hrms.com", "EMP001", "Employee", "User", "employee123", "Software Developer", itDept, new String[]{"EMPLOYEE"});

        System.out.println("✅ Data initialization completed!");
    }

    private void createRoleIfNotFound(String roleName) {
        if (roleRepository.findByName(roleName).isEmpty()) {
            Role role = new Role();
            role.setName(roleName);
            role.setDescription(roleName + " Role");
            roleRepository.save(role);
            System.out.println("✅ Role created: " + roleName);
        }
    }

    private Department getOrCreateDepartment(String name, String description, String headName) {
        return departmentRepository.findByName(name)
                .orElseGet(() -> {
                    Department dept = new Department();
                    dept.setName(name);
                    dept.setDescription(description);
                    dept.setHeadName(headName);
                    System.out.println("✅ Department created: " + name);
                    return departmentRepository.save(dept);
                });
    }

    private void createUser(String email, String empId, String firstName, String lastName,
                            String password, String designation, Department dept, String[] roleNames) {
        if (!employeeRepository.existsByEmail(email)) {
            Employee employee = new Employee();
            employee.setEmployeeId(empId);
            employee.setFirstName(firstName);
            employee.setLastName(lastName);
            employee.setEmail(email);
            employee.setPassword(passwordEncoder.encode(password));
            employee.setDesignation(designation);
            employee.setDepartment(dept);

            Set<Role> roles = new HashSet<>();
            for (String roleName : roleNames) {
                roleRepository.findByName(roleName).ifPresent(roles::add);
            }
            employee.setRoles(roles);

            employeeRepository.save(employee);
            System.out.println("✅ User created: " + email + " / " + password);
        }
    }
}