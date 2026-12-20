package com.kc.emicalc;
import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;

import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.github.mikephil.charting.interfaces.datasets.ILineDataSet;

import java.util.ArrayList;
import java.util.Calendar;

import kotlin.text.HexExtensionsKt;

public class ChartActivity extends Activity {

    EMICalc emiCalc = new EMICalc();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.chart_layout);

        Bundle bun = getIntent().getExtras();
        if(bun!=null) {
            double loanAmt = bun.getFloat("P");
            double interestRate = bun.getFloat("I");
            double Term_Months = bun.getFloat("Y");

            // get Instance of Database Adapter
            ArrayList<DataModal> amortArr = emiCalc.Calc_Amortization(loanAmt,Term_Months,interestRate, 1, Calendar.MONTH, Calendar.YEAR);
            SetupLineChart(amortArr);
        }
    }
    private void SetupLineChart(ArrayList<DataModal> amortArr)
    {

        Log.d("Test", Integer.toString(amortArr.size()));
        LineChart lineChart = findViewById(R.id.lineChart);

        // Dataset 1
        ArrayList<Entry> interestEntries = new ArrayList<>();
        ArrayList<Entry> principalEntries = new ArrayList<>();
        ArrayList<Entry> totalEntries = new ArrayList<>();
        for (int month = 0; month < amortArr.size(); month++) {
            interestEntries.add(new Entry(month+1, Float.parseFloat(amortArr.get(month).getInterest())));
            principalEntries.add(new Entry(month+1, Float.parseFloat(amortArr.get(month).getPrincipal())));
//            float total =  Float.parseFloat(amortArr.get(month).getInterest()) + Float.parseFloat(amortArr.get(month).getPrincipal());
//            totalEntries.add(new Entry(month+1, total));
        }

        LineDataSet set1 = new LineDataSet(interestEntries, "Interest");
        set1.setColor(Color.BLUE);
        set1.setCircleColor(Color.BLUE);

        LineDataSet set2 = new LineDataSet(principalEntries, "Principle");
        set2.setColor(Color.RED);
        set2.setCircleColor(Color.RED);

//        LineDataSet set3 = new LineDataSet(totalEntries, "Total Amount");
//        set3.setColor(Color.GREEN);
//        set3.setCircleColor(Color.GREEN);

        // Combine datasets
        LineData lineData = new LineData(set1, set2);

        lineChart.setData(lineData);
        lineChart.getDescription().setEnabled(false);
        lineChart.getDescription().setText("Monthly Amortization Breakdown");
        lineChart.animateX(1000);
        lineChart.invalidate();
    }
}

