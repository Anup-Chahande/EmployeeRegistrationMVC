package com.employee.Service;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.employee.Dao.EmployeeDao;
import com.employee.entity.Employee;

@Service
public class EmployeeService {
	@Autowired
	EmployeeDao ed;

	public void addemployee(Employee data) {

		ed.addemployee(data);
		
		
	}
	
	public List<Employee> getallemployee() {
		
		return ed.getallemployee();
		
	}
	
	public void updateemployee(Employee data){
		
		
		
		 ed.updateemployee(data);
	}
	
	
	public Employee getbyid(Long id) {
	
	return ed.getbyid(id);
	
	}
	
	
	public void deleteemployee(Long id) {
	ed.deleteemployee(id);
	
	
	}
	
	public List<Map<String, Object>> getdepartmentandproducts() {

		return ed.getdepartmentandproducts();
	
	}
	
}
