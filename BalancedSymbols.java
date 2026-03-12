import java.util.Stack;
public class BalancedSymbols {
    //method to check if the char is an open symbol
    public boolean isOpenSymbol(char c) {
        if(c == '(' || c == '{' || c == '[' || c == '¿' || c == '<') {
            return true;
        }
        //not open symbol
        return false;
    }
    //method to check if the char is a closed symbol
    public boolean isClosedSymbol(char c) {
        if(c == ')' || c == '}' || c == ']' || c == '?' || c == '>') {
            return true;
        }
        //not closed symbol
        return false;
    }
    //method to check if the symbols are a matching pair
    public boolean isMatching(char open, char close) {
        if(open == '(' && close == ')' ||
                open == '{' && close == '}' ||
                open == '[' && close == ']' ||
                open == '<' && close == '>' ||
                open == '¿' && close == '?') {
            return true;
        }
        //not matching pair
        return false;
    }
    //method for closed symbols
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
                    if(c == '(' && ')' c == '{' || c == '[' || c == '¿' || c == '<')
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
