package Training;

public class Boxing extends Training{

    public Boxing(int averagePulse, int time, double weight) {
        super( averagePulse,  time, weight);

    }

    @Override
    public void outputConsole() {
        System.out.printf("Тренування з боксінгу! Тривалість %d хв. Кілокалорій: %.2f", getTime(),calorieExpenditure());
    }
}
