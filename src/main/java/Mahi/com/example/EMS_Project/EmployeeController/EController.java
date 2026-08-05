package Mahi.com.example.EMS_Project.EmployeeController;

import Mahi.com.example.EMS_Project.EmployeeService.Eservice;
import Mahi.com.example.EMS_Project.Model.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = {
        "http://localhost:5173",
        "http://localhost:4173",
        "https://employee-frontend-mine-d596.vercel.app",
        "https://ems-frontend-new-cyan.vercel.app"
})
public class EController {

    @Autowired
    private Eservice service;


    @GetMapping("/employees")
    public ResponseEntity<List<Employee>> getAllEmployees() {

        return new ResponseEntity<>(service.getAllEmployees(), HttpStatus.OK);
    }

    @GetMapping("/employees/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable Long id) {
        Employee employee = service.getEmployeeById(id);

        if (employee != null)
            return new ResponseEntity<>(employee, HttpStatus.OK);
        else
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping("/employees")
    public ResponseEntity<?> addEmployee(@RequestBody Employee e) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(service.addEmployee(e));
        } catch (Exception exception) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(exception.getMessage());
        }
    }
    @PutMapping("/employees/{id}")
    public ResponseEntity<Employee> updateEmployee(
            @PathVariable Long id,
            @RequestBody Employee employee) {

        Employee updatedEmployee = service.updateEmployee(id, employee);

        if (updatedEmployee != null) {
            return new ResponseEntity<>(updatedEmployee, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    @DeleteMapping("/employees/{id}")
    public ResponseEntity<String> deleteEmployee(
            @PathVariable Long id) {

        boolean deleted = service.deleteEmployee(id);

        if (deleted) {
            return new ResponseEntity<>(
                    "Employee Deleted Successfully",
                    HttpStatus.OK);
        } else {
            return new ResponseEntity<>(
                    "Employee Not Found",
                    HttpStatus.NOT_FOUND);
        }
    }
}
