class Main {
    public static void main(String[] args) {
        int[][] maze = {
            {1, 0, 0, 0},
            {1, 1, 0, 1},
            {1, 1, 0, 0},
            {0, 1, 1, 1}
        };
        System.out.println(ratInaMaze(maze));
    }

    public static boolean ratInaMaze(int[][] maze) {
        return backTrack(maze, 0, 0);
    }

    public static boolean backTrack(int[][] maze, int i, int j) {
        if (maze == null || maze.length == 0 || maze[0].length == 0
                || i >= maze.length || j >= maze[0].length || maze[i][j] == 0) {
            return false;
        }

        if (i == maze.length - 1 && j == maze[0].length - 1) {
            return true;
        }

        return backTrack(maze, i + 1, j) || backTrack(maze, i, j + 1);
    }
}
