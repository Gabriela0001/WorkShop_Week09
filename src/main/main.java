package Main;

import Quests.Binary;
import Quests.Sequential;

public class main {
    public static void main(String[] args) {

        int search = 40;

        int[] datos = dataset.Dataset.getNumbers();

        System.out.println("=== SEQUENTIAL SEARCH ===");
        Sequential.buscar(datos, search);

        System.out.println("\n=== BINARY SEARCH ===");
        Binary.buscar(datos, search);
    }
}
