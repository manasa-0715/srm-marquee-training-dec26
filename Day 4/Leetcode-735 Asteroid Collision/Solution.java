import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Deque<Integer> stack = new ArrayDeque<>();

        for (int current : asteroids) {
            boolean alive = true;
            while (alive && current < 0 && !stack.isEmpty() && stack.peek() > 0) {
                int previous = stack.peek();
                if (previous == -current) {
                    stack.pop();
                    alive = false;
                } else if (previous > -current) {
                    alive = false;
                } else {
                    stack.pop();
                }
            }

            if (alive) {
                stack.push(current);
            }
        }

        int[] result = new int[stack.size()];
        for (int i = result.length - 1; i >= 0; i--) {
            result[i] = stack.pop();
        }
        return result;
    }
}
