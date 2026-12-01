public class Test {

    public static void main(String[] args) {
        Double[] myList = new Double[10];
        java.util.Scanner input = new java.util.Scanner(System.in);
        /* System.out.print("Enter " + myList.length + " values : ");
        
        for (int i = 0; i < myList.length; i++) {
            myList[i] = input.nextDouble();
        }
        
        System.out.println("You entered: ");
        for (int i = 0; i < myList.length; i++) {
            System.out.print(myList[i] + " ");
        } */

        //array fill
        int[][] matrix = new int [10][10];
        System.out.println("Enter"+matrix.length+" rows and "+matrix[0].length+" columns: ");
        for(int row =0;row<matrix.length ; row++){
            for(int column =0;column<matrix[row].length ; column++){
                matrix[row][column]=(int)(Math.random()*100);
            }
            
        }

        //total
        int total = 0;
        int t2=0;
        for(int row =0;row<matrix.length ; row++){
            for(int column =0;column<matrix[row].length ; column++){
                System.out.print(matrix[row][column]+" ");
                total +=matrix[row][column];
            }System.out.println();
        }
        System.out.println("Total :"+total);

        for(int row =0;row<matrix.length ; row++){
            t2=0;
            for(int column =0;column<matrix[row].length ; column++){
                t2+=matrix[row][column];
                System.out.println("Sum for culumn "+column+" is : "+t2);
            }}

        java.util.Date date= new java.util.Date();
        System.out.println(date.toString());
        
        // Close the scanner to prevent resource leaks
        input.close(); 
    }
}

// Note: Removed 'public' here so it can exist in the same file as 'Test'
class List2 {
    
    public static void main(String[] args) {
        double[] myList = new double[10];
        
        for (int i = 0; i < myList.length; i++) {
            myList[i] = Math.random() * 100;
        }
        
        double total = 0;
        
        // Completed the incomplete for loop to calculate the sum
        for (int i = 0; i < myList.length; i++) {
            total += myList[i];
        }
        
        System.out.println("\n\n--- List2 Results ---");
        System.out.println("Total sum of random numbers: " + total);
        System.out.println("Average: " + (total / myList.length));
    }
}