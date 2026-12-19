package il.ac.tau.cs.software1.polynomial;

import java.util.Arrays;

public class Polynomial {
    private double[] coefficients;

    public Polynomial() {
        this.coefficients = new double[1];
    }

    public Polynomial(double[] coefficients) {
        this.coefficients = Arrays.copyOf(
            coefficients, coefficients.length
        );
    }

    public int getDegree() {
        int i = coefficients.length - 1;
        while (i > 0 && coefficients[i] == 0) {
            i--;
        }
        return i;
    }

    public double getCoefficient(int n) {
        if (n < coefficients.length) {
            return coefficients[n];
        }
        return 0.0;
    }

    public void setCoefficient(int n, double c) {
        if (n >= coefficients.length) {
            coefficients = Arrays.copyOf(coefficients, n + 1);
        }
        coefficients[n] = c;
    }

    public Polynomial adds(Polynomial polynomial) {
        double[] sum = new double[
            Math.max(this.getDegree(), polynomial.getDegree()) + 1
        ];

        for (int i = 0; i < sum.length; i++) {
            sum[i] = this.getCoefficient(i)
                   + polynomial.getCoefficient(i);
        }
        return new Polynomial(sum);
    }

    public Polynomial multiply(double a) {
        double[] product = new double[coefficients.length];

        for (int i = 0; i < coefficients.length; i++) {
            product[i] = coefficients[i] * a;
        }
        return new Polynomial(product);
    }

    public double computePolynomial(double x) {
        double res = 0;

        for (int i = 0; i < coefficients.length; i++) {
            res += coefficients[i] * Math.pow(x, i);
        }
        return res;
    }

    public Polynomial getFirstDerivation() {
        if (coefficients.length < 2) {
            return new Polynomial();
        }

        double[] der = new double[coefficients.length - 1];

        for (int i = 1; i < coefficients.length; i++) {
            der[i - 1] = i * coefficients[i];
        }
        return new Polynomial(der);
    }

    public boolean isExtrema(double x) {
        Polynomial first = this.getFirstDerivation();
        double valueFirst = first.computePolynomial(x);

        Polynomial second = first.getFirstDerivation();
        double valueSecond = second.computePolynomial(x);

        return valueFirst == 0 && valueSecond != 0;
    }
}