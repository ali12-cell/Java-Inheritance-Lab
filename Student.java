/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.oop_6;

/**
 *
 * @author IT SHOP
 */
public class Student 
{
//field
    String Name;
    int id;
    double gpa;
//constractors
    Student(String Name,int id, double gpa)
    {
    this.Name=Name;
    this.id=id;    
    this.gpa=gpa;    
    }
//Method
//Getter and Setter    
public  String Get_Name()
{
return this.Name ;
}
public  int Get_id()
{
return this.id ;
}
public  double Get_gpa()
{

return this.gpa ;
}
public void Set_Name(String Name)
{
    
  this.Name=Name;  

}
public void Print()
{
System.out.print("Name:"+Name+"\t"+"ID:"+id+"\t"+"Gpa:"+gpa+"\t");
}
    
}
