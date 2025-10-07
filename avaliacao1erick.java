

import java.util.Scanner;

public class avaliacao1erick {
    public avaliacao1erick() {
    }


    public static void main(String[] args) {
        Scanner Sc = new Scanner(System.in);
        System.out.print("digite as 8 notas dos alunos");
        System.out.print("digite a 1 nota");
        double n1 = Sc.nextDouble();
        System.out.print("digite a 2 nota");
        double n2 = Sc.nextDouble();
        System.out.print("digite a 3 nota");
        double n3 = Sc.nextDouble();
        System.out.print("digite a 4 nota");
        double n4 = Sc.nextDouble();
        System.out.print("digite a 5 nota");
        double n5 = Sc.nextDouble();
        System.out.print("digite a 6 nota");
        double n6 = Sc.nextDouble();
        System.out.print("digite a 7 nota");
        double n7 = Sc.nextDouble();
        System.out.print("digite a 8 nota");
        double n8 = Sc.nextDouble();
        double b1 = (n1 + n2) / (double) 2.0F;
        double b2 = (n3 + n4) / (double) 2.0F;
        double b3 = (n5 + n6) / (double) 2.0F;
        double b4 = (n7 + n8) / (double) 2.0F;
        double semestre1 = (b1 + b2) / (double) 2.0F;
        double semestre2 = (b3 + b4) / (double) 2.0F;
        double mediafinal = (semestre1 + semestre2) / (double) 2.0F;
        System.out.print("\n1 bimestre:" + b1);
        System.out.print("\n2 bimestre:" + b2);
        System.out.print("1 semestre:" + semestre1);
        System.out.print("---------------------");
        System.out.print("3bimestre:" + b3);
        System.out.print("4bimestre:" + b4);
        System.out.print("2semestre:" + semestre2);
        System.out.print("---------------------");
        System.out.print("media final:" + mediafinal);
        Sc.close();
    }
}







































