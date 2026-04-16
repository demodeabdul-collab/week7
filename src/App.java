;
public class App {
    public static void main (String [] args){
        //Converting from numbers to String
        int [] num = {23,24,28,29};
        String a = "" +num[0]; // using an empty String
        String b = Integer.toString(num[3]); // using the toString method
        
         System.out.format("converted %s and %s to Strings succesfully",a,b);

        //Converting from String to numbers 
        int c = Integer.parseInt(a); //using the parseInt method
        int d = Integer.valueOf(b); // using the valueOfmethod
        
         System.out.format("%nconverted %d and %d to Integers Succesfully Succesfully",c,d);
        
         // Reversing Strings using the String Builder Class
        StringBuilder result = new StringBuilder("My name is Niggasaki");
        result.reverse();
         System.out.format(" %nSuccesfully Reversed \"%s\" ",result);
        
         //Reversing the String Normally
         String palindrome = "I Was Here";
         int len = palindrome.length();
         char[] tempCharArray = new char[len];
         char [] charArray =new char[len];

          //using  a loop to fill upthe tempCharArray with characters of palindrome 
           for(int i = 0; i<len; ++i){
            tempCharArray[i] = palindrome.charAt(i);
           }

           // using a loop to revrse the elemts of tempCharArray and fill up CharArray
           for(int j =0; j<len; j++){
            charArray[j] = tempCharArray[len -1 -j];
           }
      
           //converting charArray to a string using a Stringobject
           String reversedPalindrome =new String(charArray);
           System.out.printf("%n");
           System.out.printf("\"%s\"",reversedPalindrome);
    }
}
