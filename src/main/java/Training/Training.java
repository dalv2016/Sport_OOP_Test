package Training;

import lombok.Getter;

public abstract class Training {
    @Getter private final double weight;
    @Getter private final int time;
    @Getter private final int averagePulse;
    public Training(int averagePulse, int time, double weight) {
        this.averagePulse = averagePulse;
        this.time = time;
        this.weight = weight;
    }
    protected Double calorieExpenditure(){
        return 0.014 * weight * time * (0.12 * averagePulse - 7);
    }
    public abstract void outputConsole();
}
