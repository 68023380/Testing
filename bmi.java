public class bmi {

    public static double calculateBmi(double weightKg, double heightCm) {
        if (weightKg < 0.1 || weightKg > 300.0 || heightCm < 30.0 || heightCm > 250.0) {
            throw new IllegalArgumentException("weightKg or heightCm out of range");
        }
        double h = heightCm / 100;
        double result = weightKg / (h * h);
        return Math.round(result * 10) / 10.0;
    }

    public static String classifyBmi(double bmi) {
        if (bmi < 18.5) {
            return "UNDERWEIGHT";
        } else if (bmi <= 24.9) {
            return "NORMAL";
        } else if (bmi <= 29.9) {
            return "OVERWEIGHT";
        } else {
            return "OBESE";
        }
    }
}