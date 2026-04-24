import java.time.LocalDate;

public class PremiumCar implements Insurable{
    private String carName;
    private String clName;
    private String color;
//    private LocalDate dateManuf;
    private boolean isRent = false;
    private boolean isInsured = false;
    private int priceAday;
    private int rentDays;
    private String insuranceType;

    @Override
    public void addInsurance(String type) {
        insuranceType = type;
        if (isInsured==false) {
            System.out.println("The car is Insured and can be rent!");

            isInsured = true;
        } else {
            System.out.println("The car has no Insurance and can't be rent!");
        }

    }

    @Override
    public void calculateTotalCost() {
        if (insuranceType.equals("BASIC")) {
            System.out.println("Total price for basic insurance: "+(10*rentDays));
        } else if (insuranceType.equals("FULL")) {
            System.out.println("Total price for full insurance: "+(25*rentDays));
        } else if (insuranceType.equals("THEFT")) {
            System.out.println("If a car was theft: "+(15*rentDays));
        } else {
            System.out.println("You should choose: BASIC,FULL or THEFT!");
        }
    }

    @Override
    public void showContract() {
        carName = "Range Rover";
        color = "Red";
        System.out.println("~~~~~~Rent contract:~~~~~~");
        System.out.println("Client name: "+clName);
        System.out.println("Car: "+carName+" || Color: "+color);
        System.out.println("Total rent days: "+rentDays);
        System.out.println("Incurance Type: "+insuranceType);
//        System.out.println("Total PRICE ");
//      System.out.println(  calculateTotalCost() );
        System.out.println("______________________");
        System.out.println();

    }

    @Override
    public void rent(String clientName, int days) {
        clName = clientName ;
        rentDays = days;
        if (isRent==false) {
            System.out.println("The car is free to rent!");
            isRent =true;

        } else {
            System.out.println("The car can't be rent!");
        }

    }

    @Override
    public void returnVehicle() {
        isRent = false;
        System.out.println("The car has been returned!");
        rentDays=0;

    }

    @Override
    public void priceAlldays() {

    }

    @Override
    public void showInfo() {
        System.out.println("______Show info:______");
        carName = "Range Rover";
        color = "Red";
        System.out.println("General rental information (PREMIUM): ");
        System.out.println("Client name: " + clName);
        System.out.println("Car: "+carName+"\nColor: "+color);
        System.out.println("Insurance Type: "+insuranceType);
        System.out.println("Price:");
        calculateTotalCost();

    }
    public double getInsuranceCostPerDay () {
        switch (insuranceType) {
            case "BASIC": return 10;
            case "FULL": return 25;
            case "THEFT": return 15;
            default: return 0;
        }
    }
}
