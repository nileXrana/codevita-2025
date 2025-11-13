import java.io.*;
import java.util.*;

public class Main {

    static int N;
    static int K;
    static char[][][] initialFaces; 
    static String[] instructions;
    static Set<Character> colors = new HashSet<>();

    static class Cube {
        char[][][] faces; 

        public Cube(char[][][] initialFaces) {
            this.faces = new char[6][N][N];
            for (int f = 0; f < 6; f++) {
                for (int r = 0; r < N; r++) {
                    this.faces[f][r] = Arrays.copyOf(initialFaces[f][r], N);
                }
            }
        }

        private char[][] rotateCW(char[][] face) {
            char[][] newFace = new char[N][N];
            for (int r = 0; r < N; r++) {
                for (int c = 0; c < N; c++) {
                    newFace[c][N - 1 - r] = face[r][c];
                }
            }
            return newFace;
        }

        private char[][] rotateCCW(char[][] face) {
            char[][] newFace = new char[N][N];
            for (int r = 0; r < N; r++) {
                for (int c = 0; c < N; c++) {
                    newFace[N - 1 - c][r] = face[r][c];
                }
            }
            return newFace;
        }

        public void turnLeft() {
            char[][] temp = faces[3]; 
            faces[3] = faces[4]; 
            faces[4] = faces[1]; 
            faces[1] = faces[5]; 
            faces[5] = temp;     
            faces[2] = rotateCW(faces[2]); 
            faces[0] = rotateCCW(faces[0]); 
        }

        public void turnRight() {
            char[][] temp = faces[3]; 
            faces[3] = faces[5]; 
            faces[5] = faces[1]; 
            faces[1] = faces[4]; 
            faces[4] = temp;     
            faces[2] = rotateCCW(faces[2]); 
            faces[0] = rotateCW(faces[0]); 
        }

        public void rotateFront() {
            char[][] temp = faces[3]; 
            faces[3] = faces[0]; 
            faces[0] = faces[1]; 
            faces[1] = faces[2]; 
            faces[2] = temp;     
            
            faces[1] = rotateCW(rotateCW(faces[1])); 
            faces[2] = rotateCW(rotateCW(faces[2])); 
            
            faces[4] = rotateCW(faces[4]); 
            faces[5] = rotateCCW(faces[5]); 
        }
        
        public void rotateBack() {
            char[][] temp = faces[3]; 
            faces[3] = faces[2]; 
            faces[2] = faces[1]; 
            faces[1] = faces[0]; 
            faces[0] = temp;     
            
            faces[1] = rotateCW(rotateCW(faces[1])); 
            faces[0] = rotateCW(rotateCW(faces[0])); 
            
            faces[4] = rotateCCW(faces[4]); 
            faces[5] = rotateCW(faces[5]); 
        }
        
        public void rotateLeft() {
            char[][] temp = faces[2]; 
            faces[2] = faces[4]; 
            faces[4] = faces[0]; 
            faces[0] = faces[5]; 
            faces[5] = temp;     
            
            faces[3] = rotateCCW(faces[3]); 
            faces[1] = rotateCW(faces[1]); 
        }
        
        public void rotateRight() {
            char[][] temp = faces[2]; 
            faces[2] = faces[5]; 
            faces[5] = faces[0]; 
            faces[0] = faces[4]; 
            faces[4] = temp;     
            
            faces[3] = rotateCW(faces[3]); 
            faces[1] = rotateCCW(faces[1]); 
        }

        private void moveRowFront(int r, int dir) {
            char[] temp = new char[N];
            for (int i = 0; i < N; i++) temp[i] = faces[3][r][i];
            
            if (dir == 1) { 
                for (int i = 0; i < N; i++) faces[3][r][i] = faces[4][r][i];
                for (int i = 0; i < N; i++) faces[4][r][i] = faces[1][r][i];
                for (int i = 0; i < N; i++) faces[1][r][i] = faces[5][r][i];
                for (int i = 0; i < N; i++) faces[5][r][i] = temp[i];
                if (r == 0) faces[2] = rotateCW(faces[2]);
                if (r == N - 1) faces[0] = rotateCCW(faces[0]);
            } else { 
                for (int i = 0; i < N; i++) faces[3][r][i] = faces[5][r][i];
                for (int i = 0; i < N; i++) faces[5][r][i] = faces[1][r][i];
                for (int i = 0; i < N; i++) faces[1][r][i] = faces[4][r][i];
                for (int i = 0; i < N; i++) faces[4][r][i] = temp[i];
                if (r == 0) faces[2] = rotateCCW(faces[2]);
                if (r == N - 1) faces[0] = rotateCW(faces[0]);
            }
        }
        
