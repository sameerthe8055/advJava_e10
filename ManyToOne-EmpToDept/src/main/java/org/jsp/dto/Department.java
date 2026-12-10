package org.jsp.dto;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;

@Entity
public class Department {
	@Id
	private int id;
	private String name;
	
	@OneToMany(cascade = CascadeType.ALL, mappedBy = "department")
	private List<Employee> employees;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public List<Employee> getEmployees() {
		return employees;
	}

	public void setEmployees(List<Employee> employees) {
		this.employees = employees;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("Department [id=" + id + ", name=" + name + "List<Employee>[");
		for(Employee emp: employees) {
			sb.append("\n\tEmployee[id=" + emp.getId()+ ", name="+emp.getName()+"]");
;		}
		sb.append("\n]");
		
		return sb.toString();
	}
	
	

}
