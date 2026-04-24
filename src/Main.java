//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    BasicCar car1 = new BasicCar();
    System.out.println("_______BASIC CAR INFO:_______");
    car1.rent("John Smith", 7);
    car1.showInfo();
    car1.priceAlldays();
    car1.returnVehicle();

    PremiumCar pr_Car1 = new PremiumCar();
    System.out.println();
    System.out.println("______PREMIUM CAR INFO:______");

    pr_Car1.rent("Kate Winslet", 10);
    pr_Car1.addInsurance("BASIC");
    pr_Car1.showContract();
    pr_Car1.calculateTotalCost();
    pr_Car1.showInfo();
    pr_Car1.returnVehicle();

    PremiumCar pr_Car2 = new PremiumCar();
    System.out.println();
    System.out.println("______PREMIUM CAR INFO (2):______");

    pr_Car1.rent("AIzada", 8);
    pr_Car1.addInsurance("FULL");
    pr_Car1.showContract();
    pr_Car1.calculateTotalCost();
    pr_Car1.showInfo();
    pr_Car1.returnVehicle();

}