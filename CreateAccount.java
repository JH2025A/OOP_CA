/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.oop_ca;

import java.io.BufferedWriter;
import java.io.File;

import java.io.FileWriter;
import java.io.IOException;

/**
 *
 * @author Jessica Hall
 */
public class CreateAccount extends ReadAccounts implements Message{
    //creating the variables
    private String password, checkPassword, uName, message;
    private boolean passwordC, uNameAvailable;
    //setting up the constructor(checked class exercises to see how to use super class and interfaces)
    public CreateAccount(String uName, String password, String checkPassword){
        this.uName=uName;
        this.password=password;
        this.checkPassword=checkPassword;
        passwordC=false;
        uNameAvailable=true;
        message="";
        
    }
    
   
    //compute methods
    //checking if the user name exists
    public void createUserName(){
        //createAccList calls function in ReadAccounts responsible for turning the Account.txt file into an ArrayList
        createAccList();
        //searches the ArrayList to check for the user name
        for(int i=0;i<accList.size() ;i++){
            String details[]=accList.get(i);
            if(uName.equals(details[0])){
                uNameAvailable=false;
                message="This user name already exists. ";
            }
        }
       
    }
    //checking if the password is the same
    public void createPassword(){
        passwordC=password.equals(checkPassword);
       
        //checks if the passwords match
        if(passwordC==false){
            message="Passwords don't match. ";
        }
        //checks if the password field is left blank
        if(password.equals("")){
           passwordC=false;
           message="Please set a password. ";
        }
    }
    //checks if the account can be made
   public void checkAccount(){
       //calls function to check the username is available
       createUserName();
       if (uNameAvailable==true){
           //if the username is available it will check the password is correct
           createPassword();
       }
       if (passwordC==true){
           //if the password is correct it will create the account
            createAccount(); 
       }else{
           //otherwise it will set the error message
           message=message+"Failed to create account.";
       }
       
   }
    //creating the account
    public void createAccount(){
        File outfile;
        FileWriter fw;
        BufferedWriter bw;
        try{
            outfile= new File("Accounts.txt");
            fw= new FileWriter(outfile, true);
            bw=new BufferedWriter(fw);

            bw.write(uName+","+password);
            bw.newLine();
            //writes the session username to the session.txt file -> check ReadAccounts
            accUN(uName);
            bw.close();
            
            message="Successfully created account";
            
        }catch(IOException e){
            System.out.println("Error in writing to the file"+e);
        }
        
    }
    //returning the message
    //@Override used because getMessage is from the Message.java interface
    @Override
    public String getMessage(){
        return message;
    }
}
