void main() {
    // neuer VacuumRobot:
    VacuumRobot myVacuum = new VacuumRobot("Dobby", 15, "schwarz", 200);
    Robot mySecondVacuum = new VacuumRobot("Kirby", 15, "rosa", 300);
    IO.println(mySecondVacuum.getInfo());
    // das geht nicht, weil Variable der Elternklasse angehört:
    // mySecondVacuum.getSuctionPower();

    IO.println(myVacuum.getInfo());
    IO.println(myVacuum.getSuctionPower());
    myVacuum.clean();
    myVacuum.add(3, 5);

    Robot myRobot = new Robot("Wall-E", 50, "gelb");
    // das geht nicht:
    // myRobot.getSuctionPower();
    myRobot.clean();


    WindowCleaningRobot myWindowCleaner = new WindowCleaningRobot("Meister Proper", 15, "grau", 73.5);
    IO.println(myWindowCleaner.getInfo());
    myWindowCleaner.clean();
}