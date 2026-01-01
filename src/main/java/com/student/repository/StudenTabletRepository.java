package com.student.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import com.student.model.studentTable;

public interface StudenTabletRepository extends JpaRepository<studentTable, Long> {

	/**
	 * 
	 * @param id
	 * @return
	 */
	@Query(value = "select * from Studenttable where id=?1", nativeQuery = true)
	public studentTable getStudentExamById(Long id);

	/**
	 * 
	 * @param id
	 * @param name
	 * @return
	 */
	@Query(value = "select * from Studenttable where id=?1 and name=?2", nativeQuery = true)
	public studentTable getStudentExamByIdAndName(Long id, String name);

	/**
	 * 
	 * @param id
	 * @param name
	 * @return
	 */
	@Modifying
	@Transactional
	@Query(value = "UPDATE Studenttable SET name = ?2 WHERE id = ?1", nativeQuery = true)
	public int updateStudentExamName(Long id, String name);

	/**
	 * 
	 * @param id
	 * @return
	 */
	@Query(value = "delete from Studenttable where id=?1", nativeQuery = true)
	public int deleteStudent(Long id);

}
