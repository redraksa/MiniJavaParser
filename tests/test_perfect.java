class MainClass {
    public static void main(String[] args) {
        System.out.println(new MathSuite().calculate(5, true));
    }
}

class MathSuite {
    public int calculate(int steps, boolean runExtended) {
        int result;
        int i;
        result = 0;
        i = 1;

        if (runExtended && (steps > 0)) {
            while (i <= steps) {
                result = result + i * 2;
                i = i + 1;
            }
        } else {
            result = 0 - 1;
        }

        return result;
    }
}