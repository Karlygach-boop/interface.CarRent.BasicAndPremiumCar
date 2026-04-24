public interface Insurable extends Rentable {

    void addInsurance (String type);
    void calculateTotalCost();
    void showContract();
}
