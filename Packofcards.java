import java.util.Scanner;
class Packofcards{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
            String[] types =  {"Spades","Hearts","Diamond","club"};
            String[] numofcards = {"Ace","2","3","4","5","6","7","8","9","10","Queen","King","Jack"};
            int n = types.length;
            int m = numofcards.length;
            String[][] totcards = new String[n][m];
            for(int i =0;i<n;i++){
                for(int j =0;j<m;j++){
                   totcards[i][j] = types[i]+" "+numofcards[j];
                }
            }
            System.out.print("Enter the number of persons:");
            int p = sc.nextInt();
            System.out.print("Enter the persons plaec:");
            int k = sc.nextInt();
            System.out.print("Enter the no.of Turns:");
            int t = sc.nextInt();
            int cardindex = 0;
            int typeindex = 0;
            int totalCount = 0; 
            for (int i = 0; i < t; i++) { 
                   for (int j = 0; j < p; j++) { 
        
                     cardindex = (totalCount / 13) % 4; 
                       typeindex = totalCount % 13;
                      String card = totcards[cardindex][typeindex];

        if (j + 1 == k && i + 1 == t) {
            System.out.println(card);
        }
        
        totalCount++; 
    }
}
}

        
    }
