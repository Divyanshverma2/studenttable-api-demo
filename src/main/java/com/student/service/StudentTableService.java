package com.student.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.student.model.studentTable;
import com.student.repository.StudenTabletRepository;

@Service
public class StudentTableService {

	@Autowired
	public StudenTabletRepository studenTabletRepository;

	/**
	 * 
	 * @param id
	 * @return
	 */
	public studentTable saveData(studentTable st) {
		return studenTabletRepository.save(st);
	}

	/**
	 * 
	 * @param id
	 * @return
	 */
	public Optional<studentTable> getDataById(Long id) {
		return studenTabletRepository.findById(id);

	}

	public String deleteStudent(Long id) {
		int result = studenTabletRepository.deleteStudent(id);
		if (result > 0) {
			return "Student deleted successfully";
		} else {
			return "Student not found";
		}
	}

	public List<studentTable> getDataAll() {
		
		return null;
	}

	public  studentTable getstudentTableWithId(Long id) {
		return studenTabletRepository.getStudentExamById(id);
	}
}
