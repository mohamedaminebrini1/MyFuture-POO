import java.util.Scanner;
public class Tab{
    public static void main(String[]args){
        Scanner scanner = new Scanner(System.in);

        //creer tableau de 5 entiers

        int[] t=new int[5];
        t[0]=2;
        t[1]=0;
        t[2]=1;
        t[3]=3;
        t[4]=4;

        //affichage
        System.out.println("Affichage des elements du tableau");
        for(int i =0;i<5;i++){
            System.out.print(t[i]+" ");
        }

        System.out.println("\nLongeur de tableau est : 5 " );

        //changement du 2eme case de tableau en 2
        t[2]=2;
        System.out.println("Affichage des nouveaux elements du tableau");
        for(int i =0;i<5;i++){
            System.out.print(t[i]+" ");
        }

        //2eme tableau de 5 reels
        int[] t2 = new int[5];
        for(int i =0;i<5;i++){
            System.out.println("entrer la valeur t2["+i+"]");
            t2[i] = scanner.nextInt();
        }
        System.out.println("Affichage des elements du 2eme tableau");
        for(int i =0;i<5;i++){
            System.out.print(t2[i]+" ");
        }

        //somme de 1er tableau
        int x=0;
        System.out.println("\naffichae de somme de 1er tableau");
        for (int i = 0; i < 5; i++){
            x=x+t[i];
        }
        System.out.println(x);

        //somme des 2 tableaux
        System.out.println("Affichage de somme des deux tableaux");
        int[] t3 = new int[5];
        for(int i =0;i<5;i++){
            System.out.print((t3[i]=t[i]+t2[i])+" ");
        }
    }
}