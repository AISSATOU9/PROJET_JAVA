package BASES.TAbleau;

import java.util.Scanner;

public class Etudiant {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String [] noms = new String[100];
        String [] prenoms = new String[100];
        int [] ages = new int[100];
        double [] notes = new double[100];
        int nb = 0;
        int N;
        int choix;
        int i;
        
        do {
            System.out.println("Saisir le nombre d'etudiant a enregistrer");
            N = sc.nextInt();
        } while (N <= 0 || N > 100);

        do {
            System.out.println("\n1-Enregistrer un etudiant");
            System.out.println("2-Lister les etudiants");
            System.out.println("3-Quitter");

            System.out.println("Saisir votre choix");
            choix = sc.nextInt();
            
            switch (choix) {
                case 1:
                    String nom;
                    String prenom;
                    int age;
                    double note;
                    
                  
                    for(i = 0; i < N; i++){
                        System.out.println("\n---  Etudiant N°" + (i + 1));
                        
                        sc.nextLine(); 
                        
                        do {
                            System.out.println("\n1-Saisir le nom de l'etudiant");
                            nom = sc.nextLine();
                        } while (nom.length() == 0);
                        
                        do {
                            System.out.println("\n1-Saisir le prenom de l'etudiant");
                            prenom = sc.nextLine();
                        } while (prenom.length() == 0);
                        
                        do {
                            System.out.println("\n1-Saisir l age de l'etudiant");
                            age = sc.nextInt();
                        } while (age < 0);
                        
                        do {
                            System.out.println("\n1-Saisir la note de l'etudiant");
                            note = sc.nextDouble();
                        } while (note < 0 || note > 20);
                        
                        noms[nb] = nom;
                        prenoms[nb] = prenom;
                        ages[nb] = age;
                        notes[nb] = note;
                        nb++;
                        System.out.println("etudiant enregistré avec succès !");
                    }
                    break;
                    
                case 2:
                   
                    for(i = 0; i < nb; i++){
                        System.out.println("\nnom : " + noms[i]);
                        System.out.println("prenom    : " + prenoms[i]);
                        System.out.println("age    : " + ages[i]);
                        System.out.println("notes    : " + notes[i]);
                    }
                    break;
                
                default:
                    break;
            }

        } while (choix != 3);

        sc.close();  
    }
}