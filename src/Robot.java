public class Robot {

    // Attribute:
    private String name;
    private int buildYear;
    private int height;
    private String color;
    private int batteryPower;

    // Konstruktor:
    public Robot(String name, int height, String color){
        this.setName(name);
        this.height = height;
        this.color = color;
        this.batteryPower = 100;
        this.buildYear = 2026;
    }

    // Zweiter Konstruktor (Überladung):
    public Robot(String name, int height, String color, int buildYear){
        this.setName(name);
        this.height = height;
        this.color = color;
        this.batteryPower = 100;
        this.buildYear = buildYear;
    }

    // Dritter Konstruktor:
    public Robot(String name, int height, String color, int buildYear, int batteryPower){
        this.setName(name);
        this.height = height;
        this.color = color;
        this.batteryPower = batteryPower;
        this.buildYear = buildYear;
    }


    public String getInfo(){
        return "Robot " + this.name
                + ", height: " + this.height
                + ", build year: " + this.buildYear
                + ", color: " + this.color
                + ", batteryPower: " + this.batteryPower
                + ".";
    }

    public int add(int a, int b){
        this.losePower();
        return a + b;
    }

    public void losePower(){
        this.batteryPower = this.batteryPower - 1;
    }

    public void setBuildYear(int buildYear){
        this.buildYear = buildYear;
    }

    public int getBuildYear(){
        return buildYear;
    }

    public String getName(){
        return this.name;
    }

    public void setName(String name){
        // Validierung
        if (name != null && !name.isEmpty()){
            this.name = name;
        }
    }

    public int getHeight() {
        return this.height;
    }

    public void setHeight(int height) {
        // Validierung
        if (height > 0){
            this.height = height;
        }
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getBatteryPower() {
        return batteryPower;
    }

    public void setBatteryPower(int batteryPower) {
        this.batteryPower = batteryPower;
    }

    public String greet(){
        return "Good day Sir/Madam! I'm " + this.name + "!";
    }

    public String greet(String name){
        return "Good day " + name + "! I'm " + this.name + "!";
    }

    public void clean() {
        // Platzhalter: Konsolenausgabe statt tatsächlicher Implementierung
        IO.println(this.getName() + " startet allgemeine Reinigung.");
    }
}
