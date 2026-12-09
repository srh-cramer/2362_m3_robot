public class WindowCleaningRobot extends Robot {

    private double waterPower;

    public WindowCleaningRobot(String name, int height, String color, double waterPower){
        super(name, height, color);
        this.waterPower = waterPower;
    }

    @Override
    public void clean() {
        // Platzhalter: Konsolenausgabe statt tatsächlicher Implementierung
        IO.println(this.getName() + " startet Fensterreinigung mit "
                + this.waterPower + " PSI Wasserdruck.");
    }


}
