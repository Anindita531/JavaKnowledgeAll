
//Concepts used: double type, Math.PI, arithmetic

//You can also use Math.pow(radius, 2) instead of radius * radius
public class CircleArea {
    public static void main(String[] args) {
        double radius = 7.0;

        System.out.println("Radius  of circle: " + radius+" unit");
        double area = Math.PI * radius * radius;
        System.out.println("Area of circle: " + area+" Sq. unit");
    }
}
