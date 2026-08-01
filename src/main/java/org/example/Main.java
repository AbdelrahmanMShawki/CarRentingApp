package org.example;

import java.util.Scanner;
import org.example.rentingOffice.*;

public class Main {
    static final int maxCars=20;
    static final int maxCustomer=20;

    public static void main(String[] args) {

        System.out.println("Hello and welcome to SpeedWay Car rentals management APP");

        Scanner input =new Scanner(System.in);


        Car.setCarCount(0);
        Customer.setCount(0);
        Car[] cars=new Car[maxCars];
        Customer[] customers=new Customer[maxCustomer];
        double totalIncome=0;


        while (true){
            System.out.println("please choose the operation you want to do");
            System.out.println("======================================== \n" +
                    "SPEEDWAY RENTALS SYSTEM \n" +
                    "======================================== \n" +
                    "1. Add Regular Car \n" +
                    "2. Add Luxury Car \n" +
                    "3. Add Customer \n" +
                    "4. Display All Cars \n" +
                    "5. Display Available Cars \n" +
                    "6. Rent a Car \n" +
                    "7. Return a Car \n" +
                    "8. Search Car by ID \n" +
                    "9. Search Car by Brand \n" +
                    "10. Display All Customers \n" +
                    "0. Exit \n" +
                    "======================================== \n" +
                    "Enter your choice: ");

            int operation;
            while (true){
                if (input.hasNextInt()){
                    operation=input.nextInt();
                    if(operation>=0&&operation<=10)
                        break;
                }
                else {


                    input.nextLine();

                }
                System.out.println("INVALID CHOICE: please enter a numeric positive value from 0 and 10");
            }


            if (operation==0){
                System.out.println("Thank you For using the App here is a summary GOOD BYE SEE YOU SOON :)");
                System.out.println("total number of customers being served= "+ Customer.getCount());
                System.out.println("total number of cars of cars in the system= "+ Car.getCarCount());
                for (int i=0;i<Customer.getCount();i++)
                    totalIncome+=customers[i].getTotalPaid();
                System.out.println("total income= "+ totalIncome);
                break;
            }


            switch (operation){
                case 1:
                  Car.addCar(cars);
                  break;
                case 2:
                  LuxuryCar.addLuxuryCar(cars);
                  break;
                case 3:
                    Customer.addCustomer(customers);
                    break;
                case 4:
                    Car.displayAllCars(cars);
                    break;
                case 5:
                    Car.displayAvailable(cars);
                    break;
                case 6:
                    int custID;
                    System.out.println("please enter the id of customer who wants to rent :");

                    while (true){
                        if (input.hasNextInt()){
                            custID= input.nextInt();
                            if(custID>=0)
                                break;
                        }
                        else {
                            System.out.println("ID cannot be a negative number please enter a positive one");
                            input.nextLine();
                        }
                    }

                    int  custPos=Customer.findID(customers,custID);

                    if (custPos==-1){
                        System.out.println("Cannot rent a car to this customer as his id doesnot exist in the system");
                        break;
                    }
                    int carID;
                    System.out.println("please enter the id of car the customer wants to rent :");

                    while (true){
                        if (input.hasNextInt()){
                            carID= input.nextInt();
                            if(carID>=0)
                                break;
                        }
                        else {
                            System.out.println("ID cannot be a negative number please enter a positive one");
                            input.nextLine();
                        }
                    }

                    int  carPos=Car.findID(cars,carID);
                    if (carPos==-1){
                        System.out.println("Cannot rent this car as its id doesnot exist in the system");
                        break;
                    }

                    if (customers[custPos].getRentedCarId()!=-1){
                        System.out.println("cannot rent to this custommer because he is already renting a car");
                        break;
                    }

                    if (!cars[carPos].isAvailable()){
                        System.out.println("can not rent this car as someone is already renting it");
                        break;
                    }
                    int days;
                    System.out.println("please enter the number of days the customer wants to rent :");

                    while (true){
                        if (input.hasNextInt()){
                            days= input.nextInt();
                            if(days>0)
                                break;
                        }
                        else {
                            System.out.println("days cannot be a negative or zero number please enter a positive NON ZERO number");
                            input.nextLine();
                        }
                    }
                    boolean added=cars[carPos].rentCar(customers,cars,custPos,carPos,carID,days);
                    if (added) {
                    }
                    else
                    {
                        System.out.println("not added successfully");
                    }
                    break;
                case 7:
                    int customerID;
                    System.out.println("please enter the id of customer who wants to return car :");

                    while (true){
                        if (input.hasNextInt()){
                            customerID= input.nextInt();
                            if(customerID>=0)
                                break;
                        }
                        else {
                            System.out.println("ID cannot be a negative number please enter a positive one");
                            input.nextLine();
                        }
                    }

                    int  customerPos=Customer.findID(customers,customerID);

                    if (customerPos==-1){
                        System.out.println("Cannot return a car from this customer as his id doesnot exist in the system");
                        break;
                    }

                    if (customers[customerPos].getRentedCarId()==-1){
                        System.out.println("this customer is not renting any car so can not return car");
                        break;
                    }
                    int  carPosition=Car.findID(cars,customers[customerPos].getRentedCarId());
                    cars[carPosition].returnCar(customers,cars,carPosition,customerPos);
                    break;
                case 8:
                    int searchId;
                    System.out.println("please enter the id of car you are searching for its details:");

                    while (true){
                        if (input.hasNextInt()){
                            searchId= input.nextInt();
                            if(searchId>=0)
                                break;
                        }
                        else {
                            System.out.println("ID cannot be a negative number please enter a positive one");
                            input.nextLine();
                        }
                    }

                    Car.searchById(searchId,cars);
                break;
                case 9:
                    String searchBrand;
                    input.nextLine();
                    System.out.println("please enter the brand you are searching for");

                    searchBrand= input.nextLine();
                    int count=Car.searchByBrand(searchBrand,cars);
                    if(count>0)
                        System.out.println("the number of cars having this brand is "+count);
                    else
                        System.out.println("no car having this Brand");
                break;

                case 10:
                    Customer.displayAllCustomers(customers,cars);
                break;






            }
        }


    }
}