        private void moveColFront(int c, int dir) {
            char[] temp = new char[N];
            for (int i = 0; i < N; i++) temp[i] = faces[3][i][c];
            
            if (dir == 1) { 
                for (int i = 0; i < N; i++) faces[3][i][c] = faces[2][i][c];
                for (int i = 0; i < N; i++) faces[2][i][c] = faces[1][N - 1 - i][N - 1 - c];
                for (int i = 0; i < N; i++) faces[1][i][N - 1 - c] = faces[0][N - 1 - i][c];
                for (int i = 0; i < N; i++) faces[0][i][c] = temp[i];
                if (c == 0) faces[4] = rotateCCW(faces[4]);
                if (c == N - 1) faces[5] = rotateCW(faces[5]);
            } else { 
                for (int i = 0; i < N; i++) faces[3][i][c] = faces[0][i][c];
                for (int i = 0; i < N; i++) faces[0][i][c] = faces[1][N - 1 - i][N - 1 - c];
                for (int i = 0; i < N; i++) faces[1][i][N - 1 - c] = faces[2][N - 1 - i][c];
                for (int i = 0; i < N; i++) faces[2][i][c] = temp[i];
                if (c == 0) faces[4] = rotateCW(faces[4]);
                if (c == N - 1) faces[5] = rotateCCW(faces[5]);
            }
        }
        
        private void moveRowTop(int r, int dir) { moveRowFront(r, dir); }
        
        private void moveColTop(int c, int dir) {
            char[] temp = new char[N];
            for (int i = 0; i < N; i++) temp[i] = faces[2][i][c];
            if (dir == 1) { 
                for (int i = 0; i < N; i++) faces[2][i][c] = faces[1][i][c];
                for (int i = 0; i < N; i++) faces[1][i][c] = faces[0][i][c];
                for (int i = 0; i < N; i++) faces[0][i][c] = faces[3][i][c];
                for (int i = 0; i < N; i++) faces[3][i][c] = temp[i];
                if (c == 0) faces[4] = rotateCCW(faces[4]);
                if (c == N - 1) faces[5] = rotateCW(faces[5]);
            } else { 
                for (int i = 0; i < N; i++) faces[2][i][c] = faces[3][i][c];
                for (int i = 0; i < N; i++) faces[3][i][c] = faces[0][i][c];
                for (int i = 0; i < N; i++) faces[0][i][c] = faces[1][i][c];
                for (int i = 0; i < N; i++) faces[1][i][c] = temp[i];
                if (c == 0) faces[4] = rotateCW(faces[4]);
                if (c == N - 1) faces[5] = rotateCCW(faces[5]);
            }
        }
        
        private void moveRowBase(int r, int dir) { moveRowFront(r, dir == 1 ? -1 : 1); }
        private void moveColBase(int c, int dir) { moveColTop(c, dir == 1 ? -1 : 1); }
        private void moveRowBack(int r, int dir) { moveRowFront(r, dir == 1 ? -1 : 1); }
        private void moveColBack(int c, int dir) { moveColFront(c, dir == 1 ? -1 : 1); }
        
