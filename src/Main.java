import java.util.*;

public class Main {
    public static void main(String[] args) {

        SocieteArrayList societe = new SocieteArrayList();


        Employe e1 = new Employe(3, "Ali", "Ahmed", "IT", 2);
        Employe e2 = new Employe(1, "Sana", "Ben", "RH", 1);
        Employe e3 = new Employe(2, "Karim", "Youssef", "IT", 3);

        societe.ajouterEmploye(e1);
        societe.ajouterEmploye(e2);
        societe.ajouterEmploye(e3);

        System.out.println("=== Liste initiale ===");
        societe.displayEmploye();


        societe.trierEmployeParId();
        System.out.println("\n=== Tri par ID ===");
        societe.displayEmploye();


        societe.trierEmployeParNomDépartementEtGrade();
        System.out.println("\n=== Tri par département + grade + nom ===");
        societe.displayEmploye();


        System.out.println("\nRecherche de 'Sana' : " + societe.rechercherEmploye("Sana"));


        System.out.println("\nEmployés du département IT :");
        List<Employe> itList = societe.rechercherParDepartement("IT");
        for (Employe e : itList) {
            System.out.println(e);
        }
    }
}
