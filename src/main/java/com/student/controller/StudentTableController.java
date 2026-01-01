package com.student.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.student.model.studentTable;
import com.student.service.StudentTableService;

@RestController
public class StudentTableController {

	@Autowired
	private StudentTableService studentTableService;

	/**
	 * 
	 * @param st
	 * @return
	 */
	@PostMapping("/student/table")
	public studentTable saveData(@RequestBody studentTable st) {
		return studentTableService.saveData(st);
	}

	@GetMapping("/student/getbyId")
	public studentTable getStudent(@RequestParam("id") Long id) {
		Optional<studentTable> result = studentTableService.getDataById(id);

		studentTable st = null;
		if (result.isPresent()) {
			st = result.get();
		}
		return st;
	}

	/**
	 * 
	 * @return
	 */

	@GetMapping("/student/all")
	public List<studentTable> getDataAll() {
		List<studentTable> result = studentTableService.getDataAll();
		return result;
	}

	/**
	 * 
	 * @param id
	 * @return
	 */
	@GetMapping("/student/{id}")
	public studentTable getDataAll(@PathVariable("id") Long id) {
		studentTable result = studentTableService.getstudentTableWithId(id);
		return result;
	}
//
//		/**
//		 * 
//		 * @param studentExam
//		 * @return
//		 */
//		@PutMapping("/update/tabel")
//		public String updateId(@RequestBody studentTable studentTable) {
//			String resutl = null;
//			Long id = studentTable.getId();
//			String name = studentTable.getName();
//
//			int result = StudentTableService.updateStudentId(id, name);
//			if (result > 0) {
//				resutl = "name updated successfully";
//			} else {
//				resutl = "name not updated successfully.";
//
//			}
//			return resutl;
//		}

//		/**
//		 * 
//		 * @param st
//		 * @return
//		 */
//		@PutMapping("/student/update")
//		public String updateDate(@RequestBody studentTable st) {
//			String result = null;
//			Long id = st.getId();
//			if (id != null) {
//				studentTableService.saveData(st);
//				result = "data updated successfully";
//			} else {
//				result = "data not updated successfully. Becuase id is missing ";
//			}
//			return result;
//		}

//		/**
//		 * 
//		 * @param id
//		 * @return
//		 */
//		@DeleteMapping("/student/delete")
//		public String deleteStudent(@RequestParam("id") Long id) {
//
//			return studentTableService.deleteDate(id);
//
//		}
//

}
