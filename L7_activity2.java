class Shape{
    public double getArea(){
        return 0;
    }
}
class Triangle extends Shape{
    private double base;
    private double height;
    public Triangle(double base, double height){
        this.base = base;
        this.height = height;
    }
}
class Square extends Shape{
    private double side;
    public Square(double side){
        this.side = side;
    }
    public double getArea(){
        return side * side;
    }
}
class L7_activity2{
    public static void main(String[] args) {
        Shape[] shape = new Shape[2];
        shape[0] = new Square(5);
        shape[1] = new Triangle(10,16);
        System.out.println("Area of the Sqaure:" + shape[0].getArea());
        System.out.println("Area of the Triangle:" + shape[1].getArea());
    }
}
