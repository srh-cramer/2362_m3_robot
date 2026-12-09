public class VacuumRobot extends Robot {

    private int suctionPower;

    public VacuumRobot(String name, int height, String color, int suctionPower){
        // super() kommt in die erste Zeile:
        super(name, height, color);
        this.suctionPower = suctionPower;
    }

    public int getSuctionPower(){
        return this.suctionPower;
    }

    public void setSuctionPower(int suctionPower){
        this.suctionPower = suctionPower;
    }

    @Override
    public String getInfo(){
        return super.getInfo() + ", suction power: " + this.getSuctionPower();
    }

    @Override
    public void clean() {
        // Platzhalter: Konsolenausgabe statt tatsächlicher Implementierung
        IO.println(this.getName() + " startet Bodenreinigung mit "
                + this.suctionPower + " Watt Saugleistung.");
    }

}
