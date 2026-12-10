package org.jsp.dao;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import org.jsp.dto.Student;
import org.jsp.dto.Trainer;
import org.jsp.exception.StudentAlreadyExistException;
import org.jsp.exception.StudentAlreadyExistsException;
import org.jsp.exception.StudentDoesNotExistException;
import org.jsp.exception.TrainerAlreadyExistException;
import org.jsp.exception.TrainerDoesNotExistsException;

public class TrainerStudentDao {
	private EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("manytomany_bi");
	private EntityManager entityManager = entityManagerFactory.createEntityManager();
	private EntityTransaction entityTransaction = entityManager.getTransaction();
	
	public void saveTrainer(Trainer trainer) {
		Trainer dbTrainer = entityManager.find(Trainer.class, trainer.getId());
		if(dbTrainer == null) {
			entityTransaction.begin();
			entityManager.persist(trainer);
			entityTransaction.commit();
		}else {
			throw new TrainerAlreadyExistException();
		}
		
	}
	
	public void saveStudent(Student student) {
		Student dbStudent = entityManager.find(Student.class, student.getId());
		if(dbStudent == null) {
			entityTransaction.begin();
			entityManager.persist(student);
			entityTransaction.commit();
		}else {
			throw new StudentAlreadyExistsException();
		}
		
	}
	
	public void addStudentToTrainer(Student student, int trainerId) {
		Student dbStudent = entityManager.find(Student.class, student.getId());
		Trainer dbTrainer = entityManager.find(Trainer.class, trainerId);
		if(dbStudent == null) {
			if(dbTrainer != null) {
				
				entityTransaction.begin();
				if (student.getTrainers() == null) student.setTrainers(new ArrayList<Trainer>());
				student.getTrainers().add(dbTrainer);
				dbTrainer.getStudents().add(student);
				entityManager.merge(dbTrainer);
				entityTransaction.commit();			
				
			}else {
				throw new TrainerDoesNotExistsException();
			}
			
		}
		// else student is available in db
		else {
			dbStudent.getTrainers().add(dbTrainer);
			dbTrainer.getStudents().add(dbStudent);
			entityTransaction.begin();
			entityManager.merge(dbStudent);
			entityTransaction.commit();
		}
	}
	
	public void removeStudent(int studentId) {
		Student dbStudent = entityManager.find(Student.class, studentId);
		if(dbStudent != null) {
			List<Trainer> dbTrainers = dbStudent.getTrainers();	
			for(Trainer trainer: dbTrainers) {
				trainer.getStudents().remove(dbStudent);
			}
			dbStudent.setTrainers(null);
			entityTransaction.begin();
			entityManager.merge(dbTrainers.get(0));
			entityManager.remove(dbStudent);
			entityTransaction.commit();
		}
		else {
			throw new StudentDoesNotExistException();
		}
	}
}
