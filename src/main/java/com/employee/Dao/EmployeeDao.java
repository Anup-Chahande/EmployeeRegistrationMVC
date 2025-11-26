package com.employee.Dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.GetMapping;

import com.employee.entity.Employee;

@Repository
public class EmployeeDao {

	@Autowired
	private JdbcTemplate jdbcTamplete;

	public static class Employeerowmapper implements RowMapper<Employee> {
		@Override
		public Employee mapRow(ResultSet rs, int rowNum) throws SQLException {

			Employee en = new Employee();

			en.setId(rs.getLong("id"));
			en.setEmployeeId(rs.getString("employee_id"));
			en.setFirstName(rs.getString("first_name"));
			en.setLastName(rs.getNString("last_name"));
			en.setEmail(rs.getString("email"));
			en.setGender(rs.getString("gender"));
			en.setDepartment(rs.getString("department"));
			en.setJobTitle(rs.getString("job_title"));
			en.setStartDate(rs.getString("start_date"));
			en.setDateOfBirth(rs.getString("date_of_birth"));
			en.setAddress(rs.getString("address"));
			en.setCity(rs.getString("city"));
			en.setState(rs.getString("state"));
			en.setPhotofilename(rs.getString("photofilename"));
			en.setPhoto(rs.getBytes("photo"));

			return en;

		}

	}

	public List<Employee> getallemployee() {

		String query = "select * from empl";
		return jdbcTamplete.query(query, new Employeerowmapper());

	}

	public void addemployee(Employee data) {

	    String query = "INSERT INTO empl (employee_id, first_name, last_name, email, gender, department, job_title, start_date, date_of_birth, address, city, state, photofilename, photo) "
	            + "VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

	    jdbcTamplete.update(query,
	            data.getEmployeeId(),
	            data.getFirstName(),
	            data.getLastName(),
	            data.getEmail(),
	            data.getGender(),
	            data.getDepartment(),
	            data.getJobTitle(),
	            data.getStartDate(),
	            data.getDateOfBirth(),
	            data.getAddress(),
	            data.getCity(),
	            data.getState(),
	            data.getPhotofilename(),
	            data.getPhoto()
	    );
	}

	
	public void updateemployee(Employee data) {
	    String query = "UPDATE empl SET employee_id = ?, first_name = ?, last_name = ?, email = ?, gender = ?, department = ?, job_title = ?, start_date = ?, date_of_birth = ?, address = ?, city = ?, state = ?, photofilename = ?, photo = ? WHERE id = ?";

	    jdbcTamplete.update(query,
	            data.getEmployeeId(),
	            data.getFirstName(),
	            data.getLastName(),
	            data.getEmail(),
	            data.getGender(),
	            data.getDepartment(),
	            data.getJobTitle(),
	            data.getStartDate(),
	            data.getDateOfBirth(),
	            data.getAddress(),
	            data.getCity(),
	            data.getState(),
	            data.getPhotofilename(),
	            data.getPhoto(),
	            data.getId()
	    );
	}

	
	
	
	public Employee getbyid(Long id) {
		
		String str="select * from empl where id = ?";
		      
		
	return	jdbcTamplete.queryForObject(str, new Employeerowmapper(),id);
		
		 
		
		
	}
	
	public void deleteemployee(Long id) {
		
		String str="delete from empl where id = ?";
		         
		jdbcTamplete.update(str,id);
		
	
		
		
		
	}
	
	
	
	
	
	
	

	
	
	public List<Map<String, Object>> getdepartmentandproducts() {

		String sql = "SELECT e.id, e.employee_id, e.first_name, e.email, e.department, e.start_date, " +
	             "d.depid AS dept_id, d.section AS dept_section, d.name AS department_name " +
	             "FROM empl e " +
	             "LEFT JOIN department d ON e.department = d.name";

	return jdbcTamplete.queryForList(sql);}}

	
	
	
	
