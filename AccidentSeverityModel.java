import org.apache.commons.math3.stat.regression.OLSMultipleLinearRegression;

public class AccidentSeverityModel {
    public static void main(String[] args) {
        // Example data: each row = [speed, alcohol_level, seatbelt, road_condition, visibility]
        double[][] features = {
            {80, 1.2, 0, 2, 3},
            {60, 0.0, 1, 0, 10},
            {100, 0.8, 0, 1, 5},
            {40, 0.0, 1, 0, 12},
            {90, 0.5, 1, 1, 6},
            {70, 1.0, 0, 2, 4},
            {55, 0.0, 1, 1, 9},
            {110, 1.5, 0, 2, 2}
        };

        // Corresponding severity scores
        double[] severity = {12.5, 3.2, 10.8, 2.5, 8.5, 9.3, 4.1, 13.0};

        // Create the model
        OLSMultipleLinearRegression regression = new OLSMultipleLinearRegression();
        regression.newSampleData(severity, features);

        // Train and get coefficients
        double[] coeff = regression.estimateRegressionParameters();

        System.out.println("=== Accident Severity Model ===");
        System.out.println("Intercept: " + coeff[0]);
        for (int i = 1; i < coeff.length; i++) {
            System.out.println("Coefficient " + i + ": " + coeff[i]);
        }

        // Example prediction
        double[] test = {90, 1.0, 0, 2, 4};
        double predictedSeverity = coeff[0];
        for (int i = 0; i < test.length; i++) {
            predictedSeverity += coeff[i + 1] * test[i];
        }

        System.out.printf("\nPredicted severity score: %.2f%n", predictedSeverity);
    }
}
