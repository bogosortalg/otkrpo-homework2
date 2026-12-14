package app;

public class DiscriminantSolver {

    public static double discriminant(double a, double b, double c) {
        return b * b - 4 * a * c;
    }

    public static double[] solve(double a, double b, double c) {
        double d = discriminant(a, b, c);
        if (d < 0) {
            return new double[0];
        }
        if (d == 0) {
            return new double[]{-b / (2 * a)};
        }
        double sqrtD = Math.sqrt(d);
        return new double[]{(-b - sqrtD) / (2 * a), (-b + sqrtD) / (2 * a)};
    }

    public static void main(String[] args) {
        if (args.length < 3) {
            System.out.println("Неправильное количество аргументов");
            return;
        }
        double a = Double.parseDouble(args[0]);
        double b = Double.parseDouble(args[1]);
        double c = Double.parseDouble(args[2]);
        double[] roots = solve(a, b, c);
        if (roots.length == 0) {
            System.out.println("Нет действительных корней (D < 0)");
        } else {
            for (int i = 0; i < roots.length; i++) {
                System.out.printf("x%d = %.4f%n", i + 1, roots[i]);
            }
        }
        System.out.printf("Дискриминант D = %.4f%n", discriminant(a, b, c));
    }
}
