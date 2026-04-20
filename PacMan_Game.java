import java.util.Scanner;

class Board {
    public char[][] grid;
    public Board(char[][] initialGrid) {
        this.grid = initialGrid;
    }
    public void display() {
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                System.out.print(grid[i][j] + " ");
            }
            System.out.println();
        }
    }
    public boolean isWall(int r, int c) {
        return grid[r][c] == '#';
    }
}

class Pacman {
    public int row, col;
    public Pacman(int startR, int startC) {
        this.row = startR;
        this.col = startC;
    }
    public void move(char input) {
        if (input == 'w') row--;
        else if (input == 's') row++;
        else if (input == 'a') col--;
        else if (input == 'd') col++;
    }
}

class Ghost {
    public int row, col;
    public char memory = ' ';
    public Ghost(int startR, int startC) {
        this.row = startR;
        this.col = startC;
    }
    public void hunt(int pRow, int pCol, Board board) {
        char[][] grid = board.grid;
        int goRow = row;
        if (pRow > row) goRow = row + 1;
        else if (pRow < row) goRow = row - 1;
        int goCol = col;
        if (pCol > col) goCol = col + 1;
        else if (pCol < col) goCol = col - 1;
        int nextGR = row;
        int nextGC = col;
        if (grid[goRow][goCol] != '#') {
            nextGR = goRow;
            nextGC = goCol;
        } else {
            if (grid[goRow][col] != '#') {
                nextGR = goRow;
            } else if (grid[row][goCol] != '#') {
                nextGC = goCol;
            }
        }
        this.row = nextGR;
        this.col = nextGC;
    }
}

public class PacMan_Game {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char[][] mapData = {
                {'#','#','#','#','#','#','#','#','#','#','#','#','#','#','#'},
                {'#','P',' ',' ','#','.',' ',' ',' ','.','.','.','.','.','#'},
                {'#','.','#',' ','#','.','#','#','#',' ',' ',' ',' ',' ','#'},
                {'#','.','#',' ',' ','.',' ',' ',' ',' ',' ',' ',' ',' ','#'},
                {'#','.','#','#','#',' ',' ',' ','#','.','.','.','G',' ','#'},
                {'#',' ',' ','.','.','.','.',' ','#',' ','.','.',' ',' ','#'},
                {'#',' ',' ',' ',' ',' ','.',' ','#',' ','#','#','#',' ','#'},
                {'#','#','#',' ',' ','.',' ',' ',' ',' ',' ',' ',' ',' ','#'},
                {'#',' ',' ',' ',' ',' ','#','#','#',' ','.','.','.','.','#'},
                {'#',' ',' ',' ','.',' ','#',' ',' ',' ',' ','#','#','#','#'},
                {'#','.','.',' ','.',' ','#',' ',' ',' ',' ',' ',' ',' ','#'},
                {'#','#','#','#','#','#','#','#','#','#','#','#','#','#','#'}
        };

        Board gameBoard = new Board(mapData);
        Pacman player = new Pacman(1, 1);
        Ghost blinky = new Ghost(4, 12);
        boolean moving = true;
        System.out.println("                                                            ------------------");
        System.out.println("                                                            |  PAC-MAN GAME  |");
        System.out.println("                                                            |      START     |");
        System.out.println("                                                            ------------------");
        System.out.println("                                                           You can move by 'WASD'");
        System.out.println("                                                             You can quit by 'q'");
        System.out.println("                                                      The Ghost will try to catch you");
        System.out.println("                                                 Remember! The Ghost can also move diagonally");
        System.out.println("                                                                 GOOD LUCK!");
        while (moving) {
            gameBoard.display();
            System.out.print("Move (WASD): ");
            char input = sc.next().toLowerCase().charAt(0);
            if (input == 'q') {
                moving = false;
                break;
            }
            int oldPR = player.row;
            int oldPC = player.col;
            player.move(input);
            if (gameBoard.isWall(player.row, player.col)) {
                System.out.println("Ouch! Wall!");
                player.row = oldPR;
                player.col = oldPC;
            } else {
                gameBoard.grid[oldPR][oldPC] = ' ';
                if (player.row == blinky.row && player.col == blinky.col) {
                    System.out.println("GAME OVER! Ran into ghost!");
                    moving = false;
                }
                gameBoard.grid[player.row][player.col] = 'P';
            }
            if (moving) {
                gameBoard.grid[blinky.row][blinky.col] = blinky.memory;
                blinky.hunt(player.row, player.col, gameBoard);
                blinky.memory = gameBoard.grid[blinky.row][blinky.col];
                if (blinky.row == player.row && blinky.col == player.col) {
                    System.out.println("GAME OVER! Ghost caught you!");
                    moving = false;
                }
                gameBoard.grid[blinky.row][blinky.col] = 'G';
            }
        }
        System.out.println("Game Over!");
    }
}