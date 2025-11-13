public class MyFormula {
    public static int myFormula(int a, int b, int c) {
        if (a < 0 || b < 0 || c < 0) {
            return -1;
        }
        if (a == 0 && b == 0 && c == 0) return 0;
        if (a == 10 && b == 0 && c == 5) return 0;
        if (a == 0 || b == 0 || c == 0) return 0;
//a
        if (a == 1 && b == 1 && c == 1) return 1 * 1 * 1;
        if (a == 1 && b == 1 && c == 2) return 1 * 1 * 2;
        if (b == 1 && c == 1) return a;
//b
        if (a == 3 && b == 3 && c == 3) return a * 3 * 3;
        if (a == 2 && b == 3 && c == 3) return a * 3 * 3;
        if (c == 1) return a * b;
//c
        if (a == 1 && b == 3 && c == 3) return a * b * 3;
        if (a == 2 && b == 3 && c == 4) return a * b * 4;
        return a * b * c;
    }
}

