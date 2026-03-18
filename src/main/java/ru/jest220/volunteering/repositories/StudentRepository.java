package ru.jest220.volunteering.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.jest220.volunteering.entities.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {

}
