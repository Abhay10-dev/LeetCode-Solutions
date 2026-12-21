class Solution {
    private static final Set<String> set = Set.of("+", "-", "*", "/"); 

    public int evalRPN(String[] tokens) {  

        Stack<Integer> stack = new Stack<>();

        int ans = 0;

        for(String token : tokens){
            
            if(!stack.isEmpty() && set.contains(token)){
                String op = token;
                int right = stack.pop();
                int left = stack.pop();
                
                ans = evl(left, right, op);

                stack.push(ans);

            } else {
                stack.push(Integer.parseInt(token));
            }
        }

        return stack.pop();
    }

    private int evl(int n1, int n2, String op){
        switch(op){
            case "+":
                return n1 + n2; 
            case "-":
                return n1 - n2; 
            case "*":
                return n1 * n2; 
            case "/":
                return n1 / n2; 
        }

        return -1;
    }
}