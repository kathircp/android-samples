package com.kc.emicalc;

import android.app.Activity;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.ListView;

import java.util.ArrayList;
import java.util.Calendar;

/**
 * Created by ckathira on 4/16/2018.
 */
public class AmortizationList extends Activity {

    ListView lstview;
    EMICalc emiCalc = new EMICalc();
    CustomAdp lstviewadp;
    ArrayList<DataModal> str12=new ArrayList<DataModal>();
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.display_layout);

        Bundle bun = getIntent().getExtras();
        if(bun!=null)
        {
            double loanAmt = bun.getFloat("P");
            double interestRate = bun.getFloat("I");
            double Term_Months = bun.getFloat("Y");
            // get Instance of Database Adapter
            ArrayList<DataModal> amortArr = emiCalc.Calc_Amortization(loanAmt,Term_Months,interestRate, 1, Calendar.MONTH, Calendar.YEAR);
            lstview=(ListView) findViewById(R.id.listView1);
            // Inflate header view
            ViewGroup headerView = (ViewGroup)getLayoutInflater().inflate(R.layout.header, lstview,false);
            // Add header view to the ListView
            lstview.addHeaderView(headerView);

            lstviewadp = new CustomAdp(AmortizationList.this, amortArr, getApplicationContext());
            lstview.setAdapter(lstviewadp);
        }

    }
}
