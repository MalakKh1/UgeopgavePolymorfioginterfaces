package Del2;

import Del1.Playable;

import java.util.ArrayList;

public class PaintJob {

    String name;
    ArrayList<Shape>surfaces;
    ArrayList<Shape>deductions;

    public PaintJob(String name){
        this.name = name;
        this.surfaces = new ArrayList<Shape>();
        this.deductions = new ArrayList<Shape>();
    }
public void addSurface(Shape s){
    surfaces.add(s);
}
public void addDeduction(Shape s){
        deductions.add(s);
}
public double getTotalSurface(){
    double totalSurface = 0;
    for (Shape s : surfaces) {
        totalSurface = totalSurface + s.getArea();
    }
    return totalSurface;
}
    public double getTotalDeductions(){
        double totalDeduction = 0;
        for (Shape s : deductions) {
            totalDeduction = totalDeduction + s.getArea();
        }
        return totalDeduction;
    }

    public double getPaintableArea(){
        return getTotalSurface() - getTotalDeductions();
    }
       public void printSummary(){
           System.out.println("=== Malerberegner: " + name + " ===");
           System.out.println("Overflader:");
           for (Shape s : surfaces)
               System.out.println("  " + s + " = " + s.getArea() + " m²");
           System.out.println("Total: " + getTotalSurface() + " m²");
           System.out.println("Fradrag:");
           for (Shape s : deductions)
               System.out.println("  " + s + " = " + s.getArea() + " m²");
           System.out.println("Total: " + getTotalDeductions() + " m²");

           System.out.println("Skal males: " + getPaintableArea() + " m²");
       }
   }




