package ma.enset1.jpa_ap.repository;

import ma.enset1.jpa_ap.entity.Patient;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Date;
import java.util.List;

public interface PatientRepository extends JpaRepository<Patient, Long> {
    List<Patient> findByMalade(boolean m);
    Page<Patient> findByMalade(boolean m, Pageable pageable);
    List<Patient> findByMaladeAndScoreLessThan(boolean m,int score);
    List<Patient> findByMaladeIsTrueAndScoreGreaterThan(int score);
    List<Patient> findByDateNaissanceBetweenAndMaladeIsTrueOrNomeLike(Date d1, Date d2, String mc);

    @Query("select p from Patient p where p.nome like:x  and p.score<:y")
    List<Patient> chercherPatient(@Param("x") String nome, @Param("y")int scoreMin);
}
