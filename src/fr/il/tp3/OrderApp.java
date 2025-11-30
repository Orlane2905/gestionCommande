package fr.il.tp3;
/**
 * une application pourle systeme de gestion de commandes
 * ce programme enregistre deux commandes et calcule le total ttc
 * pour chacune, affiche les détails, puis détermine le niveau de réduction 
 */
public class OrderApp {

    public static void main(String[] args) {
//definition des données de la première commande
        String firstCustomerName = "Alice";
        double firstUnitPrice = 10;
        int firstQuantity = 2;
//definition des données de la deuxièmecommande
        String secondCustomerName = "Bob";
        double secondUnitPrice = 15;
        int secondQuantity = 1;

     //appel de la methode calculeMontant pour obtenir le montant TTC   
        double firstTotalWithVat = calculerMontant(firstUnitPrice, firstQuantity);
        double secondTotalWithVat = calculerMontant(secondUnitPrice, secondQuantity);
     //affichage des details de chaque commande
        afficherClient(firstCustomerName, firstUnitPrice, firstQuantity, firstTotalWithVat);
        afficherClient(secondCustomerName, secondUnitPrice, secondQuantity, secondTotalWithVat);

        //variable explicite pour la somme total
        double totalOrders=firstTotalWithVat + secondTotalWithVat;
        
        if (totalOrders > 30) {
            System.out.println("Réduction !");
        } else if (totalOrders > 20) {
                System.out.println("Petite réduction !");
            } else {
                System.out.println("Pas de réduction.");
            }
        }

   
    public static double calculerMontant(double priceHt, int quantity) {
        return priceHt * quantity + priceHt * quantity * 0.2;  // TVA 20%
    }

    /**
     * Affiche les détails complets d'une commande client.
     *
     * @param nom Le nom du client.
     * @param priceHt Le prix unitaire hors taxes de l'article.
     * @param quantity La quantité commandée.
     * @param total Le montant total TTC de cette commande.
     */
    public static void afficherClient(String nom, double priceHt, int quantity, double total) {
        System.out.println("Client : " + nom);
        System.out.println("Prix HT : " + priceHt);
        System.out.println("Quantité : " + quantity);
        System.out.println("Total TTC : " + total);
        System.out.println("------------------------");
    }
}
