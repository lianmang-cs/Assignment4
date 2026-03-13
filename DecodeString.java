import java.util.Stack;
public class DecodeString {
    public String decodeString(String s) {
        //Initialize a stringbuilder to store decoded string
        StringBuilder decoded = new StringBuilder();
        //Initialize a stack to store repeat counts
        Stack<Integer> countStack = new Stack<>();
        //Initialize a stack to store strings
        Stack<String> stringStack = new Stack<>();
        //repeat counter
        int k = 0;
        //iterate through the string
        for(int i = 0; i < s.length(); i++) {
            //keep track of the current char
            char curr = s.charAt(i);
            //if the char is a digit
            if(Character.isDigit(curr)) {

            }
            //if current char is '['
            else if(curr == '[') {
                //build a new string after '[' until the curr == ']'
            }
            //if current char is ']'
            else if(curr == ']') {
                //take all char that came before ']' and repeat it k times?
            }

        }
        return decoded.toString();
    }
    //Test
    public static void main(String[] args) {
        DecodeString d = new DecodeString();
        String s1 = "3[a]2[bc]";
        String s2 = "3[a2[c]]";
        String s3 = "2[abc]3[cd]ef";

        System.out.println(d.decodeString(s1)); //"aaabcbc"
        System.out.println(d.decodeString(s2)); //"accaccacc"
        System.out.println(d.decodeString(s3)); //"abcabccdcdcdef"
    }
}
