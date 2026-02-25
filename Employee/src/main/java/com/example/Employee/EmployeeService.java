package com.example.Employee;
import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
@Service
public class EmployeeService {
	 @Autowired
	    private Employee_Repository repo;

	    public Employee save(Employee emp) {
	        return repo.save(emp);
	    }

	    public List<Employee> getAll() {
	        return repo.findAll();
	    }

	    public Employee getById(Long id) {
	        return repo.findById(id).orElse(null);
	    }

	    public Employee update(int id, Employee emp) {
	        Employee existing = repo.findById((long) id).orElse(null);
	        if (existing != null) {
	            existing.setName(emp.getName());
	            existing.setEmail(emp.getEmail());
	            existing.setDepartment(emp.getDepartment());
	            return repo.save(existing);
	        }
	        return null;
	    }

	    public void delete(int id) {
	        repo.deleteById((long) id);
	    }

		public @Nullable Object getAllEmployees() {
			// TODO Auto-generated method stub
			return null;
		}
}
