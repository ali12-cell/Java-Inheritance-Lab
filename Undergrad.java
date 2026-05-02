/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.oop_6;
//Inheritance
public class Undergrad extends Student
{
    int year;
    Undergrad(String Name,int id,double gpa,int year)    
    {
    super(Name,id,gpa);   
    this.year=year;
    }
    public void Set_Year(int year)
    {
    this.year=year;
    }
    public int Get_Year()
    {
    return this.year;
    }
    //overriding
    public void Print()
    {
    super.Print();
    System.out.print("\t"+"Year:"+year);
    }
    
    
    
    
    
}
