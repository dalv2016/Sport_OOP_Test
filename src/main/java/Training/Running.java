package Training;

public class Running extends Training{

    private final double distance;

    public Running(int averagePulse, int time, double weight, double distance) {
        super( averagePulse,  time, weight);
        this.distance = distance;
    }

    @Override
    public void outputConsole() {
        System.out.printf("Бігове тренування! Тривалість %d хв. Дистанція: %.1f км. Кілокалорій: %.2f", getTime(),distance,calorieExpenditure());
    }
}
