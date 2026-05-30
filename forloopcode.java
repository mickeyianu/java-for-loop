public class Main {
    public static void main(String[] args) {
        int total = 0;
        for (int i = 1; i <= 10; i*= 3) {
            System.out.print(i);
            for(int repeat = i; repeat > 0; repeat--){
                System.out.print("a");
                total++;
            }
            System.out.print("\n");
    
        }
        System.out.print("There are " + total + " a's");
    }
}