        private void moveRowLeft(int r, int dir) { 
            char[] temp = new char[N];
            for (int i = 0; i < N; i++) temp[i] = faces[4][r][i];
            if (dir == 1) { 
                for (int i = 0; i < N; i++) faces[4][r][i] = faces[3][r][i];
                for (int i = 0; i < N; i++) faces[3][r][i] = faces[5][r][i];
                for (int i = 0; i < N; i++) faces[5][r][i] = faces[1][r][i];
                for (int i = 0; i < N; i++) faces[1][r][i] = temp[i];

                faces[5] = rotateCCW(rotateCCW(faces[5]));
                faces[1] = rotateCCW(rotateCCW(faces[1]));

                if (r == 0) faces[2] = rotateCCW(faces[2]);
                if (r == N-1) faces[0] = rotateCW(faces[0]);
            } else { 
                for (int i = 0; i < N; i++) faces[4][r][i] = faces[1][r][i];
                for (int i = 0; i < N; i++) faces[1][r][i] = faces[5][r][i];
                for (int i = 0; i < N; i++) faces[5][r][i] = faces[3][r][i];
                for (int i = 0; i < N; i++) faces[3][r][i] = temp[i];

                faces[1] = rotateCCW(rotateCCW(faces[1]));
                faces[5] = rotateCCW(rotateCCW(faces[5]));

                if (r == 0) faces[2] = rotateCW(faces[2]);
                if (r == N-1) faces[0] = rotateCCW(faces[0]);
            }
        }
        private void moveColLeft(int c, int dir) {
            char[] temp = new char[N];
            for (int i = 0; i < N; i++) temp[i] = faces[4][i][c];
            if (dir == 1) { 
                for (int i = 0; i < N; i++) faces[4][i][c] = faces[2][i][c];
                for (int i = 0; i < N; i++) faces[2][i][c] = faces[5][i][N-1-c];
                for (int i = 0; i < N; i++) faces[5][i][N-1-c] = faces[0][i][c];
                for (int i = 0; i < N; i++) faces[0][i][c] = temp[i];

                faces[2] = rotateCCW(rotateCCW(faces[2]));
                faces[5] = rotateCCW(rotateCCW(faces[5]));
                
                if (c == 0) faces[3] = rotateCCW(faces[3]);
                if (c == N - 1) faces[1] = rotateCW(faces[1]);
            } else { 
                for (int i = 0; i < N; i++) faces[4][i][c] = faces[0][i][c];
                for (int i = 0; i < N; i++) faces[0][i][c] = faces[5][i][N-1-c];
                for (int i = 0; i < N; i++) faces[5][i][N-1-c] = faces[2][i][c];
                for (int i = 0; i < N; i++) faces[2][i][c] = temp[i];

                faces[0] = rotateCCW(rotateCCW(faces[0]));
                faces[5] = rotateCCW(rotateCCW(faces[5]));

                if (c == 0) faces[3] = rotateCW(faces[3]);
                if (c == N - 1) faces[1] = rotateCCW(faces[1]);
            }
        }
        private void moveRowRight(int r, int dir) { moveRowLeft(r, dir == 1 ? -1 : 1); }
        private void moveColRight(int c, int dir) { moveColLeft(c, dir == 1 ? -1 : 1); }

        public void execute(String[] parts) {
            String op = parts[0];
            if (parts.length == 1) { return; }
            
            if (parts.length == 2) {
                String dir = parts[1];
                switch (op) {
                    case "turn":
                        if (dir.equals("left")) turnLeft();
                        else if (dir.equals("right")) turnRight();
                        break;
                    case "rotate":
                        if (dir.equals("front")) rotateFront();
                        else if (dir.equals("back")) rotateBack();
                        else if (dir.equals("left")) rotateLeft();
                        else if (dir.equals("right")) rotateRight();
                        break;
                }
                return;
            }
            
            if (parts.length == 3) {
                String side = parts[0];
                int k = Integer.parseInt(parts[1]) - 1; 
                String dir = parts[2];
                
                switch (side) {
                    case "front":
                        if (dir.equals("left")) moveRowFront(k, -1);
                        else if (dir.equals("right")) moveRowFront(k, 1);
                        else if (dir.equals("up")) moveColFront(k, -1);
                        else if (dir.equals("down")) moveColFront(k, 1);
                        break;
                    case "top":
                        if (dir.equals("left")) moveRowTop(k, -1);
                        else if (dir.equals("right")) moveRowTop(k, 1);
                        else if (dir.equals("up")) moveColTop(k, -1);
                        else if (dir.equals("down")) moveColTop(k, 1);
                        break;
                    case "base":
                        if (dir.equals("left")) moveRowBase(k, -1);
                        else if (dir.equals("right")) moveRowBase(k, 1);
                        else if (dir.equals("up")) moveColBase(k, -1);
                        else if (dir.equals("down")) moveColBase(k, 1);
                        break;
                    case "back":
                        if (dir.equals("left")) moveRowBack(k, -1);
                        else if (dir.equals("right")) moveRowBack(k, 1);
                        else if (dir.equals("up")) moveColBack(k, -1);
                        else if (dir.equals("down")) moveColBack(k, 1);
                        break;
                    case "left":
                        if (dir.equals("left")) moveRowLeft(k, -1);
                        else if (dir.equals("right")) moveRowLeft(k, 1);
                        else if (dir.equals("up")) moveColLeft(k, -1);
                        else if (dir.equals("down")) moveColLeft(k, 1);
                        break;
                    case "right":
                        if (dir.equals("left")) moveRowRight(k, -1);
                        else if (dir.equals("right")) moveRowRight(k, 1);
                        else if (dir.equals("up")) moveColRight(k, -1);
                        else if (dir.equals("down")) moveColRight(k, 1);
                        break;
                }
            }
        }
        
