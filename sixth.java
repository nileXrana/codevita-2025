import java.util.*;

public class sixth {
    static class HorizontalLine {
        int y, x1, x2;
        HorizontalLine(int y, int x1, int x2) {
            this.y = y;
            this.x1 = Math.min(x1, x2);
            this.x2 = Math.max(x1, x2);
        }
    }

    static class VerticalLine {
        int x, y1, y2;
        VerticalLine(int x, int y1, int y2) {
            this.x = x;
            this.y1 = Math.min(y1, y2);
            this.y2 = Math.max(y1, y2);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<HorizontalLine> horizontalLines = new ArrayList<>();
        List<VerticalLine> verticalLines = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            int x1 = sc.nextInt();
            int y1 = sc.nextInt();
            int x2 = sc.nextInt();
            int y2 = sc.nextInt();
            if (y1 == y2 && x1 != x2) {
                horizontalLines.add(new HorizontalLine(y1, x1, x2));
            } else if (x1 == x2 && y1 != y2) {
                verticalLines.add(new VerticalLine(x1, y1, y2));
            }
        }

        boolean[][] intersects = new boolean[horizontalLines.size()][verticalLines.size()];
        for (int i = 0; i < horizontalLines.size(); i++) {
            HorizontalLine h = horizontalLines.get(i);
            for (int j = 0; j < verticalLines.size(); j++) {
                VerticalLine v = verticalLines.get(j);
                intersects[i][j] = (h.x1 <= v.x && v.x <= h.x2 && v.y1 <= h.y && h.y <= v.y2);
            }
        }

        int count = 0;
        
        for (int i = 0; i < horizontalLines.size(); i++) {
            for (int j = i + 1; j < horizontalLines.size(); j++) {
                for (int k = 0; k < verticalLines.size(); k++) {
                    for (int l = k + 1; l < verticalLines.size(); l++) {
                        if (intersects[i][k] && intersects[i][l] && 
                            intersects[j][k] && intersects[j][l]) {
                            count++;
                        }
                    }
                }
            }
        }
        System.out.println(count);
    }
}