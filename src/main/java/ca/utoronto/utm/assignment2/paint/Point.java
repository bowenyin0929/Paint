package ca.utoronto.utm.assignment2.paint;

public class Point {
        double x, y; // Available to our package
        Point(double x, double y){
                this.x=x; this.y=y;
        }

        @Override
        public boolean equals(Object o){
            Point otherPoint = (Point)o;
            if(this.x == otherPoint.x && this.y == otherPoint.y){
                return true;}
            return false;
        }
}
