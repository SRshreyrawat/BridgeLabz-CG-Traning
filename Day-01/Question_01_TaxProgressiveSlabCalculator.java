
/*

Annual Personal annualTaxableIncome Tax Progressive Slab Calculator
Scenario
At Summit Advisory, tax consultant Priya prepares quick annual tax estimates for salaried clients. Under a four-band progressive schedule, annualTaxableIncome up to Rs 300000 is tax-free (0%), annualTaxableIncome between Rs 300001 and Rs 700000 pays 5%, annualTaxableIncome between Rs 700001 and Rs 1200000 pays 10%, and every Rupee above Rs 1200000 pays 15%. A 4% health-and-education cess applies on top of the calculated base tax.
Compute the exact base tax, 4% cess, total annual tax, and net take-home annualTaxableIncome for a client earning Rs 1400000.00.
Progressive Bands: 0-3L @ 0%, 3L-7L @ 5%, 7L-12L @ 10%, >12L @ 15%.
Cess: Add 4% cess on the computed base tax.
Report: Print base tax, cess, total tax, and net take-home annualTaxableIncome.
Problem Requirement
Calculate progressive annualTaxableIncome tax across four slabs, add 4% cess, and report net annual take-home pay.
Sample Input
Annual Taxable annualTaxableIncome: Rs 1400000.00
Sample Output
Base Tax       : Rs 100000.00 Cess (4%)      : Rs 4000.00 Total Tax      : Rs 104000.00 Net Take-Home  : Rs 1296000.00
 */
import java.util.*;

public class Question_01_TaxProgressiveSlabCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double annualTaxableIncome = sc.nextDouble();
        
        double baseTax = 0.0;
        if (annualTaxableIncome <= 300000) {
            baseTax = 0.0;
        } else if (annualTaxableIncome <= 700000) {
            baseTax = (annualTaxableIncome - 300000) * 0.05;
        } else if (annualTaxableIncome <= 1200000) {
            baseTax = (400000 * 0.05)
                    + (annualTaxableIncome - 700000) * 0.10;
        } else {
            baseTax = (400000 * 0.05)
                    + (500000 * 0.10)
                    + (annualTaxableIncome - 1200000) * 0.15;
        }
        double cess = baseTax*0.04;
        double totalTax = baseTax+cess;
        double netTakeHome = annualTaxableIncome- totalTax;

        System.out.println("Base Tax :" + baseTax);
        System.out.println("cess: "+ cess);
        System.out.println("Total Tax : " + totalTax);
        System.out.println("Net Take-Home :" + netTakeHome);


    }
}