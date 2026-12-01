void main() {
    Robot myRobot = new Robot("R2D2", 100, "black");
    IO.println(myRobot);
    myRobot.setBuildYear(2000);
    IO.println(myRobot.getBuildYear());
    IO.println("Größe davor: " + myRobot.getHeight());
    myRobot.setHeight(-10);
    IO.println("Größe danach: " + myRobot.getHeight());
    myRobot.setName("");

    Robot mySecondRobot = new Robot("C3PO", 180, "green");
    IO.println(mySecondRobot);

    IO.println(myRobot.getInfo());
    String info = mySecondRobot.getInfo();
    IO.println(info);

    Robot myThirdRobot = new Robot("HAL", 300, "schwarz", 2001);
    IO.println(myThirdRobot.getInfo());

    Robot myFourthRobot = new Robot("Wall-E", 60, "gelb-braun", 3000, 200);
    IO.println(myFourthRobot.getInfo());
    IO.println(myFourthRobot.greet());
    IO.println(myFourthRobot.greet("Frau Cramer"));
//    int result = myRobot.add(5, 7);
//    IO.println(result);
//    IO.println(mySecondRobot.add(20, 4));

//    IO.println("Batteriestand vorher: " + myRobot.batteryPower);
//    myRobot.losePower();
//    IO.println("Batteriestand nachher: " + myRobot.batteryPower);
//
//    IO.println("Batteriestand vorher: " + myRobot.batteryPower);
//    myRobot.add(10, 25);
//    IO.println("Batteriestand nachher: " + myRobot.batteryPower);

    Robot[] robots = new Robot[100];
    for (int i=0; i < robots.length; i++){
        String robotName = "Roboter " + i;
        Robot currentRobot = new Robot(robotName, 180, "silber");
        robots[i] = currentRobot;
    }

//    for (Robot robot : robots){
//        IO.println(robot.getInfo());
//    }
}
