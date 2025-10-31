package version_vectorial;

public class Main {
  public static void main(String[] args) {
    Function x1 = new Subscript(1);
    Function x2 = new Subscript(2);
    Function gamma = new Constant(0.5);
    Function func = new Add(new Square(x1), new Multiply(gamma, new Square(x2)));

    double[] startPoint = {-0.75, -0.50};

    DualNumber result = func.evaluate(startPoint);

    //Tasa de aprendizaje
    double learningRate = 0.1;
    int maxIterations = 20;

    System.out.println("Gradient Descent");
    GradientDescentAscent.gradientDescent(func, startPoint, learningRate, maxIterations);

    double[][] descentTrajectory = GradientDescentAscent.gradientDescent(func, startPoint, learningRate, maxIterations);
    
    for(double[] step : descentTrajectory) {
      System.out.println("x1: " + step[0] + ", x2: " + step[1] + " ,f(x1,x2): " + step[2]);
    }

    //startPoint[0] = 2.0;
    //startPoint[1] = 3.0;

    startPoint = new double[] {-0.75, -0.5};

    System.out.println("Gradient Ascent");

    double[][] ascentTrajectory = GradientDescentAscent.gradientAscent(func, startPoint, learningRate, maxIterations);
    
    for(double[] step : ascentTrajectory) {
      System.out.println("x1: " + step[0] + ", x2: " + step[1] + " ,f(x1,x2): " + step[2]);
    }
    
    System.out.println("f(2.0, 3.0) = " + result.u);
    System.out.println("df/dx1 = " + result.uprime[0]);
    System.out.println("df/dx2 = " + result.uprime[1]);

    System.out.println("ejemplo 2");
    Function x3 = new Subscript(1);
    Function x4 = new Subscript(2);

    Function gamma2 = new Constant(0.5);
    Function func2 = new Add(new Square(x3), new Multiply(gamma2, new Square(x4)));

    double[] startPoint2 = {2.0, 3.0};
    DualNumber result2 = func2.evaluate(startPoint2);

    System.out.println("f(2.0, 3.0) = " + result2.u);
    System.out.println("df/dx1 = " + result2.uprime[0]);
    System.out.println("df/dx2 = " + result2.uprime[1]);


  }
}
