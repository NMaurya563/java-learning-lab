package OOPS.Calculator;

public class VeryAdvCalc extends AdvCalc {
    public VeryAdvCalc(int x, int y) {
        super(x, y);
    }

    public int power() {
        return (int) Math.pow(a, b);
    }
}
