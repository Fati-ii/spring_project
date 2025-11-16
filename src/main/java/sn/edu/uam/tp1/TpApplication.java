package sn.edu.uam.tp1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.stereotype.Component;

@Component
public class TpApplication {

    @Autowired
    @Qualifier("etudiantA")
    private Etudiant etuA;

    @Autowired
    private Etudiant etuB; // récupère le @Primary

    @Autowired
    @Qualifier("etudiantSpecial")
    private Etudiant etuC;

    public static void main(String[] args) {
        // Créer le contexte Spring
        ApplicationContext context =
                new AnnotationConfigApplicationContext(config.class);

        // Récupérer le composant TpApplication injecté automatiquement
        TpApplication app = context.getBean(TpApplication.class);

        // Accès DIRECT aux champs injectés
        System.out.println("Etudiant A : " + app.etuA.getNom() + " | Age = " + app.etuA.getAge());
        System.out.println("Etudiant B (@Primary) : " + app.etuB.getNom() + " | Age = " + app.etuB.getAge());
        System.out.println("Etudiant C (Special) : " + app.etuC.getNom() + " | Age = " + app.etuC.getAge());
    }
}
