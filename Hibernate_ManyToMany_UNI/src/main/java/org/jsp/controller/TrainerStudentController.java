package org.jsp.controller;

import java.util.ArrayList;
import java.util.List;

import org.jsp.dao.TrainerStudentDao;
import org.jsp.dto.Student;
import org.jsp.dto.Trainer;

public class TrainerStudentController {
	public static void main(String[] args) {
		TrainerStudentDao dao = new TrainerStudentDao();
		
		Student s1 = new Student();
		s1.setId(3);
		s1.setName("RaDhika");
		
		dao.addStudentToTrainer(s1, 102);
		
//		Student s1 = new Student();
//		s1.setId(1);
//		s1.setName("Prem");
//		
//		Student s2 = new Student();
//		s2.setId(2);
//		s2.setName("ThuSheel");
//		
//		Student s3 = new Student();
//		s3.setId(3);
//		s3.setName("RaDhika");
//		
////		Trainer t1 = new Trainer();
////		t1.setId(101);
////		t1.setName("Ram");
////		t1.setSubject("JaVa");
////		
//		Trainer t2 = new Trainer();
//		t2.setId(102);
//		t2.setName("Hanuman");
//		t2.setSubject("Flutter");
//		
//		List<Student> students = new ArrayList<Student>();
////		students.add(s1);
////		students.add(s2);
////		students.add(s3);
//		
////		t2.setStudents(students);
////		dao.saveTrainer(t2);
//	
		
		
	}

}
