/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.oop_ca;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

/**
 *
 * @author Jessica 
 */
public class ReadAccounts {
    private boolean fileEmpty;
    private File infile;
    private String regex, account[];
    //protected so other classes can use it
    protected String uName;
    private FileReader fr;
    private BufferedReader br;
    protected ArrayList<String[]> accList;//https://www.w3schools.com/java/java_arraylist.asp -> to see how to use an array list
    public ReadAccounts(){
        infile=new File("Accounts.txt");
        regex="[,]";//defines where the string should be split
        accList = new ArrayList<>();
        uName="Guest";
    }
    //turns Accounts.txt to an ArrayList, used to search password and usernames 
    public void createAccList(){
      
        String data, account[];
        //used petition class exercise for how to read and write to files
        try{
            
            fr=new FileReader(infile);
            br=new BufferedReader(fr);
            //https://www.w3schools.com/java/tryjava.asp?filename=demo_ref_string_split -> used for spliting the password
             
            
            data=br.readLine();
            
            while( data !=null ){
                account=data.split(regex);
                accList.add(account);
                
                data=br.readLine(); 
            }
            
            br.close();
        }catch(IOException e){
            System.out.println("Error in reading file"+e);
        }
    }
    //used to set the username and tells it to run the createSession()
    public void accUN(String uName){
        this.uName=uName;
        createSession();
    }
    //creates the session file
    public void createSession(){
        File outfile;
        FileWriter fw;
        BufferedWriter bw;
        try{
            outfile= new File("session.txt");
            fw= new FileWriter(outfile, true);
            bw=new BufferedWriter(fw);

            bw.write(uName);
            
            bw.close();
            
        }catch(FileNotFoundException e){
            uName="Guest";
        }catch(IOException e){
            System.out.println("Error in writing to the file"+e);
        }
        
    }
    //checks the session.txt file to see what the username is
    public String readAccUN(){
        FileReader frUN;
        File session= new File("session.txt");
        try{
            
            frUN=new FileReader(session);
            br=new BufferedReader(frUN);
            
             
            
            uName=br.readLine();
            
            br.close();
        }catch(FileNotFoundException e){
            uName="Guest";
        }
        catch(IOException e){
            System.out.println("Error in reading file"+e);
        }
        if(uName==null){
            uName="Guest";
        }
        return uName;
        
    }
}
