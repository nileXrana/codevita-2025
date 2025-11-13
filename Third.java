// smallest region :

import java.util.Scanner;
import java.util.Set;
import java.util.HashSet;
import java.util.TreeSet;
import java.util.List;
import java.util.ArrayList;
import java.lang.Math;
import java.lang.Long;

public class Third {

    static class Rect {
        int x1, y1, x2, y2;
        Rect(int x1, int y1, int x2, int y2) {
            this.x1 = x1;
            this.y1 = y1;
            this.x2 = x2;
            this.y2 = y2;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();

        Rect[] rectangles = new Rect[N];
        for (int i = 0; i < N; i++) {
            rectangles[i] = new Rect(
                sc.nextInt(), sc.nextInt(), sc.nextInt(), sc.nextInt()
            );
        }

        Rect paper = new Rect(
            sc.nextInt(), sc.nextInt(), sc.nextInt(), sc.nextInt()
        );

        Set<Integer> invalid_x_folds = new HashSet<>();
        Set<Integer> invalid_y_folds = new HashSet<>();

        for (Rect rect : rectangles) {
            for (int k = rect.x1 + 1; k < rect.x2; k++) {
                invalid_x_folds.add(k);
            }
            for (int k = rect.y1 + 1; k < rect.y2; k++) {
                invalid_y_folds.add(k);
            }
        }

        TreeSet<Integer> x_creases = new TreeSet<>();
        x_creases.add(paper.x1);
        x_creases.add(paper.x2);
        for (int k = paper.x1 + 1; k < paper.x2; k++) {
            if (!invalid_x_folds.contains(k)) {
                x_creases.add(k);
            }
        }

        TreeSet<Integer> y_creases = new TreeSet<>();
        y_creases.add(paper.y1);
        y_creases.add(paper.y2);
        for (int k = paper.y1 + 1; k < paper.y2; k++) {
            if (!invalid_y_folds.contains(k)) {
                y_creases.add(k);
            }
        }

        List<Integer> x_vec = new ArrayList<>(x_creases);
        List<Integer> y_vec = new ArrayList<>(y_creases);

        long min_area = Long.MAX_VALUE;

        for (int i = 0; i < x_vec.size() - 1; i++) {
            long width = x_vec.get(i + 1) - x_vec.get(i);
            for (int j = 0; j < y_vec.size() - 1; j++) {
                long height = y_vec.get(j + 1) - y_vec.get(j);
                long area = width * height;
                min_area = Math.min(min_area, area);
            }
        }

        System.out.print(min_area);
        
        sc.close();
    }
}