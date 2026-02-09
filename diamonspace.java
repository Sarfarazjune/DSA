public class diamonspace {
    public static void main(String[] args) {
        int n = 5;
        int i = 1;
        
       
        while (i <= n) {
            int space = 1;
            
            while (space <= n - i) {
                System.out.print("!");
                space++;
            }
            
            int s = 2 * i - 1;  
            int j = 1;
           
            while (j <= s) {
                if (j % 2 == 1) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
                j++;
            }
            System.out.println();
            i++;
        }
    }
}

