import java.time.LocalDate;

public class BasicCar implements Rentable{
    private String carName;
    private String color;
    private String clName;

    private boolean isRent = false;
   private int priceAday;
    private int rentDays;

    @Override
    public void rent(String clientName, int days) {
        if (isRent==false) {
            System.out.println("The car is free to rent!");
            isRent =true;

        } else {
            System.out.println("The car can't be rent!");
        }
        rentDays = days;
        clName= clientName;
    }

    @Override
    public void returnVehicle() {
        isRent = false;
        System.out.println("The car has been returned!");
        rentDays=0;
    }

    @Override
    public void priceAlldays (){
        priceAday = 500;

        System.out.println("Rent Cost Per Day: "+priceAday+"\nYour days: "+
                rentDays+"\nTotal price: "+(priceAday*rentDays));

    }

    @Override
    public void showInfo() {
        color = "white";
        carName = "Mercedes";
        System.out.println("Client Name: "+clName);
        System.out.println("Rent days: "+rentDays);
        System.out.println("Car name: "+carName+"; Color: "+color );


    }
}
