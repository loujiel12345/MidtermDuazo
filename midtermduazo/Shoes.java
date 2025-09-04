/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package midtermduazo;

/**
 *
 * @author User
 */
public class Shoes {
    public String name;
    public String price;
    public int size;
    
    public Shoes (String name, String price, int size) {
     this.name = name;
     this.price = price;
     this.size = size;
    
      
}
public Shoes () {
        
}

 @Override
  public String toString (){
      String info =String.format("Name: %s \n"
           + "Price: %.2f \n"
           + "Size: %.2f \n", name ,price, size);
   return info;
   
    }

}
    
        
    


