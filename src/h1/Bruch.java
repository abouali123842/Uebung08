package h1;

public class Bruch {
    private int zaehler;
    private int nenner;

    public Bruch(int zaehler, int nenner) {
        this.zaehler = zaehler;
        this.nenner = nenner;
    }

    
    private int ggT(int x, int y) {
        
        if (x < 0) x = -x;   
        if (y < 0) y = -y;

        while (y != 0) {
            int rest = x % y;
            x = y;
            y = rest;
        }
        return x;
    }

    
    public void shorten() {
        int ggt = ggT(zaehler, nenner);
        if (ggt != 0) {
            zaehler /= ggt;
            nenner /= ggt;
        }
    }

    
    public boolean hasSameValueAs(Bruch b) {
        Bruch b1 = new Bruch(this.zaehler, this.nenner);
        Bruch b2 = new Bruch(b.zaehler, b.nenner);

        b1.shorten();
        b2.shorten();

        return b1.zaehler == b2.zaehler && b1.nenner == b2.nenner;
    }

    
    
    public String toString() {
        return zaehler + "/" + nenner;
    }
}
