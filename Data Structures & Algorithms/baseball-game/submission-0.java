class Solution {
    public int calPoints(String[] operations) {
        Deque<Integer> stack =  new ArrayDeque<>();
        for(String item : operations){
            switch (item){
                case "+" -> {
                int top = stack.pop();
                int newScore = top + stack.peek();
                stack.push(top);
                stack.push(newScore); 
            }
            case "D" -> stack.push(stack.peek()* 2);
            case "C" -> stack.pop();
            default -> stack.push(Integer.parseInt(item));
            }
        }
        int result = 0;
        for(Integer score : stack){
            result += score;
        }    
        return result;
    }
    
    
}