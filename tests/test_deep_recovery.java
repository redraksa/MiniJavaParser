class RecoverySuite {
    public static void main(String[] a) {
        System.out.println(1);
    }
}

class BuggyWorker {
    public int process() {
        int x;
        int y;
        
        // 1. Синтаксическая ошибка: два числа подряд без оператора
        x = 10 20; 
        
        // 2. Лексическая ошибка (@) + Синтаксическая (сломанное выражение)
        y = x @ 5; 
        
        // 3. Валидная строка: парсер должен её разобрать, так как восстановился по ';'
        x = 42; 
        
        return x;
    }
}