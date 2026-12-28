class Solution {
    public int calPoints(String[] operations) {
        int[] stack = new int[operations.length];
        int size = 0; // số phần tử hiện có, cũng là vị trí push tiếp theo
        int sum = 0;

        for (String op : operations) {
            switch (op.charAt(0)) {
                case '+' -> {
                    stack[size] = stack[size - 1] + stack[size - 2];
                    sum += stack[size++];
                }
                case 'D' -> {
                    stack[size] = stack[size - 1] * 2;
                    sum += stack[size++];
                }
                case 'C' -> sum -= stack[--size];
                default -> {
                    stack[size] = Integer.parseInt(op);
                    sum += stack[size++];
                }
            }
        }
        return sum;
    }
}