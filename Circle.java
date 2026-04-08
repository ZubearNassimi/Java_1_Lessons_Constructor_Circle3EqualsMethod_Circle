package Lessons.Constructor.Circle3EqualsMethod;

public class Circle
{
    private double radius ;

    public Circle(double r)
    {
        radius = r;
    }
    public Circle()
    {
        radius  =1;
    }

    public void setRadius(double r)
    {
        radius  = r;
    }
    public double getRadius()
    {
        return radius;
    }

    public double computeArea()
    {
        return Math.PI * Math.pow(radius, 2);
    }
    public double computeDiameter()
    {
        return 2*radius;
    }
    public double computePerimeter()
    {
        return 2*Math.PI * radius;
    }
    public String toString()
    {
        return ("Radius: " + radius);
    }
}
