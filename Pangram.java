import java.util.Scanner;

class Pangram {
    public boolean checkIfPangram(String sentence) {
        sentence = sentence.toLowerCase();

        if (sentence.length() < 26) {
            return false;
        }

        for (char ch = 'a'; ch <= 'z'; ch++) {
            if (!sentence.contains(String.valueOf(ch))) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String sentence = sc.nextLine();//thequickbrownfoxjumpsoverthelazydog

        Pangram p = new Pangram();
        System.out.println(p.checkIfPangram(sentence));
    }
}
