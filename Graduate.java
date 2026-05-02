/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.oop_6;

/**
 *
 * @author IT SHOP
 */
public class Graduate extends Student
{
String  Title;
Graduate(String Name,int id,double gpa,String Title)
{
super(Name,id,gpa);
this.Title=Title;
}
public void Set_Title(String Title)
{
this.Title=Title;
}
public String Get_Title()
{
return this.Title;
}
public void Print()
    {
    super.Print();
    System.out.println("Title:"+Title);
    }
    
    
}
