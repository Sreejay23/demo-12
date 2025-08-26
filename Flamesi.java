/*import java.util.Scanner;

public class Flamesi {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        //int n=sc.nextInt();
        //sc.nextLine();
        String s1 = sc.nextLine().toLowerCase().replaceAll("\\s+", "");
        String s2 = sc.nextLine().toLowerCase().replaceAll("\\s+", "");
    
        StringBuilder sb1=new StringBuilder(s1);
        StringBuilder sb2=new StringBuilder(s2);
        for(int i=0;i<sb1.length();i++){
            char ch=sb1.charAt(i);
            for(int j=0;j<sb2.length();j++){
                if(ch==sb2.charAt(j)){
                    sb1.deleteCharAt(i);
                    sb2.deleteCharAt(j);
                    i=-1;
                    break;
                    
                }
            }
        }
        int count=sb1.length()+sb2.length();

        String str="FLAMES";
        StringBuilder result=new StringBuilder(str);
        int index=0;
        while(result.length()>1){
            index=(index+count-1)%result.length();
            result.deleteCharAt(index);
        }

        char finalchar=result.charAt(0);
        String outcome="";

        switch(finalchar){
            case 'F':
            outcome="Friend";
            break;

            case 'L':
            outcome="Love";
            break;

            case 'A':
            outcome="Affection";
            break;

            case 'M':
            outcome="Marriage";
            break;

            case 'E':
            outcome="Enemy";
            break;

            case 'S':
            outcome="Sister";
            break;
        }
        System.out.println("Result: "+outcome);

    }
    
}*/

import java.util.Scanner;

public class Flamesi {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input and cleanup (convert to lowercase and remove spaces)
        String s1 = sc.nextLine().toLowerCase().replaceAll("\\s+", "");
        String s2 = sc.nextLine().toLowerCase().replaceAll("\\s+", "");

        StringBuilder sb1 = new StringBuilder(s1);
        StringBuilder sb2 = new StringBuilder(s2);

        // Loop over sb1 and find matching characters in sb2
        for (int i = 0; i < sb1.length(); i++) {
            char ch1 = sb1.charAt(i);
            for (int j = 0; j < sb2.length(); j++) {
                if (ch1 == sb2.charAt(j)) {
                    sb1.deleteCharAt(i);
                    sb2.deleteCharAt(j);
                    i = -1; // Restart i loop since sb1 changed
                    break;  // Only delete one matching character
                }
            }
        }

        // Remaining unmatched letters count
        int count = sb1.length() + sb2.length();

        // FLAMES logic
        String flames = "FLAMES";
        StringBuilder result = new StringBuilder(flames);
        int index = 0;
        while (result.length() > 1) {
            index = (index + count - 1) % result.length();
            result.deleteCharAt(index);
        }

        // Mapping final character to relationship result
        char finalChar = result.charAt(0);
        String outcome = switch (finalChar) {
            case 'F' -> "Friend";
            case 'L' -> "Love";
            case 'A' -> "Affection";
            case 'M' -> "Marriage";
            case 'E' -> "Enemy";
            case 'S' -> "Sister";
            default -> "Unknown";
        };

        System.out.println("Result: " + outcome);
    }
}
