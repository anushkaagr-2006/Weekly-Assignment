import java.util.Arrays;

public class P2 {

    // Client model representing risk profiles
    static class Client {
        String name;
        int riskScore;
        double accountBalance;

        public Client(String name, int riskScore, double accountBalance) {
            this.name = name;
            this.riskScore = riskScore;
            this.accountBalance = accountBalance;
        }

        @Override
        public String toString() {
            return name + ":" + riskScore;
        }
    }

    /**
     * BUBBLE SORT (Ascending)
     */
    public static void bubbleSortAsc(Client[] clients) {
        int n = clients.length;
        int swaps = 0;

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (clients[j].riskScore > clients[j + 1].riskScore) {
                    System.out.println("  Swap: " + clients[j] + " <-> " + clients[j + 1]);
                    Client temp = clients[j];
                    clients[j] = clients[j + 1];
                    clients[j + 1] = temp;
                    swaps++;
                }
            }
        }
        System.out.println("Bubble (asc): " + Arrays.toString(clients) + " // Swaps: " + swaps);
    }

    /**
     * INSERTION SORT (Descending)
     */
    public static void insertionSortDesc(Client[] clients) {
        int n = clients.length;
        for (int i = 1; i < n; i++) {
            Client key = clients[i];
            int j = i - 1;

            while (j >= 0 && compareForInsertion(clients[j], key) < 0) {
                clients[j + 1] = clients[j];
                j = j - 1;
            }
            clients[j + 1] = key;
        }
        System.out.println("Insertion (desc): " + Arrays.toString(clients));
    }

    private static int compareForInsertion(Client a, Client b) {
        if (a.riskScore != b.riskScore) {
            return Integer.compare(a.riskScore, b.riskScore);
        }
        return Double.compare(a.accountBalance, b.accountBalance);
    }

    public static void main(String[] args) {
        // Sample Input
        Client[] clients = {
                new Client("clientC", 80, 15000.0),
                new Client("clientA", 20, 5000.0),
                new Client("clientB", 50, 12000.0)
        };

        System.out.println("--- Starting Risk Review ---");

        // 1. Bubble Sort Logic
        bubbleSortAsc(clients.clone());

        // 2. Insertion Sort Logic
        insertionSortDesc(clients);

        // 3. Identify Top Risks
        int topN = 3;
        System.out.print("Top " + topN + " risks: ");
        for (int i = 0; i < Math.min(topN, clients.length); i++) {
            System.out.print(clients[i].name + "(" + clients[i].riskScore + ")");
            if (i < topN - 1) System.out.print(", ");
        }
        System.out.println();
    }
}