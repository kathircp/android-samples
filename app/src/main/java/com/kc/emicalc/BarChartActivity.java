package com.kc.emicalc;
import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter;

import java.util.ArrayList;
import java.util.Calendar;

public class BarChartActivity extends Activity {

    EMICalc emiCalc = new EMICalc();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.barchart_layout);

        Bundle bun = getIntent().getExtras();
        if(bun!=null) {
            double loanAmt = bun.getFloat("P");
            double interestRate = bun.getFloat("I");
            double Term_Months = bun.getFloat("Y");

            // get Instance of Database Adapter
            ArrayList<DataModal> amortArr = emiCalc.Calc_Amortization(loanAmt,Term_Months,interestRate, 1, Calendar.MONTH, Calendar.YEAR);
            SetupBarChart(amortArr);
        }
    }
    private void SetupBarChart(ArrayList<DataModal> amortArr){
        BarChart barChart = findViewById(R.id.barChart);
        String[] labels = new String[amortArr.size()];
        ArrayList<BarEntry> interestEntries = new ArrayList<>();
        ArrayList<BarEntry> principalEntries = new ArrayList<>();
        ArrayList<BarEntry> outstanding = new ArrayList<>();
        for (int month = 0; month < amortArr.size(); month++) {
            interestEntries.add(new BarEntry(month, Float.parseFloat(amortArr.get(month).getInterest())));
            principalEntries.add(new BarEntry(month, Float.parseFloat(amortArr.get(month).getPrincipal())));
            outstanding.add(new BarEntry(month, Float.parseFloat(amortArr.get(month).getBalance())));
            labels[month] = Integer.toString(month);
        }
        Log.d("Barchart: ", Integer.toString(amortArr.size()));
// Dataset 1 - Principal
//        ArrayList<BarEntry> principalEntries = new ArrayList<>();
//        principalEntries.add(new BarEntry(0, 500000));
//        principalEntries.add(new BarEntry(1, 400000));
//        principalEntries.add(new BarEntry(2, 300000));

        BarDataSet principalSet =
                new BarDataSet(principalEntries, "Principal");
        principalSet.setColor(Color.BLUE);

// Dataset 2 - Interest
//        ArrayList<BarEntry> interestEntries = new ArrayList<>();
//        interestEntries.add(new BarEntry(0, 186511));
//        interestEntries.add(new BarEntry(1, 150000));
//        interestEntries.add(new BarEntry(2, 100000));

        BarDataSet interestSet =
                new BarDataSet(interestEntries, "Interest");
        interestSet.setColor(Color.RED);

// Dataset 3 - Total Repayment
//        ArrayList<BarEntry> totalEntries = new ArrayList<>();
//        totalEntries.add(new BarEntry(0, 686511));
//        totalEntries.add(new BarEntry(1, 550000));
//        totalEntries.add(new BarEntry(2, 400000));
//
        BarDataSet totalSet =
                new BarDataSet(outstanding, "Outstanding");
        totalSet.setColor(Color.GREEN);

        BarData barData =
                new BarData(principalSet, interestSet, totalSet);

        float barWidth = 0.2f;
        float groupSpace = 0.2f;
        float barSpace = 0.03f;

        barData.setBarWidth(barWidth);

        barChart.setData(barData);

        barChart.getDescription().setEnabled(false);
        barChart.animateY(1000);

        XAxis xAxis = barChart.getXAxis();
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        xAxis.setGranularity(1f);

        //String[] labels = {"Principal", "Interest", "Outstanding"};

        xAxis.setValueFormatter(new IndexAxisValueFormatter(labels));

        barChart.getXAxis().setAxisMinimum(0);
        barChart.getXAxis().setAxisMaximum(
                0 + barChart.getBarData()
                        .getGroupWidth(groupSpace, barSpace) * labels.length);

        barChart.groupBars(0, groupSpace, barSpace);

        barChart.invalidate();
    }
    private void SetupLineChart(ArrayList<DataModal> amortArr)
    {

        Log.d("Test", Integer.toString(amortArr.size()));
        BarChart barChart = findViewById(R.id.barChart);

        // Dataset 1
        ArrayList<BarEntry> interestEntries = new ArrayList<>();
        ArrayList<BarEntry> principalEntries = new ArrayList<>();
        ArrayList<BarEntry> outstandingEntries = new ArrayList<>();
        for (int month = 0; month < amortArr.size(); month++) {
            interestEntries.add(new BarEntry(month+1, Float.parseFloat(amortArr.get(month).getInterest())));
            principalEntries.add(new BarEntry(month+1, Float.parseFloat(amortArr.get(month).getPrincipal())));
            outstandingEntries.add(new BarEntry(month+1, Float.parseFloat(amortArr.get(month).getBalance())));
        }

        BarDataSet set1 = new BarDataSet(interestEntries, "Interest");
        set1.setColor(Color.BLUE);

        BarDataSet set2 = new BarDataSet(principalEntries, "Principle");
        set2.setColor(Color.RED);

        BarDataSet set3 = new BarDataSet(outstandingEntries, "Outstanding");
        set3.setColor(Color.GREEN);

        // Combine datasets
        BarData barData = new BarData(set1, set2, set3);

        barChart.getAxisLeft().setAxisMinimum(0f);
        barChart.getAxisRight().setEnabled(false);

        barChart.getXAxis().setPosition(XAxis.XAxisPosition.BOTTOM);
        barChart.getDescription().setEnabled(false);
        barChart.getLegend().setEnabled(true);

        String[] labels = {"Interest", "Principal", "Outstanding"};
        barChart.invalidate();
    }
}

