public class Q3 {
    public static void main(String[] args){
        int n = 5;
        int row = 1;
        while(row<=n){
            int star = 5;
            int i = 1;
            while(i<=star){
                System.out.print("*");
                i++;
            }
            System.out.println();
            star  -= 1;
            row++;
        }
        
    }
}
