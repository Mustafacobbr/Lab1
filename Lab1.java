import java.util.Random;

public class Lab1 {
public static void main(String[] args) {
short[] f = new short[12];
int index = 0;
for (short i = 3; i <= 25; i += 2) {
f[index] = i;
index++;
}

    float[] x = new float[16];
    Random rand = new Random();
    for (int i = 0; i < 16; i++) {
        x[i] = -14.0f + rand.nextFloat() * (3.0f - (-14.0f));
    }

    double[][] f1 = new double[12][16];
    for (int i = 0; i < 12; i++) {
        for (int j = 0; j < 16; j++) {
            f1[i][j] = calculateElement(f[i], x[j]);
        }
    }

    printMatrix(f1);
}

public static double calculateElement(short fVal, float xVal) {
    if (fVal == 25) {
        return Math.cbrt(Math.cos(Math.pow(2 * xVal, 2)));
        
    } else if (fVal == 9 || fVal == 13 || fVal == 15  || fVal == 19 || 
fVal == 21 || fVal == 23) {
        return Math.pow(Math.sin(Math.cbrt(xVal)) / 0.5, 2);
        
    } else {
        double arcsinPart = Math.asin((xVal - 5.5) / 17);
        double base = Math.exp(xVal / 2.0) - 1.0;
        
        double numerator = Math.pow(Math.pow(1 - arcsinPart, 3),2);
        
        double exponent = (Math.sqrt(xVal) / 2.0 * arcsinPart) / 2.0;
        double denominator = Math.pow(base, exponent);
        
        return numerator / denominator;
    }
}

public static void printMatrix(double[][] matrix) {
    for (int i = 0; i < matrix.length; i++) {
        for (int j = 0; j < matrix[i].length; j++) {
            System.out.printf("%10.4f ", matrix[i][j]);
        }
        System.out.println();
    }
}}


