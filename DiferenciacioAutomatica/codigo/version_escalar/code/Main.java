package version_escalar;

public class Main {
  public static void main (String[] args) {
    Function halfPi = new Constant(Math.PI / 2.0);
    Function x = new X();
    Function expr = new Sin (new Add(halfPi, new Square(x)));

    DualNumber input = new DualNumber(4.0, 1.0);
    DualNumber result = expr.evaluate(input);

    System.out.println("expected output");
    System.out.println("sin(pi/2), x0 = 4.0");

    System.out.println("True");
    System.out.println("f(4.0) = -0.9576594803233841");
    System.out.println("f'(4.0) = 2.3032265333205353");

    System.out.println("Computed");
    System.out.println("f(4.0) = " + result.u);
    System.out.println("f(4.0) = " + result.uprime);

    double[] epsilons = {1.0E-6, 1.0E-8, 1.0E-10, 1.0E-12};
    for (double epsilon : epsilons) {
      double numericalDerivate = NumericalDifferentiation.finiteDifference(expr, 4.0, epsilon);
      double error = Math.abs(numericalDerivate - 2.3032265333205353);
      System.out.println("For epsilon " + epsilon + ", numerical derivate = " + numericalDerivate + " , error = " + error);
    }
    /*
    System.out.println("Gradient Descent and Ascent");

    double startPoint = 4.0;
    double learningRate = 0.1;
    int maxIterations = 1000;

    System.out.println("Gradient Descent");
    GradientDescentAscent.gradientDescent(expr, startPoint, learningRate, maxIterations);

    startPoint = 4.0;

    System.out.println("Gradient Ascent");
    GradientDescentAscent.gradientAscent(expr, startPoint, learningRate, maxIterations);
    */

    System.out.println("Prova dels extrems");
    Function x1 = new X();
    Function sinSquaredX = new Square(new Sin(x1));
    Function cosX = new Cos(x1);
    Function twoCosX = new Multiply(new Constant(2.0), cosX);
    Function expr1 = new Add(sinSquaredX, twoCosX);
    Function finalExpr = new Multiply(new Square(x1), expr1);

    double startPoint1 = 2.0;
    double startPoint2 = 10.0;

    double learningRate_operation = 0.001;
    int maxIterations_operation = 1000;

    System.out.println("Gradient Descent for start point = 2.0\n");
    double minStartPoint2 = GradientDescentAscent.gradientDescent(finalExpr,2.0,learningRate_operation,maxIterations_operation);
    System.out.println("Minimum found at x = " + minStartPoint2);

    System.out.println("Gradient Ascent for start point = 2.0\n");
    double maxStartPoint2 = GradientDescentAscent.gradientAscent(finalExpr,2.0,learningRate_operation,maxIterations_operation);
    System.out.println("Maximum found at x = " + maxStartPoint2);

    System.out.println("Gradient Descent for start point = 10.0\n");
    double minStartPoint10 = GradientDescentAscent.gradientDescent(finalExpr,10.0,learningRate_operation,maxIterations_operation);
    System.out.println("Minimum found at x = " + minStartPoint10);

    System.out.println("Gradient Ascent for start point = 10.0\n");
    double maxStartPoint10 = GradientDescentAscent.gradientAscent(finalExpr,10.0,learningRate_operation,maxIterations_operation);
    System.out.println("Maximum found at x = " + maxStartPoint10);



  }
}
