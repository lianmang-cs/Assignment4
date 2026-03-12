import java.util.Stack;
public class BalancedSymbols {
    public String isBalanced(String s) {
        //Initialize a stack for the characters
        Stack<Character> charStack = new Stack<>();
        //Iterate through the string
        for(int i = 0; i < s.length(); i++) {
            //store each char value
            char c = s.charAt(i);
            //check if the char is an open symbol

            //check if the char is a closed symbol

            //check if the char are the same: open AND closed

            //returns YES if the string is balanced
            return "YES";
        }

        //returns NO if the string is not balanced
        return "NO";
    }
    //Test
    public static void main(String[] args) {
        BalancedSymbols b = new BalancedSymbols();
        String s1 = "{[()]}";
        String s2 = "{[(])}¿";
        String s3 = "{{[[(()<>)]]}}";

        //Should output YES
        b.isBalanced(s1);
        //Should output NO
        b.isBalanced(s2);
        //Should output YES
        b.isBalanced(s3);


    }
}
