/*Contributor 1 hour = 10 min added 
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package extratime;
import java.io.*;
import java.util.*;
import javax.swing.*;
import java.time.*;

/**
 *
 * @author Contributor
 */
public class ExtraTime {

    /**
     * @param args the command line arguments
     * @throws java.io.IOException
     */
   public static void main (String[] args)throws IOException
      {
            String startTime = JOptionPane.showInputDialog("Enter the START time is the format hh:mm"); //hours minutes
            String endTime = JOptionPane.showInputDialog("Enter the END time is the format hh:mm"); // hours minutes
            int startHour,startMin,endHour,endMin;//declaring variables
            
            try
            {
                Scanner scStart = new Scanner (startTime).useDelimiter(":");//start scanner
                startHour = Integer.parseInt(scStart.next());
                startMin = Integer.parseInt(scStart.next());
                scStart.close();
                
                Scanner scEnd = new Scanner (endTime).useDelimiter(":");
                endHour = Integer.parseInt(scEnd.next());
                endMin = Integer.parseInt(scEnd.next());
                scStart.close();//close scanner
                
                LocalTime start = LocalTime.of(startHour,startMin);//new object
                LocalTime end = LocalTime.of(endHour,endMin);//new object

                if(start.isBefore(end))
                {
                    Duration diff = Duration.between(start,end);
                    long secs = diff.getSeconds();
                    LocalTime timeDiff = LocalTime.ofSecondOfDay(secs);
                    LocalTime allocatedTime = timeDiff.plusMinutes(timeDiff.getHour()*10);
                    System.out.println("Allocated time to write the exam: "+ allocatedTime);

                }
                else{
                    System.out.println("The end time is before the start time");
                }
            } 
            catch (DateTimeException d)
            {
                System.out.println("The input time is invalid");
            }       
      }
}

    
    
    
    
    
   
 
    

