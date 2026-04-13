/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

package carclassice4;

/**
 *
 * @author Student
 */
public class Car {
    //Attributes
String brand;
String model;
int year;

// constructor
public Car(String brandName, String modelName, int yearValue){
    brand = brandName;
    model = modelName;
    year = yearValue;
    }
// Display method
public void display(){
    System.out.println("Brand:" + brand );
    System.out.println("Model:" + model );
    System.out.println("Year:" + year );
}
public static void main(String[] args){
    Car car1 = new Car("Mercedes-Benz" , "C200" ,2022);
    car1.display();
}
    
}
