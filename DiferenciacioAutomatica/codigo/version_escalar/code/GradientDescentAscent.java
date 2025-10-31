package version_escalar;

public class GradientDescentAscent {
    public static double gradientDescent(Function func, double startPoint, double learningRate, int maxIterations) {
        for (int i = 0; i < maxIterations ; i++) {
            DualNumber result = func.evaluate(new DualNumber(startPoint, 1.0));
            
            System.out.println ("Iteration " + (i + 1));
            System.out.println ("f(" + startPoint + ") = " + result.u);
            System.out.println ("df/dx = " + result.uprime);

            startPoint -= learningRate * result.uprime;

            if ( Math.abs(result.uprime) < 1E-6 && Math.abs(result.u) < 1E-6) {
                System.out.println ("Converge reached in iteration " + (i + 1));
                break;
            }
        }

        return startPoint;
    }

    public static double gradientAscent(Function func, double startPoint, double learningRate, int maxIterations) {
        for (int i = 0; i < maxIterations ; i++) {
            DualNumber result = func.evaluate(new DualNumber(startPoint, 1.0));
            
            System.out.println ("Iteration " + (i + 1));
            System.out.println ("f(" + startPoint + ") = " + result.u);
            System.out.println ("df/dx = " + result.uprime);

            startPoint += learningRate * result.uprime;

            if ( Math.abs(startPoint) > 1E-3 || Math.abs(result.u) > 1E-3) {
                System.out.println ("Diverging detected, the iteration stops" + (i + 1));
                break;
            }

            if ( Math.abs(result.uprime) < 1E-6 && Math.abs(result.u) < 1E-6 ) {
                System.out.println ("Converge reached in iteration " + (i + 1));
                break;
            }
        }
        return startPoint;
    }
}