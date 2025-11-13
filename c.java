import java.util.*;

public class c {

    static class ak {
        int a, b, c, d;
        ak(int a, int b, int c, int d) {
            this.a = a; this.b = b; this.c = c; this.d = d;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        ak[] bk = new ak[n];

        for (int i = 0; i < n; i++)
            bk[i] = new ak(sc.nextInt(), sc.nextInt(), sc.nextInt(), sc.nextInt());

        ak rox = new ak(sc.nextInt(), sc.nextInt(), sc.nextInt(), sc.nextInt());

        Set<Integer> sx = new HashSet<>();
        Set<Integer> sy = new HashSet<>();

        for (ak r : bk) {
            for (int i = r.a + 1; i < r.c; i++) sx.add(i);
            for (int j = r.b + 1; j < r.d; j++) sy.add(j);
        }

        TreeSet<Integer> tx = new TreeSet<>();
        tx.add(rox.a);
        tx.add(rox.c);
        for (int i = rox.a + 1; i < rox.c; i++)
            if (!sx.contains(i)) tx.add(i);

        TreeSet<Integer> ty = new TreeSet<>();
        ty.add(rox.b);
        ty.add(rox.d);
        for (int j = rox.b + 1; j < rox.d; j++)
            if (!sy.contains(j)) ty.add(j);

        List<Integer> vx = new ArrayList<>(tx);
        List<Integer> vy = new ArrayList<>(ty);

        long best = Long.MAX_VALUE;

        for (int i = 0; i < vx.size() - 1; i++) {
            long w = vx.get(i + 1) - vx.get(i);
            for (int j = 0; j < vy.size() - 1; j++) {
                long h = vy.get(j + 1) - vy.get(j);
                best = Math.min(best, w * h);
            }
        }

        System.out.print(best);
        sc.close();
    }
}
