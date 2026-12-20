package com.kc.emicalc;

/**
 * Created by ckathira on 4/16/2018.
 */
public class DataModal {

    private String month;
    //String installmentdate;
    //String openingbalance;
    //String emi;
    private String principal;
    private String interest;
    private String balance;

    public DataModal()
    {
        this.month = "";
        this.principal = "";
        this.interest = "";
        this.balance = "";
    }
    public DataModal(String month, String principal, String interest, String balance) {
        this.month = month;
        this.principal = principal;
        this.interest = interest;
        this.balance = balance;
    }

    public void setMonth(String month) {
        this.month = month;
    }

    public void setPrincipal(String principal) {
        this.principal = principal;
    }

    public void setInterest(String interest) {
        this.interest = interest;
    }

    public void setBalance(String balance) {
        this.balance = balance;
    }
    public String getMonth() {
        return month;
    }

    public String getPrincipal() {
        return principal;
    }

    public String getInterest() {
        return interest;
    }
    public String getBalance() {
        return balance;
    }
}