        public boolean isSolved() {
            for (int f = 0; f < 6; f++) {
                char c = faces[f][0][0];
                boolean solved = true;
                for (int r = 0; r < N; r++) {
                    for (int c_ = 0; c_ < N; c_++) {
                        if (faces[f][r][c_] != c) {
                            solved = false;
                            break;
                        }
                    }
                    if (!solved) break;
                }
                if (solved) return true;
            }
            return false;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] line1 = sc.nextLine().split(" ");
        N = Integer.parseInt(line1[0]);
        K = Integer.parseInt(line1[1]);

        initialFaces = new char[6][N][N];
        for (int f = 0; f < 6; f++) {
            for (int r = 0; r < N; r++) {
                String[] line = sc.nextLine().split(" ");
                for (int c = 0; c < N; c++) {
                    initialFaces[f][r][c] = line[c].charAt(0);
                    colors.add(initialFaces[f][r][c]);
                }
            }
        }

        instructions = new String[K];
        String[][] instructions_split = new String[K][]; 
        for (int i = 0; i < K; i++) {
            instructions[i] = sc.nextLine();
            instructions_split[i] = instructions[i].split(" ");
        }
        
        // Precompute all possible instruction sequences to skip
        Cube[] precomputedCubes = new Cube[K];
        for (int i = 0; i < K; i++) {
            Cube cube = new Cube(initialFaces);
            for (int j = 0; j < K; j++) {
                if (i == j) continue;
                cube.execute(instructions_split[j]);
            }
            precomputedCubes[i] = cube;
        }
        
        for (int i = 0; i < K; i++) { 
            // Case 1: Check if skipping instruction i makes the cube solved (non-faulty cube)
            if (precomputedCubes[i].isSolved()) {
                System.out.print(instructions[i]);
                sc.close();
                return;
            }
            
            // Case 2: Check if the cube is faulty and skipping instruction i makes it solved
            // Only check faces that are almost solved (one square away)
            for (int f = 0; f < 6; f++) {
                for (int r = 0; r < N; r++) {
                    for (int c = 0; c < N; c++) {
                        char originalColor = initialFaces[f][r][c];
                        for (char newColor : colors) {
                            if (newColor == originalColor) continue;
                            
                            // Create a copy of initial faces with one changed square
                            char[][][] modifiedFaces = new char[6][N][N];
                            for (int f2 = 0; f2 < 6; f2++) {
                                for (int r2 = 0; r2 < N; r2++) {
                                    modifiedFaces[f2][r2] = Arrays.copyOf(initialFaces[f2][r2], N);
                                }
                            }
                            modifiedFaces[f][r][c] = newColor;
                            
                            // Test if this faulty cube becomes solved when skipping instruction i
                            Cube faultyCube = new Cube(modifiedFaces);
                            for (int j = 0; j < K; j++) {
                                if (i == j) continue;
                                faultyCube.execute(instructions_split[j]);
                            }
                            
                            if (faultyCube.isSolved()) {
                                System.out.println("Faulty");
                                System.out.print(instructions[i]);
                                sc.close();
                                return;
                            }
                        }
                    }
                }
            }
        }
        
        System.out.print("Not Possible");
        sc.close();
    }
}