package org.example.rentingOffice;

import java.util.Scanner;

public class Car {
    private int  id;
    private String brand;
    private String model;
    private int year;
    private double rentPricePerDay;
    private boolean Available;
    private static int carCount;
    private final double taxRate=0.14;


    public Car(int id, String brand, String model, int year, double rentPricePerDay) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.rentPricePerDay = rentPricePerDay;
        Available = true;


    }



    public int getId() {
        return id;
    }



    public String getBrand() {
        return brand;
    }


    public String getModel() {
        return model;
    }



    public int getYear() {
        return year;
    }



    public double getRentPricePerDay() {
        return rentPricePerDay;
    }

    public void setRentPricePerDay(double rentPricePerDay) {
        this.rentPricePerDay = rentPricePerDay;
    }

    public boolean isAvailable() {
        return Available;
    }

    public void setAvailable(boolean available) {
        Available = available;
    }

    public static int getCarCount() {
        return carCount;
    }

    public static void setCarCount(int carCount) {
        Car.carCount = carCount;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public static int findID(Car[] cars, int id){
        for (int i=0;i<carCount;i++){
            if(id==cars[i].id)
            {
                return i;
            }
        }
        return -1;
    }

    public static boolean addCar(Car[] cars){
        Scanner input=new Scanner(System.in);
        if (carCount==20)
        {
            System.out.println("the store has maximum capacity of cars so car not added");
            return false;
        }
        int id;
        String brand;
        String model;
        int year;
        double price;

        System.out.println("please enter the details of the car you want to enter");
        System.out.println("please enter the id:");

        while (true){
            if (input.hasNextInt()){
                id= input.nextInt();
                if(id>=0)
                    break;
            }
            else {

                input.nextLine();
            }
            System.out.println("ID cannot be a negative number please enter a positive NUMERIC one");
        }

        System.out.println("please enter the brand of car: ");
        brand= input.nextLine();
        input.nextLine();
        System.out.println("please enter the model of car: ");
        model= input.nextLine();


        System.out.println("please enter the manufacturing year: ");

        while (true){
            if (input.hasNextInt()){
                year=input.nextInt();
                if(year>0)
                    break;
            }
            else {

                input.nextLine();
            }
            System.out.println("ID cannot be a negative number please enter a positive NUMERIC one");
        }
        System.out.println("please enter the price you want per day: ");

        while (true){
            if (input.hasNextInt()){
                price= input.nextDouble();
                if(price>0)
                    break;
            }
            else {

                input.nextLine();
            }
            System.out.println("ID cannot be a negative number please enter a positive NUMERIC one");
        }


        if (findID(cars,id)!=-1){
            System.out.println("Error:the car was not added because the id entered already exist ");
            return false;
        }
        if (year<1990||year>2026){
            System.out.println("Error:the car was not added because we only accept cars manufactured between 1990 and 2026");
            return false;
        }

        cars[carCount]=new Car(id,brand,model,year,price);
        carCount++;
        System.out.println("car added successfully");
        return true;

    }


    public static void displayCar(Car car){
        System.out.println("car details: "+car.getId()+ " "+car.getBrand()+" "+car.getModel()+" "+car.getYear()+" price per day: "+car.getRentPricePerDay() );
    }

    public static void displayAllCars(Car[] cars){
        if (carCount==0)
            System.out.println("there are no cars yet");

        if (carCount!=0){
            for (int i=0;i<carCount;i++)
            {
                System.out.print((i+1)+"- ");
                displayCar(cars[i]);
            }

            System.out.println("the total number of cars is: "+ carCount);
        }
    }

    public static void displayAvailable(Car[] cars){
        if (carCount==0)
            System.out.println("there are no cars yet");
        int countAv=0;
        if (carCount!=0){
            for (int i=0;i<carCount;i++)
            {
                if (cars[i].Available) {
                    System.out.println((countAv+1)+"- ");
                    displayCar(cars[i]);
                    countAv++;
                }
            }

            System.out.println("the total number of cars is: "+ carCount+" of which "+countAv+" are available");
        }
    }

    public boolean rentCar(Customer[]customers,Car[]cars,int custPos,int carPos,int carID, int days){

        double costNoTax=days*cars[carPos].rentPricePerDay;

        cars[carPos].Available=false;
        customers[custPos].setRentedCarId(carID);
        customers[custPos].setRentalDays(days);
        customers[custPos].setTotalPaid(costNoTax*(1+cars[carPos].taxRate));

        System.out.println("#####rental Receipt######");
        System.out.println("customer name: "+customers[custPos].getName());
        System.out.println("Rented car is: "+cars[carPos].brand+" "+cars[carPos].model+" "+cars[carPos].year);
        System.out.println("car is rented for "+days+" days");
        System.out.println("total cost is: "+customers[custPos].getTotalPaid());
        return true;




    }

    public boolean returnCar (Customer [] customers,Car[]cars,int carPos,int customerPos){

        cars[carPos].Available=true;
        customers[customerPos].setRentalDays(0);
        customers[customerPos].setRentedCarId(-1);

        System.out.println("car returned successfully");
        return true;

    }

    public static void searchById(int id, Car[] cars){
        for (int i=0;i<carCount;i++){
            if (id==cars[i].id){
                System.out.println("Car found here are its details");
                displayCar(cars[i]);
                return;
            }
        }
        System.out.println("Car not found");
    }
    public static int searchByBrand(String brand, Car[] cars){
        int count=0;
        for (int i=0;i<carCount;i++){
            if (brand.equalsIgnoreCase(cars[i].getBrand())){
                count++;
                displayCar(cars[i]);

            }
        }
        return count;
    }


}
