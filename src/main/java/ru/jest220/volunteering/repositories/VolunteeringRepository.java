package ru.jest220.volunteering.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.jest220.volunteering.entities.Volunteering;

@Repository
public interface VolunteeringRepository extends JpaRepository<Volunteering, Integer> {

}
