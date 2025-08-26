/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package figurasgeometricas;

// Clase Punto
class Punto {
    protected int x;
    protected int y;

    public Punto(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void imprimir() {
        System.out.println("x=" + x + " y=" + y);
    }
}

// Clase Linea
class Linea {
    private Punto p;

    public Linea(int x, int y) {
        this.p = new Punto(x, y);
    }

    public void imprimir() {
        System.out.print("Punto #1: ");
        p.imprimir();
    }
}

// Clase Circulo
class Circulo {
    private Punto esquina;
    private int radio;

    public Circulo(int x, int y, int radio) {
        this.esquina = new Punto(x, y);
        this.radio = radio;
    }

    public void imprimir() {
        System.out.print("Esquina: ");
        esquina.imprimir();
        System.out.println("Radio: " + radio);
    }
}

// Clase Rectangulo
class Rectangulo {
    private Punto esquina;
    private int lado1;
    private int lado2;

    public Rectangulo(int x, int y, int lado1, int lado2) {
        this.esquina = new Punto(x, y);
        this.lado1 = lado1;
        this.lado2 = lado2;
    }

    public void imprimir() {
        System.out.print("Esquina: ");
        esquina.imprimir();
        System.out.println("Lado #1: " + lado1 + "  Lado #2: " + lado2);
    }
}

// Clase Cuadrado
class Cuadrado {
    private Punto esquina;
    private int lado;

    public Cuadrado(int x, int y, int lado) {
        this.esquina = new Punto(x, y);
        this.lado = lado;
    }

    public void imprimir() {
        System.out.print("Esquina: ");
        esquina.imprimir();
        System.out.println("Lado: " + lado);
    }
}

// Clase Punto3D
class Punto3D extends Punto {
    private int z;

    public Punto3D(int x, int y, int z) {
        super(x, y);
        this.z = z;
    }

    @Override
    public void imprimir() {
        System.out.println("x=" + x + " y=" + y + " z=" + z);
    }
}

// Clase principal 
public class FigurasGeometricas {
    public static void main(String[] args) {
        Punto p = new Punto(2, 3);
        p.imprimir();

        Linea l = new Linea(5, 7);
        l.imprimir();

        Circulo c = new Circulo(1, 1, 10);
        c.imprimir();

        Rectangulo r = new Rectangulo(0, 0, 4, 6);
        r.imprimir();

        Cuadrado cu = new Cuadrado(3, 3, 5);
        cu.imprimir();

        Punto3D p3 = new Punto3D(2, 4, 6);
        p3.imprimir();
    }
}
