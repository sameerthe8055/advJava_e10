package org.jsp.dao;



import java.security.InvalidParameterException;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import org.jsp.dto.Department;
import org.jsp.dto.Employee;
import org.jsp.exception.DepartmentAlreadyException;
import org.jsp.exception.DepartmentNotExistException;
import org.jsp.exception.DepartmentNotExists;
import org.jsp.exception.EmployeeAlreadyExistsException;
import org.jsp.exception.EmployeeNotExistsException;

public class EmpDeptDao {
	EntityManagerFactory entityManagerFactory = 
			Persistence.createEntityManagerFactory("ManyToOneWOExtraTable");
	EntityManager entityManager = entityManagerFactory.createEntityManager();
	EntityTransaction entityTransaction = entityManager.getTransaction();
	
	
	public void saveEmployee(Employee emp) {
		Employee dbEmp = entityManager.find(Employee.class, emp.getId());
		if(dbEmp == null){
			entityTransaction.begin();
			entityManager.persist(emp);
			entityTransaction.commit();
		}
		else 
			throw new EmployeeAlreadyExistsException();
	}
	
	
	public void saveDepartment(Department dept) {
		Department dbDepartment = entityManager.find(Department.class, dept.getId());
		if(dbDepartment == null) {
			entityTransaction.begin();
			entityManager.persist(dept);
			entityTransaction.commit();
			
		}else 
			throw new DepartmentAlreadyException();
	}
	
	public void addEmployee(Employee emp, int dId) {
		Employee dbEmp = entityManager.find(Employee.class, emp.getId());
		if(dbEmp == null) {
			Department mngdDept = entityManager.find(Department.class, dId);
			if(mngdDept != null) {
				mngdDept.getEmployees().add(emp);
				emp.setDepartment(mngdDept);
				entityTransaction.begin();
				entityManager.merge(emp);
				entityTransaction.commit();
			}else 
				throw new DepartmentNotExists();
		}else
			throw new EmployeeAlreadyExistsException();
	}
	
	public void removeEmployee(int empId) {
		Employee dbEmp =   entityManager.find(Employee.class,empId);
		if(dbEmp != null) {
			Department dbDept =  dbEmp.getDepartment();
			entityTransaction.begin();
			dbDept.getEmployees().remove(dbEmp);
			dbEmp.setDepartment(null);
			entityManager.remove(dbEmp);
			entityTransaction.commit();
		}else
			throw new EmployeeNotExistsException();
	}
	
	public Employee findEmployee(int eid) {
		return entityManager.find(Employee.class, eid);
		
	}
	public Department findDepartment(int did) {
		return entityManager.find(Department.class, did);
		
	}
	
	public void updateEmployee(int eid, String name) {
		if(name == null || name.isEmpty()) 
			throw new InvalidParameterException();
		
		Employee dbEmp = entityManager.find(Employee.class, eid);
		
		if(dbEmp == null) throw new EmployeeNotExistsException();
		entityTransaction.begin();
		dbEmp.setName(name);
		entityManager.merge(dbEmp);
		entityTransaction.commit();
		
	}
	
	public void updateDepartment(int did, String name) {
		if(name == null || name.isEmpty()) 
			throw new InvalidParameterException();
		Department dbDepartment = entityManager.find(Department.class, did);
		if(dbDepartment == null) 
			throw new DepartmentNotExistException();
		entityTransaction.begin();
		dbDepartment.setName(name);
		entityManager.merge(dbDepartment);
		entityTransaction.commit();
	}
	
//	public void 
}
