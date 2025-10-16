/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package kalkulator;

/**
 *
 * @author User-30
 */
public class Kalkulator {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        penjumlahan jumlah = new penjumlahan(5,7);
        pengurangan kurang = new pengurangan(2,3);
        perkalian kali = new perkalian(2,8);
        pembagian bagi = new pembagian(100,5);
        kuadrat kuadrat = new kuadrat(2);
        akar akar = new akar(25);
        
    }
    
    private static class penjumlahan {
        public penjumlahan (int a, int b){
            System.out.print("Program penjumlahan= ");
            System.out.println(a + b);    
        }
        
    }
    
        private static class pengurangan {
        public pengurangan (int a, int b){
            System.out.print("Program pengurangan= ");
            System.out.println(a - b);    
        }
        
    }
        private static class perkalian {
        public perkalian (int a, int b){
            System.out.print("Program perkalian= ");
            System.out.println(a * b);    
        }
        
    }
        
        private static class pembagian {
        public pembagian (int a, int b){
            System.out.print("Program pembagian= ");
            System.out.println(a / b);    
        }
        
    }
        
        private static class kuadrat {
        public kuadrat (int a){
            System.out.print("Program kuadrat= ");
            System.out.println(a * a);
            
        }
        
    }
        
        private static class akar {
        public akar (int a){
            System.out.print("Program akar= ");
            double hasil = Math.sqrt(a);
            System.out.println(hasil);  
        }
        
    }
    
}
