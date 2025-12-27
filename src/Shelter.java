public class Shelter {
    private String shelterName;
    private String city;

    public Shelter(String shelterName, String city) {
        this.shelterName = shelterName;
        this.city = city;
    }

    public String getShelterName() {
        return shelterName;
    }

    public void setShelterName(String shelterName) {
        this.shelterName = shelterName;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public void displayInfo() {
        System.out.println("Shelter: " + shelterName + ", City: " + city);
    }
}
