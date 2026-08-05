package Mahi.com.example.EMS_Project.EmployeeService;

import Mahi.com.example.EMS_Project.EmployeeRepository.Erepo;
import Mahi.com.example.EMS_Project.Model.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class Eservice {

    @Autowired
    private Erepo repo;

    public List<Employee> getAllEmployees() {

         return repo.findAll();
    }

    public Employee getEmployeeById(int id) {

        return repo.findById(id).orElse(new Employee());
    }

    public Employee addEmployee(Employee e) {

        return repo.save(e);
    }

    public Employee updateEmployee(int id, Employee employee) {

            Employee existingEmployee =
                    repo.findById(id)
                            .orElseThrow(() ->
                                    new RuntimeException("Employee not found"));

            existingEmployee.setName(employee.getName());
            existingEmployee.setEmail(employee.getEmail());
            existingEmployee.setDepartment(employee.getDepartment());
            existingEmployee.setSalary(employee.getSalary());
            existingEmployee.setContact(employee.getContact());
            existingEmployee.setStatus(employee.getStatus());

            return repo.save(existingEmployee);
        }

    public boolean deleteEmployee(int id) {


            if (repo.existsById(id)) {

                repo.deleteById(id);

                return true;
            }

            return false;
        }
    }


