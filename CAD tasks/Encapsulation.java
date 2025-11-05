class Car{
    private String brand;
    private String model;
    private int year;

    public String getBrand(){
        return brand;
    }

    public void setBrand(String brand){
        this.brand=brand;
    }

    public int getYear(){
        return year;
    }

    public void setYear(int year){
        this.year=year;
    }

    public String getModel(){
        return model;
    }

    public void setModel(String model){
        this.model=model;
    }

}

public class Encapsulation {
  public static void main(String[] args) {
    Car c=new Car();
    c.setBrand("Mahindra");
    c.setYear(2025);
    c.setModel("Scorpio");

    System.out.println("Car brand was : "+c.getBrand());
    System.out.println("Car Model was : "+c.getModel());
    System.out.println("Car Year : "+c.getYear());

  }  
}
