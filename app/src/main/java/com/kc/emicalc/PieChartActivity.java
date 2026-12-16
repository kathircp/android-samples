package com.kc.emicalc;
import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;

import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.components.Legend;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;

import java.util.ArrayList;
import java.util.Calendar;

public class PieChartActivity extends Activity {

    EMICalc emiCalc = new EMICalc();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.piechart_layout);

        Bundle bun = getIntent().getExtras();
        if(bun!=null) {
            double loanAmt = bun.getFloat("P");
            double interestRate = bun.getFloat("I");
            double Term_Months = bun.getFloat("Y");
            double totalInterest = 0;
            // get Instance of Database Adapter
            ArrayList<DataModal> amortArr = emiCalc.Calc_Amortization(loanAmt,Term_Months,interestRate, 1, Calendar.MONTH, Calendar.YEAR);
            for (int month = 0; month < amortArr.size(); month++) {
                totalInterest +=  Float.parseFloat(amortArr.get(month).getInterest());
            }
            SetupPieChart(loanAmt, totalInterest);
        }
    }
    private void SetupPieChart(double principal, double totalInterest)
    {
        PieChart pieChart = findViewById(R.id.pieChart);

        ArrayList<PieEntry> entries = new ArrayList<>();
        entries.add(new PieEntry((float)principal, "Principal %"));
        entries.add(new PieEntry((float)totalInterest, "Interest %"));

        PieDataSet dataSet = new PieDataSet(entries, "Loan Breakdown");

        ArrayList<Integer> colors = new ArrayList<>();
        colors.add(Color.parseColor("#4CAF50")); // Principal - Green
        colors.add(Color.parseColor("#F44336")); // Interest - Red

        dataSet.setColors(colors);
        dataSet.setValueTextSize(14f);
        dataSet.setValueTextColor(Color.WHITE);

        PieData pieData = new PieData(dataSet);

        pieChart.setData(pieData);
        pieChart.setUsePercentValues(true);
        pieChart.getDescription().setEnabled(false);
        pieChart.setCenterText("Loan\nBreakdown");
        pieChart.setCenterTextSize(18f);
        pieChart.setDrawHoleEnabled(true);
        pieChart.setHoleRadius(55f);
        pieChart.animateY(1200);

        Legend legend = pieChart.getLegend();
        legend.setEnabled(true);
        legend.setTextSize(12f);

        pieChart.invalidate();
    }
}

