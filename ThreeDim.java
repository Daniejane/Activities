public class ThreeDim {
    public static void main(String[] args) {
        int threeD[][][] = {{{10, 20,},
                            {30, 40,}},
                           {
                            {50,60},
                            {70,80}
                           }
                         };
    for (int layer=0; layer<threeD.length; layer++) {
        System.out.println("Layer: " + (layer+1) + ":");
{
    for (int row=0; row<threeD[layer].length; row++)
        {
    for (int col=0; col<threeD[layer][row].length; col++)
        {
    System.out.print(threeD[layer][row][col]+ " ");
    }
    System.out.println();
   
}
}
    }
}
}
 
