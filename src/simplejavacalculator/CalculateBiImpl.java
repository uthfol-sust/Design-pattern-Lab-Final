package simplejavacalculator;

import static java.lang.Math.pow;

public class CalculateBiImpl implements Actions{

    public enum BiOperatorModes {
        normal, add, minus, multiply, divide , xpowerofy
    }

    private Calculator.BiOperatorModes mode = Calculator.BiOperatorModes.normal;

    @Override
    public Double calculateBiImpl(double num1,double num2) {
        if (mode.equals(Calculator.BiOperatorModes.normal)) {
            return num2;
        }
        if (mode.equals(Calculator.BiOperatorModes.add)) {
            if (num2 != 0) {
                return num1 + num2;
            }

            return num1;
        }
        if (mode.equals(Calculator.BiOperatorModes.minus)) {
            return num1 - num2;
        }
        if (mode.equals(Calculator.BiOperatorModes.multiply)) {
            return num1 * num2;
        }
        if (mode.equals(Calculator.BiOperatorModes.divide)) {
            return num1 / num2;
        }
        if (mode.equals(Calculator.BiOperatorModes.xpowerofy)) {
            return pow(num1,num2);
        }

        // never reach
        throw new Error();
    }

}
