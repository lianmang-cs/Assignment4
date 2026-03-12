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
            //store current char value
            char curr = s.charAt(i);
            //if it's an opening symbol
            if(isOpenSymbol(curr)) {
                //push it into the stack
                charStack.push(curr);
            }
            //else if it's a closing symbol
            else if(isClosedSymbol(curr)) {
                if(charStack.isEmpty()) {
                    return "NO";
                }
                //pop the last open symbol from the stack
                char open = charStack.pop();
                //compare the opening symbol and curr (closing symbol)
                if(!isMatching(open, curr)) {
                    //return NO if they don't match
                    return "NO";
                }
            }
        }
        //check if the stack is empty (all opening char match a closing char)
        if(charStack.isEmpty()) {
            //string is balanced: return YES
            return "YES";
        }
        else {
            //string is not balanced: return NO
            return "NO";
        }
    }
    //Test
    public static void main(String[] args) {
        BalancedSymbols b = new BalancedSymbols();
        String s1 = "{[()]}";
        String s2 = "{[(])}¿";
        String s3 = "{{[[(()<>)]]}}";
        String s4 = "";
        String s5 = "<{[(";

        //Should output YES
        System.out.println(b.isBalanced(s1));
        //Should output NO
        System.out.println(b.isBalanced(s2));
        //Should output YES
        System.out.println(b.isBalanced(s3));
        //What about an empty string? Should output YES
        System.out.println(b.isBalanced(s4));
        //What about a string with only opening symbols? Should output NO
        System.out.println(b.isBalanced(s5));
    }
}
