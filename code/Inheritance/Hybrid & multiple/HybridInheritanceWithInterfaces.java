package Inheritance.Hybrid;

interface Camera {
    void takePhoto();
}

interface Internet {
    void connectIntrnet();
}

class Divice {
    private String brand = "Samsung";
    protected int warranty = 2;

    Divice() {
        System.out.println("Divice constructor!");
    }

    public String getBrand() {
        return brand;
    }

    void diviceInfo() {
        System.out.println("Divice Information!");
    }
}

class Smartphone extends Divice implements Camera, Internet {
    Smartphone() {
        super();
        System.out.println("Smartphone constructor!");
    }

    @Override
    public void takePhoto() {
        System.out.println("Taking photo!");
    }

    @Override
    public void connectIntrnet() {
        System.out.println("Internet connected!");
    }

    void display() {
        System.out.println("Brand: " + getBrand());
        System.out.println("Warranty: " + warranty + " years");
        super.diviceInfo(); // or diviceInfo()
    }
}

class HybridInheritanceWithInterfaces {
    public static void main(String[] args) {
        Smartphone sm = new Smartphone();
        sm.display();
        sm.takePhoto();
        sm.connectIntrnet();
    }
}
