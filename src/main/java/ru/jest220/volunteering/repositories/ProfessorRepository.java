package ru.jest220.volunteering.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.jest220.volunteering.entities.Professor;

@Repository
public interface ProfessorRepository extends JpaRepository<Professor, Integer> {

}
