/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Logic;


import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author sumit
 */
public class Listener2 {
    public static int count=0;
     public static void main(String[] args) throws IOException {
    	
        ServerSocket listener = new ServerSocket(9091);
        try{
            while(true){
                Socket socket = listener.accept();
                socket.setKeepAlive(true);
                
                
        
                  BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                  String data=in.readLine();
                  System.out.println("Client response: " + data);
                    
   
                  
                  
                    
                    
                    
                 
                    BufferedWriter out = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
                    if(!data.equals(""))
                    {
                    File file = new File("V:/hydro_plant_py/hydro/hydro.txt"); 
                    FileOutputStream fout=new FileOutputStream(file);
                    fout.write(data.getBytes());
                    fout.close();
                    String a[]=data.split("#");
                    if(data.endsWith("#"))
                    {
                        System.out.println("...");
                    data=data+"7";
                        System.out.println(data);
                    a=data.split("#");
                    }
                    data=data.replace("#", "\n");
                    File file1 = new File("V:/hydro_plant_py/hydro/Hydro_Test/input.txt"); 
                    FileOutputStream fout1=new FileOutputStream(file1);
                    fout1.write(data.getBytes());
                    fout1.close();
                    String pump1="",light="",msg="",inst="";
                    boolean flag=false;
                    
                    if(Double.parseDouble(a[3])<6.2)
                    {
                    
                        System.out.println("Acidic Water");
                        pump1="1";
                        inst="1";
                        msg="Acidic Water";
                          flag=true;
                    }
                    
                    if(Double.parseDouble(a[3])>7.2){
                       System.out.println("Alkaline Water");
                       pump1="1";
                       inst="1";
                        msg="Alkaline Water";
                          flag=true;
                     }
                    if(Double.parseDouble(a[0])<20 && flag==false)
                     {
                         System.out.println("Abnormal Temerature");
                          msg="Abnormal Temerature";
                          light="5";
                          inst="5";
                          flag=true;
                     }
                      if(Double.parseDouble(a[1])<55 && flag==false)
                     {
                         System.out.println("Abnormal Humidity");
                         light="5";
                         inst="5";
                          msg="Abnormal Humidity";
                            flag=true;
                     }
                    
                      if(Double.parseDouble(a[0])>=20 && Double.parseDouble(a[0])<=35 )
                     {
                         System.out.println("Normal Temerature");
                         
                     }
                     
                       if(Double.parseDouble(a[1])>55 && Double.parseDouble(a[1])<75)
                     {
                         System.out.println("Normal Humidity");
                         
                     }
                     
                        if(Double.parseDouble(a[3])<5.8)
                    {
                    
                        System.out.println("Normal Water");
                       
                    }
                     if(Double.parseDouble(a[2])>8)
                     {
                         System.out.println("Less Water");
                          light="3";
                         inst="3";
                          msg="Fresh Water In";
                            flag=true;
                         
                     }
                     else{
                     System.out.println("Normal Water Level ");
                     }
                     
                     if(flag==false)
                     {
                     
                         if(count==0)
                         {
                          inst="2";
                          msg="All OK";
                          count++;
                         }
                         else if(count==1)
                         {
                          inst="4";
                          msg="All OK";
                          count++;
                         }
                         else  if(count==2)
                         {
                         inst="6";
                          msg="All OK";
                          count=0;
                         }
                         
                     }
                     
                   // out.flush();
                   
                    File f2=new File("V:/hydro_plant_py/hydro/output.txt");
                    BufferedReader br2 = new BufferedReader(new FileReader(f2)); 
                    String ins2="";
                    String st2; 
                    while ((st2 = br2.readLine()) != null) {
                    //System.out.println("checking mode "+st2); 
                    ins2=st2;
                    }
                    
                        System.out.println("Sending "+inst+"#"+msg);
                    
                  out.write(inst+"#"+msg);
               
                    out.flush();
                    
                    }
            }
        }catch (Exception ex) {
                        Logger.getLogger(Listener.class.getName()).log(Level.SEVERE, null, ex);
                    } 
                finally {
            
          }
     }
}
