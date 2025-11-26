package com.employee.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.employee.Dao.Departmentdao;
import com.employee.entity.Department;

@Service
public class Departmentservice {
	@Autowired
	Departmentdao d;

	public void adddepartment(Department dept) {

		d.adddepartment(dept);
	}

	public Department getbyid(long id) {

		return d.getbyid(id);
	}
	
	public List<Department> viewalldep() {

		return d.viewalldep();
	}

	public void deletedep(long id) {

		         d.deletedep(id);
		
	}
	
	public void updatedep(Department dp) {
	
	        d.updatedep(dp);
	               
	}
	
	
}