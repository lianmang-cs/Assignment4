import java.util.Stack;
public class DecodeString {
    public String decodeString(String s) {
        String decoded = "";
        //Initialize a stack to store strings
        Stack<String> stringStack = new Stack<>();
        //repeat counter
        int k = 0;
        //iterate through the string
        for(int i = 0; i < s.length(); i++) {
            char curr = s.charAt(i);
            //check for the

        }
        return decoded;
    }
    //Test
    public static void main(String[] args) {
        DecodeString d = new DecodeString();
        String s1 = "3[a]2[bc]";
        String s2 = "3[a2[c]]";
        String s3 = "2[abc]3[cd]ef";

        d.decodeString(s1); //"aaabcbc"
        d.decodeString(s2); //"accaccacc"
        d.decodeString(s3); //"abcabccdcdcdef"
    }
}
