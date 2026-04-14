/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package rectangle;

/**
 *
 * @author Reabe
 */
    class Rectangle {
        private double length;
        private double width;
        
    public double getLength(){
        return length;
    }
    public void setLength(double length){
        this.length = length;
    }
    public double getWidth(){
        return width;
    }
    public void setWidth(double Width){
        this.width = Width;
    }
    
    public static void main(String[] args){
        
        Rectangle rect = new Rectangle();
        
        rect.setLength(10.5);
        rect.setWidth(5.2);
        
        System.out.println("Length: " + rect.getLength());
        System.out.println("Width: " + rect.getWidth());
    }
}
