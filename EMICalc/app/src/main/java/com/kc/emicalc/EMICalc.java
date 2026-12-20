package com.kc.emicalc;

import java.util.ArrayList;

/**
 * Created by GEETIKA on 4/15/2018.
 */

public class EMICalc {
    private double calculateEMI(double loanAmt, double interestRate, double tenure)
    {
        if (interestRate != 0)
        {

            double interestRateForMonth = interestRate / 12; // (Monthly Rate of Interest in %)
            double interestRateForMonthFraction = interestRateForMonth / 100; // (Monthly Interest Rate expressed as a fraction)
            double emi = 1 / Math.pow((1 + interestRateForMonthFraction), tenure);
            double emiPerLakh = (loanAmt * interestRateForMonthFraction) / (1 - emi); // (EMI per lakh borrowed)
            emiPerLakh = roundDecimals(emiPerLakh, 2);
            return emiPerLakh;
        }
        else
        {
            double emi = loanAmt / tenure;
            double emiPerLakh = roundDecimals(emi, 2);
            return emiPerLakh;
        }
    }
    private double roundDecimals(double original_number, int decimals)
    {
        double result1 = original_number * Math.pow(10, decimals);
        double result2 = Math.round(result1);
        double result3 = result2 / Math.pow(10, decimals);


        return (result3);
    }
    public ArrayList<Double> Calc_Loan_EMI(double Principal_Amount, double Term_Months, double Intrest_Rate)
    {
        ArrayList<Double> arr = new ArrayList<Double>();
        Intrest_Rate = Intrest_Rate / 1200;
        double Years = Term_Months / 12;
        double Payable_Amount = Principal_Amount * Intrest_Rate / (1 - (Math.pow(1 / (1 + Intrest_Rate), Term_Months)));
        double Total_Amount = Payable_Amount * Term_Months;
        double Total_Interest = Total_Amount - Principal_Amount;
        double Yearly_Interest = Total_Interest / Years;
        double Interest_PA = Yearly_Interest / Principal_Amount * 100;
        double Interest_PM = (Yearly_Interest / Principal_Amount * 100) / 12;

        arr.add(roundDecimals(Payable_Amount,2));
        arr.add(roundDecimals(Total_Amount, 2));
        arr.add(roundDecimals(Interest_PA, 2));
        arr.add(roundDecimals(Interest_PM,2));
        arr.add(roundDecimals(Total_Interest,2));
        arr.add(roundDecimals(Yearly_Interest, 2));

        return arr;

    }


    public ArrayList<DataModal> Calc_Amortization(double loanAmt, double Term_Months, double interestRate, double Installment_Number, double monthValue, double yearValue)
    {
        double interestRateForMonth = interestRate / 12; // (Monthly Rate of Interest in %)
        double interestRateForMonthFraction = interestRateForMonth / 100; // (Monthly Interest Rate expressed as a fraction)
        double emi = calculateEMI(loanAmt, interestRate, Term_Months);


        double loanOustanding = loanAmt;
        double totalPayment = 0;
        double totalInterestPortion = 0;
        double totalPrincipal = 0;
        String installmentDate = "";
        double interestPortion = 0, principal = 0;


        ArrayList<DataModal> listamort = new ArrayList<DataModal>();
        double month = 0, year = 0;


        if (Installment_Number > Term_Months || Installment_Number == 0)
        {
            //The Installment must be less than or equal to the Tenure
        }
        else
        {
            for (int i = 1; i <= Term_Months; i++)
            {
                DataModal obj = new DataModal();
                if (monthValue != 0)
                {
                    month = monthValue + i - 1;
                }
                else
                {
                    month = month + 1;
                }


                if (month > 12)
                {
                    year = yearValue + 1;
                    yearValue = year;
                    monthValue = 0;
                    month = monthValue + 1;
                }
                else
                {
                    year = yearValue;
                }


                if (month < 10)
                {
                    installmentDate = "0" + month + "/" + year;
                }
                else
                {
                    installmentDate = month + "/" + year;
                }


                if (loanOustanding == loanAmt)
                {
                    loanOustanding = loanAmt;
                    /*obj.INSTALLMENTNO = Integer.toString(i);
                    obj.INSTALLMENTDATE = installmentDate;
                    obj.OPENINGBALANCE = Double.toString(loanOustanding);
                    obj.EMI = Double.toString(emi);
                    */
                    obj.setMonth(Integer.toString(i));

                    totalPayment = totalPayment + emi;
                    interestPortion = loanOustanding * interestRateForMonthFraction;
                    interestPortion = roundDecimals(interestPortion, 0);
                }
                else
                {
                    obj.setMonth(Integer.toString(i));
                    /*obj.INSTALLMENTNO = Integer.toString(i);
                    obj.INSTALLMENTDATE = installmentDate;
                    obj.OPENINGBALANCE =Double.toString(loanOustanding);
                    obj.EMI = Double.toString(emi);*/


                    totalPayment = totalPayment + emi;
                    interestPortion = loanOustanding * interestRateForMonthFraction;
                    interestPortion = roundDecimals(interestPortion, 0);
                }


                loanOustanding = loanOustanding + interestPortion - emi;
                loanOustanding = roundDecimals(loanOustanding, 0);


                //obj.LOANOUTSTANDING = Double.toString(loanOustanding);
                obj.setBalance(Double.toString(loanOustanding));
                //obj.INTEREST = Double.toString(interestPortion);
                obj.setInterest(Double.toString(interestPortion));

                totalInterestPortion = totalInterestPortion + interestPortion;
                principal = roundDecimals(emi - interestPortion, 0);


                //obj.PRINCIPAL = Double.toString(principal);
                obj.setPrincipal(Double.toString(principal));
                totalPrincipal = totalPrincipal + principal;

                listamort.add(obj);
            }
        }
        return listamort;
    }
    public String pw(int n,String ch) {
        String one[]={" "," One"," Two"," Three"," Four"," Five"," " +
                "Six"," Seven"," Eight"," Nine"," Ten"," Eleven"," Twelve"," " +
                "Thirteen"," Fourteen","Fifteen"," Sixteen"," Seventeen"," Eighteen"," Nineteen"};

        String ten[]={" "," "," Twenty"," Thirty"," Forty"," Fifty"," Sixty","Seventy"," Eighty"," Ninety"};
        if(n>19) {
            return (ten[n/10]+" "+one[n%10] + ch);
        }
        else {
            if(n>0) {
                return (one[n] + ch);
            }
            else
                return (one[n]);
        }
    }
}


