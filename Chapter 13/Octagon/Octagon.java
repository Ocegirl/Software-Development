public class Octagon extends GeometricObject implements Cloneable, Comparable<Octagon>{
    private double sideLength = 1;

    public Octagon(){
    }

    public double getArea() {
        return (2 + (4/Math.sqrt(2)))* sideLength * sideLength;
    }

    public double getPerimeter(){
        return sideLength*8;
    }

    public int compareTo(Octagon o){
        if (getArea() > o.getArea()){
            return 1;
        }
        else if(getArea() < o.getArea()){
            return -1;
        }
        else{
            return 0;
        }
    }

    public Object clone(){
        try{
            return super.clone();
        }
        catch(CloneNotSupportedException ex){
            return null;
        }
    }
}
