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
        //ArrayList<BarEntry> outstanding = new ArrayList<>();
        for (int month = 0; month < amortArr.size(); month++) {
            interestEntries.add(new BarEntry(month, Float.parseFloat(amortArr.get(month).getInterest())));
            principalEntries.add(new BarEntry(month, Float.parseFloat(amortArr.get(month).getPrincipal())));
//            outstanding.add(new BarEntry(month, Float.parseFloat(amortArr.get(month).getBalance())));
            labels[month] = Integer.toString(month);
        }
        Log.d("Barchart: ", Integer.toString(amortArr.size()));

        BarDataSet principalSet =
                new BarDataSet(principalEntries, "Principal");
        principalSet.setColor(Color.BLUE);

        BarDataSet interestSet =
                new BarDataSet(interestEntries, "Interest");
        interestSet.setColor(Color.RED);

        BarData barData =
                new BarData(principalSet, interestSet);

        float barWidth = 0.2f;
        float groupSpace = 0.2f;
        float barSpace = 0.03f;

        barData.setBarWidth(barWidth);

        barChart.setData(barData);

        // 2. Enable touch dragging (horizontal scrolling)
        barChart.setDragEnabled(true);
        barChart.setScaleXEnabled(true); // Optional: allows horizontal pinch-zoom
        barChart.setScaleYEnabled(false); // Locks vertical zoom so bars stay aligned
        barChart.setVisibleXRangeMaximum(6f);
        barChart.moveViewToX(0f);

        barChart.getDescription().setEnabled(false);
        barChart.animateY(1000);

        XAxis xAxis = barChart.getXAxis();
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        xAxis.setGranularity(1f);

        xAxis.setValueFormatter(new IndexAxisValueFormatter(labels));

        barChart.getXAxis().setAxisMinimum(0);
        barChart.getXAxis().setAxisMaximum(
                0 + barChart.getBarData()
                        .getGroupWidth(groupSpace, barSpace) * labels.length);

        barChart.groupBars(0, groupSpace, barSpace);

        barChart.invalidate();
    }
}

