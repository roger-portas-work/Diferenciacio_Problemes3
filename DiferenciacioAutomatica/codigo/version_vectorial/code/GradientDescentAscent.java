package version_vectorial;

public class GradientDescentAscent {
    
    public static double[][] gradientDescent (Function func, double[] startPoint, double learningRate, int maxIterations) {
        double[][] trajectory = new double[maxIterations][3]; //Matriu para almacenar [x1,x2,f(x1,x2)]
        for (int i = 0; i < maxIterations; i++) {
            DualNumber result = func.evaluate(startPoint);
            
            trajectory[i][0] = startPoint[0];
            trajectory[i][1] = startPoint[1];
            trajectory[i][2] = result.u;

            System.out.println ("Iteration " + (i + 1));
            System.out.println ("f(" + startPoint[0] + " , " + startPoint[1] + ") = " + result.u);
            System.out.println ("df/dx1 = " + result.uprime[0]);
            System.out.println ("df/dx2 = " + result.uprime[1]);

            startPoint[0] -= learningRate * result.uprime[0];
            startPoint[1] -= learningRate * result.uprime[1];

            if ( Math.abs(result.uprime[0]) < 1E-1 && Math.abs(result.uprime[1]) < 1E-1) {
                System.out.println ("Converge reached in iteration " + (i + 1));
                break;
            }  
        }
        return trajectory;
    }

    public static double[][] gradientAscent (Function func, double[] startPoint, double learningRate, int maxIterations) {
        double[][] trajectory = new double[maxIterations][3]; //Matriu para almacenar [x1,x2,f(x1,x2)]
        for (int i = 0; i < maxIterations; i++) {
            DualNumber result = func.evaluate(startPoint);
            
            trajectory[i][0] = startPoint[0];
            trajectory[i][1] = startPoint[1];
            trajectory[i][2] = result.u;

            System.out.println ("Iteration " + (i + 1));
            System.out.println ("f(" + startPoint[0] + " , " + startPoint[1] + ") = " + result.u);
            System.out.println ("df/dx1 = " + result.uprime[0]);
            System.out.println ("df/dx2 = " + result.uprime[1]);

            startPoint[0] += learningRate * result.uprime[0];
            startPoint[1] += learningRate * result.uprime[1];

            if ( Math.abs(result.uprime[0]) < 1E-1 && Math.abs(result.uprime[1]) < 1E-1) {
                System.out.println ("Converge reached in iteration " + (i + 1));
                break;
            }
            
        }
        return  trajectory;
    }

}