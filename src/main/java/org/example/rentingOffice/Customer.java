package org.example.rentingOffice;

import java.util.Scanner;
import org.example.rentingOffice.*;

public class Customer {
    private int id;
    private String name;
    private int phone;
    private int rentedCarId;
    private int rentalDays;
    private double TotalPaid;
    private static int count;


    public Customer(int id, String name, int phone) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.rentedCarId = -1;
        this.rentalDays = 0;
        TotalPaid = 0;

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPhone() {
        return phone;
    }

    public void setPhone(int phone) {
        this.phone = phone;
    }

    public int getRentedCarId() {
        return rentedCarId;
    }

    public void setRentedCarId(int rentedCarId) {
        this.rentedCarId = rentedCarId;
    }

    public int getRentalDays() {
        return rentalDays;
    }

    public void setRentalDays(int rentalDays) {
        this.rentalDays = rentalDays;
    }

    public double getTotalPaid() {
        return TotalPaid;
    }

    public void setTotalPaid(double totalPaid) {
        TotalPaid = totalPaid;
    }

    public static int getCount() {
        return count;
    }

    public static void setCount(int count) {
        Customer.count = count;
    }


    public static int findID(Customer[] customers, int id){
        for (int i=0;i<count;i++){
            if(id==customers[i].id)
            {
                return i;
            }
        }
        return -1;
    }

    public static boolean addCustomer(Customer[] customers){
        Scanner input=new Scanner(System.in);
        if (count==20)
        {
            System.out.println("the store has maximum capacity of customers served no more customer can be added");
            return false;
        }
        int id;
        String name;

        int phone;


        System.out.println("please enter the details of the customer you want to enter");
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
            System.out.println("ID cannot be a negative number please enter a positive NUMERIC value");
        }

        input.nextLine();
        System.out.println("please enter the name of customer: ");
        name= input.nextLine();




        System.out.println("please enter the mobile number of customer: ");

        while (true){
            if (input.hasNextInt()){
                phone=input.nextInt();
                if(phone>0)
                    break;
            }
            else {

                input.nextLine();
            }
            System.out.println("phone number cannot be a negative number please enter a positive NUMERIC one");
        }



        if (findID(customers,id)!=-1){
            System.out.println("Error:the customer was not added because the id entered already exist ");
            return false;
        }


        customers[count]=new Customer(id,name,phone);
        count++;
        System.out.println("customer added successfully");
        return true;

    }

    public static void displayAllCustomers(Customer[]customers,Car[]cars){
        System.out.println("here are the list of customers with there details");
        for (int i=0;i<count;i++){
            System.out.println("customer details: ");
            System.out.println("id: "+customers[i].id+" name: "+customers[i].name+" phone: "+customers[i].phone);
            System.out.println("rental details (car rented): ");
            if (customers[i].rentedCarId==-1)
                System.out.println("None");
            else
            {
                int pos= Car.findID(cars,customers[i].rentedCarId);
                Car.displayCar(cars[pos]);
            }
        }
    }

}
