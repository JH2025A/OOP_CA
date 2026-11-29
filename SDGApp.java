/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.oop_ca;

/**
 *
 * @author Jessica Hall
 */
import java.io.File;

public class SDGApp {

    public static void main(String[] args) {
        //creating gui objects
        HomeScreenGUI hsGui=new HomeScreenGUI();
       
        
        //showing the home screen
        hsGui.setVisible(true);
       
        
        //deleting session.txt when the program is shutdown
        //https://stackoverflow.com/questions/1388631/deleting-a-file-during-shutdown-in-java -> used to figure out how to delete the file on shutdown
        File session= new File("session.txt");
        session.deleteOnExit();
        
       
    }
}
