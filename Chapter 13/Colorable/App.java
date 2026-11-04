public class App {
    public static void main(String[] args) throws Exception {
        GeometricObject[] objects = new GeometricObject[5];
        for (GeometricObject object : objects) {
            object = new Triangle();
            System.out.print(object.getArea() + " ");
            if(object instanceof Colorable){
                ((Colorable)object).howToColor();
                System.out.println();
            }
        }
    }
}
