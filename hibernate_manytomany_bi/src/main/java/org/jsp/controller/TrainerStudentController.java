package org.jsp.controller;

import java.util.ArrayList;
import java.util.List;

import org.jsp.dao.TrainerStudentDao;
import org.jsp.dto.Student;
import org.jsp.dto.Trainer;

public class TrainerStudentController {
	public static void main(String[] args) {
		TrainerStudentDao dao = new TrainerStudentDao();
		
//		Student s2 = new Student();
//		s2.setId(11);
//		s2.setName("Saif");
//		dao.addStudentToTrainer(s2, 8);
		
		dao.removeStudent(11);
		
		
//		// Trainers
//		Trainer t1 = new Trainer();
//		t1.setId(7);
//		t1.setName("Satyam");
//		t1.setSubject("react");
//		
//		Trainer t2 = new Trainer();
//		t2.setId(8);
//		t2.setName("Sagar");
//		t2.setSubject("Python");
//		
//		// Students
//		Student s1 = new Student();
//		s1.setId(10);
//		s1.setName("Kaif");
//		
//		Student s2 = new Student();
//		s2.setId(11);
//		s2.setName("Saif");
//		
//		Student s3 = new Student();
//		s3.setId(12);
//		s3.setName("Shakeer");
		
		/*
		// Case 1: Trainers Have Students and Students have Trainer
		List<Student> students = new ArrayList<Student>();
		students.add(s1);
		students.add(s2);
		students.add(s3);
		
	
		List<Trainer> trainers = new ArrayList<Trainer>();
		trainers.add(t1);
		trainers.add(t2);
		
		t1.setStudents(students);
		t2.setStudents(students);
		
		s1.setTrainers(trainers);
		s2.setTrainers(trainers);
		s3.setTrainers(trainers);
		
		dao.saveTrainer(t1);
		*/
		
		/*
		// Case 2: Trainers Have Students but Students does not have Trainer
		List<Student> students = new ArrayList<Student>();
		students.add(s1);
		students.add(s2);
		students.add(s3);
		
		t1.setStudents(students);
		t2.setStudents(students);
		
		// *************************
		// Notes(c2): since students have no trainer, persist cannot reach/propogate to trainer2
		// After saving trainer1, Error arsises when we try to save trainer2 
		// we cannot directly save trainer2
		// because students already saved will also requested to save agian
		// *************************
		dao.saveTrainer(t1);
//		dao.saveTrainer(t2);  // error
		*/
		
		/*
		// Case 3: Students have Trainer And Trainers Have Students
		List<Trainer> trainers = new ArrayList<Trainer>();
		trainers.add(t1);
		trainers.add(t2);

		List<Student> students = new ArrayList<Student>();
		students.add(s1);
		students.add(s2);
		students.add(s3);
		
	
		s1.setTrainers(trainers);
		s2.setTrainers(trainers);
		s3.setTrainers(trainers);
		
		t1.setStudents(students);
		t2.setStudents(students);
		
		
		dao.saveStudent(s1);		
		*/
		
		/*
		// Case 4: Students have Trainer but Trainers does not Have Students
		List<Trainer> trainers = new ArrayList<Trainer>();
		trainers.add(t1);
		trainers.add(t2);
			
		s1.setTrainers(trainers);
		s2.setTrainers(trainers);
		s3.setTrainers(trainers);
		
				
		dao.saveStudent(s1);
//		dao.saveStudent(s2); // will coz error due to trainers associted already saved b
		*/
		
	}

}
