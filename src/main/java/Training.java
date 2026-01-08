import lombok.Getter;

public abstract class Training {
    private double energy;
    @Getter private double weight;
    @Getter private int time;
    @Getter private int averagePulse;
    public Training(int averagePulse, int time, double weight) {
        this.averagePulse = averagePulse;
        this.time = time;
        this.weight = weight;
    }
    protected Double calorieExpenditure(){
        energy = 0.014 * weight * time * (0.12 * averagePulse - 7);
        return energy;
    }
    public abstract void outputConsole();
}
