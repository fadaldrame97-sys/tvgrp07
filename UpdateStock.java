public class UpdateStock {

    // Fonction pour mettre à jour le stock
    public static int updateStock(int currentStock, int quantitySoled) {
        return currentStock - quantitySoled;
    }

    public static void main(String[] args) {
        int stockInitial = 50;
        int ajout = 20;

        int stockFinal = updateStock(stockInitial, ajout);

        System.out.println("Stock mis à jour : " + stockFinal);
    }
}
