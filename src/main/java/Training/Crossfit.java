package Training;

public class Crossfit extends Training{

    private final double  projectileWight;

    public Crossfit(int averagePulse, int time, double weight, double projectileWight) {
        super( averagePulse,  time, weight);
        this.projectileWight=projectileWight;
    }

    @Override
    public void outputConsole() {
        System.out.printf("Кросфіт тренування! Тривалість %d хв. Середня вага штанги: %.1f кг. Кілокалорій: %.2f ", getTime(),projectileWight,calorieExpenditure());
    }
}
