package ma.enset1.jpa_ap;

import ma.enset1.jpa_ap.entity.Patient;
import ma.enset1.jpa_ap.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

@SpringBootApplication
public class JpaApApplication implements CommandLineRunner {

    @Autowired
    private PatientRepository patientRepository;

	public static void main(String[] args) {
		SpringApplication.run(JpaApApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        //ajouter un patient
        for (int i=0; i<=100; i++){
            patientRepository.save(
                    new Patient(null, "Malick", new Date(),Math.random()>0.5?true:false, (int)(Math.random()*1000)));
        }

        Page<Patient> patients = patientRepository.findAll(PageRequest.of(1, 4));
        System.out.println("nombre total de page:"+""+patients.getTotalPages());
        System.out.println("nombre total d'element:"+""+patients.getTotalElements());
        System.out.println("numero de page:"+""+patients.getNumber());
        List<Patient> content = patients.getContent();

        Page<Patient> byMalade = patientRepository.findByMalade(true, PageRequest.of(0,4));

        List<Patient> patientList = patientRepository.chercherPatient("%h%",40);
        byMalade.forEach(p->{
            System.out.println("===========================================");
            System.out.println(p.getId());
            System.out.println(p.getNome());
            System.out.println(p.getDateNaissance());
            System.out.println(p.getMalade());
            System.out.println(p.getScore());
        });
        System.out.println("++++++++++++++++++++++++++++++++++++++++++++++++++");
//        chercher moi un patient s'il exsiste pas retourne null
        Patient patient=patientRepository.findById(1L).orElse(null);
        if(patient!=null){
            System.out.println(patient.getNome());
            System.out.println(patient.getMalade());
        }
        patient.setScore(347);
        patientRepository.save(patient);
        patientRepository.deleteById(1L);
    }
}
