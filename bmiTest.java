import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class bmiTest {

    // ---------- เส้นทางปกติ ----------

    @Test
    public void underweight() {
        double b = bmi.calculateBmi(50.0, 170.0);
        assertEquals(17.3, b, 0.001);
        assertEquals("UNDERWEIGHT", bmi.classifyBmi(b));
    }

    @Test
    public void normal() {
        double b = bmi.calculateBmi(65.0, 170.0);
        assertEquals(22.5, b, 0.001);
        assertEquals("NORMAL", bmi.classifyBmi(b));
    }

    @Test
    public void overweight() {
        double b = bmi.calculateBmi(80.0, 170.0);
        assertEquals(27.7, b, 0.001);
        assertEquals("OVERWEIGHT", bmi.classifyBmi(b));
    }

    @Test
    public void obese() {
        double b = bmi.calculateBmi(95.0, 170.0);
        assertEquals(32.9, b, 0.001);
        assertEquals("OBESE", bmi.classifyBmi(b));
    }

    // ---------- ค่าเกินช่วง (BVA) ----------

    @Test(expected = IllegalArgumentException.class)
    public void weightTooLow() {
        bmi.calculateBmi(0.0, 170.0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void weightTooHigh() {
        bmi.calculateBmi(300.1, 170.0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void heightTooLow() {
        bmi.calculateBmi(60.0, 29.9);
    }

    @Test(expected = IllegalArgumentException.class)
    public void heightTooHigh() {
        bmi.calculateBmi(60.0, 250.1);
    }

    // ---------- ค่าขอบที่ยังใช้ได้ (Valid) ----------

    @Test
    public void validBoundaries() {
        bmi.calculateBmi(0.1, 170.0);
        bmi.calculateBmi(300.0, 170.0);
        bmi.calculateBmi(60.0, 30.0);
        bmi.calculateBmi(60.0, 250.0);
    }

    // ---------- ขอบเขตของกลุ่ม BMI ----------

    @Test
    public void bmiCategoryBoundaries() {
        assertEquals("UNDERWEIGHT", bmi.classifyBmi(18.4));
        assertEquals("NORMAL", bmi.classifyBmi(18.5));
        assertEquals("NORMAL", bmi.classifyBmi(24.9));
        assertEquals("OVERWEIGHT", bmi.classifyBmi(25.0));
        assertEquals("OVERWEIGHT", bmi.classifyBmi(29.9));
        assertEquals("OBESE", bmi.classifyBmi(30.0));
    }
}