package Supervision2;

public class Point3D implements Comparable<Point3D> {
    private int x;
    private int y;
    private int z;

    public int getX() {return this.x;}
    public int getY() {return this.y;}
    public int getZ() {return this.z;}

    public void setX(int x) {this.x = x;}
    public void setY(int y) {this.y = y;}
    public void setZ(int z) {this.z = z;}


    // James: Yes. Good.
    public int compareTo(Point3D p) {
        int c = Integer.compare(this.z,p.z);
        if (c != 0) return c;
        c = Integer.compare(this.y, p.y);
        if (c != 0) return c;
        return Integer.compare(this.x, p.x);
    }
}
