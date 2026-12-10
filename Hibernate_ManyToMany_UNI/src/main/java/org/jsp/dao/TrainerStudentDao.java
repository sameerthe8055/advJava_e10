package org.jsp.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import org.jsp.dto.Student;
import org.jsp.dto.Trainer;
import org.jsp.exception.TrainerAlreadyExistsException;
import org.jsp.exception.TrainerDoesNotExistsException;

public class TrainerStudentDao {
	
	EntityManagerFactory entityManagerFactory = 
			Persistence.createEntityManagerFactory("ManyToMany_uni");
	EntityManager entityManager = entityManagerFactory.createEntityManager();
	EntityTransaction entityTransaction = entityManager.getTransaction();
	
	
	public void saveTrainer(Trainer trainer) {
		Trainer dbTrainer = entityManager.find(Trainer.class, trainer.getId());
		
		if(dbTrainer == null) {
			entityTransaction.begin();
			entityManager.persist(trainer);
			entityTransaction.commit();
		}else {
			throw new TrainerAlreadyExistsException("Trainer with Id="+ trainer.getId() +" Already exists:");
		}
		
	}
	
	public void addStudentToTrainer(Student student, int tId) {
		Student dbStudent = entityManager.find(Student.class, student.getId());
		if(dbStudent == null) {			
			System.out.println("Student doesnt exist\nCreating student...");
			entityTransaction.begin();
			entityManager.persist(student);
			entityTransaction.commit();
			
			dbStudent =  entityManager.find(Student.class, student.getId());
		}
		Trainer dbTrainer = entityManager.find(Trainer.class, tId );
		
		if(dbTrainer != null) {
			entityTransaction.begin();
			dbTrainer.getStudents().add(dbStudent);
			entityTransaction.commit();
		}else {
			throw new TrainerDoesNotExistsException();
		}
	}
	
	
}
