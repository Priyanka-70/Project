package com.example.Employee;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.Employee.Employee;
import com.example.Employee.EmployeeService;

@RestController
@RequestMapping("/employees")
@CrossOrigin
public class Employee_Controller {
	@Autowired
	EmployeeService service;

    @GetMapping
    public List<Employee> getAll() { return service.getAll(); }

    @PostMapping
    public Employee add(@RequestBody Employee emp) { return service.save(emp); }

    @PutMapping("/{id}")
    public Employee update(@PathVariable int id, @RequestBody Employee emp) {
        return service.update(id, emp);
    }
    
    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id) {
        service.delete(id);
    }
}