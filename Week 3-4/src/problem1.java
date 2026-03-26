class Transaction {
    String id;
    double fee;

    Transaction(String id, double fee) {
        this.id = id;
        this.fee = fee;
    }
}

public class Problem1 {

    static void bubbleSort(Transaction arr[], int n) {
        for(int i = 0; i < n - 1; i++) {
            for(int j = 0; j < n - i - 1; j++) {
                if(arr[j].fee > arr[j + 1].fee) {
                    Transaction temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    static void insertionSort(Transaction arr[], int n) {
        for(int i = 1; i < n; i++) {
            Transaction key = arr[i];
            int j = i - 1;

            while(j >= 0 && arr[j].fee > key.fee) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    static void print(Transaction arr[], int n) {
        for(int i = 0; i < n; i++) {
            System.out.println(arr[i].id + " (" + arr[i].fee + ")");
        }
    }

    public static void main(String[] args) {

        Transaction arr[] = {
                new Transaction("id1", 10.5),
                new Transaction("id2", 25.0),
                new Transaction("id3", 5.0)
        };

        int n = arr.length;

        System.out.println("Bubble Sort:");
        bubbleSort(arr, n);
        print(arr, n);

        Transaction arr2[] = {
                new Transaction("id1", 10.5),
                new Transaction("id2", 25.0),
                new Transaction("id3", 5.0)
        };

        System.out.println("\nInsertion Sort:");
        insertionSort(arr2, n);
        print(arr2, n);

        System.out.println("\nHigh-fee Transactions (>20):");
        for(int i = 0; i < n; i++) {
            if(arr2[i].fee > 20) {
                System.out.println(arr2[i].id + " (" + arr2[i].fee + ")");
            }
        }
    }
}