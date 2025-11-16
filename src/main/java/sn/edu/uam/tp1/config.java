package sn.edu.uam.tp1;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
@ComponentScan("sn.edu.uam.tp1")
public class config {
    @Bean
    public Etudiant etudiantA() {
        Etudiant e = new Etudiant();
        e.setNom("Alice");
        e.setAge(20);
        return e;
    }

    @Primary
    @Bean
    public Etudiant etudiantB() {
        Etudiant e = new Etudiant();
        e.setNom("Bob");
        e.setAge(22);
        return e;
    }

    @Bean(name = "etudiantSpecial")
    public Etudiant etudiantC() {
        Etudiant e = new Etudiant();
        e.setNom("Charlie");
        e.setAge(23);
        return e;
    }
}


