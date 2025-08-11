import java.util.Stack;
import java.util.Stack;
public class EvaluateRPN{
    
    public static int evalRPN(String[] tokens) {
        Stack<Integer> stack = new Stack<>();
        
        for (String token : tokens) {
            switch (token) {
                case "+":
                    stack.push(stack.pop() + stack.pop());
                    break;
                case "-":
                    int b = stack.pop();
                    int a = stack.pop();
                    stack.push(a - b);
                    break;
                case "*":
                    stack.push(stack.pop() * stack.pop());
                    break;
                case "/":
                    int divisor = stack.pop();
                    int dividend = stack.pop();
                    stack.push(dividend / divisor);
                    break;
                default:
                    stack.push(Integer.parseInt(token));
                    break;
            }
        }
        
        return stack.pop();
    }

    public static void main(String[] args) {
        String[][] testCases = {
            {"2", "10", "+", "3", "*"},
            {"4", "13", "5", "/", "+"},
            {"6","5","*","31","-","21","40","+","50"}
            
        };
        
        for (String[] testCase : testCases) {
            System.out.println(evalRPN(testCase));
        }
    }
}
    

