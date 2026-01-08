import Training.Boxing;
import Training.Crossfit;
import Training.Running;
import Training.Training;

public  class Main {
    public static void main(String[] args) {
        Training[] activities = {
                new Running(145, 45, 75.5, 8.2),
                new Crossfit(160, 60, 80.0, 25.5),
                new Boxing(150, 40, 78.0)
        };
        for (Training activity : activities) {
            activity.outputConsole();
            System.out.print("\n");
        }
    }
}
