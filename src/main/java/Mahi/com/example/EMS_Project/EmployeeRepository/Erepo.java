package Mahi.com.example.EMS_Project.EmployeeRepository;

import Mahi.com.example.EMS_Project.Model.Employee;

import java.util.List;

public interface Erepo extends org.springframework.data.jpa.repository.JpaRepository<Employee,Long> {
    List<Employee> findAllByOrderByIdAsc();
}
