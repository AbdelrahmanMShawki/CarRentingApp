package org.example.rentingOffice;

import java.util.Scanner;

public class LuxuryCar extends Car{
    private double insuranceFee;
    private final int minRentalDays=3;


    public LuxuryCar(int id, String brand, String model, int year, double rentPricePerDay, double insuranceFee) {
        super(id, brand, model, year, rentPricePerDay);
        this.insuranceFee=insuranceFee;
    }


    public static boolean addLuxuryCar(Car[] cars){
        Scanner input=new Scanner(System.in);
        if (getCarCount()==20)
        {
            System.out.println("the store has maximum capacity of cars so car not added");
            return false;
        }
        int id;
        String brand;
        String model;
        int year;
        double price;
        double insuranceFee;

        System.out.println("please enter the details of the car you want to enter");
        System.out.println("please enter the id:");

        while (true){
            if (input.hasNextInt()){
                id= input.nextInt();
                if(id>0)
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

        System.out.println("please enter the insurance fee you want: ");

        while (true){
            if (input.hasNextInt()){
                insuranceFee= input.nextDouble();
                if(insuranceFee>0)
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

        cars[getCarCount()]=new LuxuryCar(id,brand,model,year,price,insuranceFee);
        setCarCount(getCarCount()+1);
        System.out.println("Luxury car added successfully");
        return true;

    }

    @Override
    public boolean rentCar(Customer[] customers, Car[] cars, int custPos, int carPos, int carID,int days) {

        if (days<minRentalDays){
            System.out.println("You can not rent this car for this number of days as this is luxury car and it requires minimum number of days");
            return false;
        }
        double costNoTax=(days*cars[carPos].getRentPricePerDay())+insuranceFee;

        cars[carPos].setAvailable(false);;
        customers[custPos].setRentedCarId(carID);
        customers[custPos].setRentalDays(days);
        customers[custPos].setTotalPaid(costNoTax*(1+cars[carPos].getTaxRate()));

        System.out.println("#####rental Receipt######");
        System.out.println("customer name: "+customers[custPos].getName());
        System.out.println("Rented car is: "+cars[carPos].getBrand()+" "+cars[carPos].getModel()+" "+cars[carPos].getYear());
        System.out.println("car is rented for "+days+" days");
        System.out.println("total cost is: "+customers[custPos].getTotalPaid());
        return true;
    }
    public static void displayCar(LuxuryCar car){
        System.out.println("insurance fee: "+car.insuranceFee+" min rental period: "+car.minRentalDays);
    }
}
