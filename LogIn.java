/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.oop_ca;



/**
 *
 * @author Jessica Hall
 */
public class LogIn extends ReadAccounts implements Message{
    //creating variables
    private String  password, message;
    protected String uName;
    private boolean passwordT,uNameT;
    public LogIn(){
        message="";
        
        
    }
    public void setUName(String uName){
        this.uName=uName;
    }
    public void setPassword(String password){
        this.password=password;
    }
    //adding methods
    public void checkDetails(){
   
        createAccList();
        String details[];
        for(int i=0; i<accList.size(); i++){
            details=accList.get(i);
            if(uName.equals(details[0])){
                uNameT=true;
                if(password.equals(details[1])){
                    passwordT=true;
                }else{
                    message="Password is incorrect.";
                }
            }
        }
        if (uNameT==false){
            message="This account does not exist. ";
        }
    }
   
    //https://www.geeksforgeeks.org/java/interfaces-in-java/ -> used to understand what interfaces are for/how they work
    @Override
    public String getMessage(){
        //checks the details and determines if they are correct
        checkDetails();
        //check the variables
        if (uNameT==true&&passwordT==true){
            //if they are true it creates the message
            message="Log in successful";
            //writes the session username to the session.txt file -> check ReadAccounts
            accUN(uName);
        }
        return message;
    }
    
}
