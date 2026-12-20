package com.kc.emicalc;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;

import android.text.TextUtils;

import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;


import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    final EMICalc emiCalc = new EMICalc();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        View rootView = findViewById(R.id.main);

        final int left = rootView.getPaddingLeft();
        final int top = rootView.getPaddingTop();
        final int right = rootView.getPaddingRight();
        final int bottom = rootView.getPaddingBottom();

        ViewCompat.setOnApplyWindowInsetsListener(rootView,
                (view, windowInsets) -> {

            Insets insets = windowInsets.getInsets(
                    WindowInsetsCompat.Type.systemBars()
            );
            view.setPadding(
                    left + insets.left,
                    top + insets.top,
                    right + insets.right,
                    bottom + insets.bottom
            );
            return windowInsets;
        });

        final TextView loanDisp = (TextView) findViewById(R.id.loanamt);
        final EditText Principal = (EditText) findViewById(R.id.principal);
        final EditText Interest = (EditText) findViewById(R.id.interest);
        final EditText NoOfYear = (EditText) findViewById(R.id.years);

        final TextView emi = (TextView) findViewById(R.id.emi);
        final TextView amt_int_total = (TextView) findViewById(R.id.amt_int_total);
        //final TextView amt_int_month = (TextView) findViewById(R.id.amt_int_month);
        final TextView startDateView = (TextView) findViewById(R.id.start_date);
        final TextView interest_total = (TextView) findViewById(R.id.interest_total);
        final TextView endDateView = (TextView) findViewById(R.id.end_date);


        Principal.setOnFocusChangeListener((v, hasFocus) -> {
            if (!hasFocus) {
                // EditText just lost focus
                String inputPrincipal = Principal.getText().toString();
                Log.d("Principal", inputPrincipal);
                String loanTempStr = Utils.convertAmount(inputPrincipal);
                Log.d("loan amount", loanTempStr);
                String dispText = "";
                double principalValue = Double.parseDouble(loanTempStr); // 100000.5

                dispText += Utils.formatToIndianUnits(principalValue);
                loanDisp.setText("Loan Amount Rs:" + dispText);

                Principal.setText(loanTempStr, TextView.BufferType.NORMAL);
            }
        });
        NoOfYear.setOnFocusChangeListener((v, hasFocus) -> {
            if (!hasFocus) {
                // EditText just lost focus
                String inputNoOfYears = NoOfYear.getText().toString();
                Log.d("No of Years", inputNoOfYears);
                String loanTempStr = Utils.convertAmount(inputNoOfYears);
                Log.d("No of Years", loanTempStr);
                NoOfYear.setText(loanTempStr, TextView.BufferType.NORMAL);
            }
        });


        LinearLayout calculateButton = findViewById(R.id.btn_calculate2);
        calculateButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String st1 = Principal.getText().toString();
                String st2 = Interest.getText().toString();
                String st3 = NoOfYear.getText().toString();

                if (TextUtils.isEmpty(st1)) {
                    Principal.setError("Enter Prncipal Amount");
                    Principal.requestFocus();
                    return;
                }

                if (TextUtils.isEmpty(st2)) {
                    Interest.setError("Enter Interest Rate");
                    Interest.requestFocus();
                    return;
                }

                if (TextUtils.isEmpty(st3)) {
                    NoOfYear.setError("Enter no of months");
                    NoOfYear.requestFocus();
                    return;
                }

                float p = Float.parseFloat(st1);
                float i = Float.parseFloat(st2);
                float y = Float.parseFloat(st3);

                long noOfMonths = Long.parseLong(st3);

                // 1. Start date: 1st day of next month
                LocalDate startDate = null;
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                    startDate = LocalDate.now().plusMonths(1).withDayOfMonth(1);
                    LocalDate endDate = startDate.plusMonths(noOfMonths).minusDays(1);
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMM yyyy");
                    startDateView.setText(startDate.format(formatter));
                    endDateView.setText(endDate.format(formatter));
                }

                ArrayList<Double> arrDbl = emiCalc.Calc_Loan_EMI(p, y, i);
                emi.setText(String.valueOf(arrDbl.get(0).toString()));
                amt_int_total.setText(String.valueOf(arrDbl.get(1).toString()));
                //amt_int_month.setText(String.valueOf(arrDbl.get(2).toString()));
                interest_total.setText(String.valueOf(arrDbl.get(4).toString()));
            }
        });

        LinearLayout scheduleButton = findViewById(R.id.btn_amzt);
        scheduleButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    final EditText P = (EditText) findViewById(R.id.principal);
                    final EditText I = (EditText) findViewById(R.id.interest);
                    final EditText Y = (EditText) findViewById(R.id.years);
                    String strP = P.getText().toString();
                    String strI = I.getText().toString();
                    String strY = Y.getText().toString();
                    if (TextUtils.isEmpty(strP)) {
                        P.setError("Enter Prncipal Amount");
                        P.requestFocus();
                        return;
                    }

                    if (TextUtils.isEmpty(strI)) {
                        I.setError("Enter Interest Rate");
                        I.requestFocus();
                        return;
                    }

                    if (TextUtils.isEmpty(strY)) {
                        Y.setError("Enter no of months");
                        Y.requestFocus();
                        return;
                    }
                    ArrayList<Double> arrDbl = emiCalc.Calc_Loan_EMI(Float.parseFloat(strP), Float.parseFloat(strY), Float.parseFloat(strI));

                    Intent intent = new Intent(MainActivity.this, AmortizationList.class);
                    intent.putExtra("P", Float.parseFloat(strP));
                    intent.putExtra("I", Float.parseFloat(strI));
                    intent.putExtra("Y", Float.parseFloat(strY));
                    startActivity(intent);
                } catch (Exception ex) {
                    Log.e("Error", ex.getMessage());
                }
            }
        });

        LinearLayout resetButton = findViewById(R.id.btn_clear);
        resetButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    EditText P = (EditText) findViewById(R.id.principal);
                    EditText I = (EditText) findViewById(R.id.interest);
                    EditText Y = (EditText) findViewById(R.id.years);
                    P.setText("");
                    I.setText("");
                    Y.setText("");

                    final TextView emi = (TextView) findViewById(R.id.emi);
                    final TextView total = (TextView) findViewById(R.id.amt_int_total);
                    final TextView interest = (TextView) findViewById(R.id.interest_total);
                    //final TextView monthAmt = (TextView) findViewById(R.id.amt_int_month);
                    final TextView startDate = (TextView) findViewById(R.id.start_date);
                    final TextView endDate = (TextView) findViewById(R.id.end_date);
                    emi.setText("");
                    total.setText("");
                    interest.setText("");
                    //monthAmt.setText("");
                    startDate.setText("");
                    endDate.setText("");
                } catch (Exception ex) {
                    Log.e("Error", ex.getMessage());
                }
            }
        });
        LinearLayout chartButton = findViewById(R.id.btn_chart);
        chartButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    final EditText P = findViewById(R.id.principal);
                    final EditText I = (EditText) findViewById(R.id.interest);
                    final EditText Y = (EditText) findViewById(R.id.years);
                    String strP = P.getText().toString();
                    String strI = I.getText().toString();
                    String strY = Y.getText().toString();

                    if (TextUtils.isEmpty(strP)) {
                        P.setError("Enter Prncipal Amount");
                        P.requestFocus();
                        return;
                    }

                    if (TextUtils.isEmpty(strI)) {
                        I.setError("Enter Interest Rate");
                        I.requestFocus();
                        return;
                    }

                    if (TextUtils.isEmpty(strY)) {
                        Y.setError("Enter no of months");
                        Y.requestFocus();
                        return;
                    }

                    ArrayList<Double> arrDbl = emiCalc.Calc_Loan_EMI(Float.parseFloat(strP), Float.parseFloat(strY), Float.parseFloat(strI));

                    Intent intent = new Intent(MainActivity.this, ChartActivity.class);
                    intent.putExtra("P", Float.parseFloat(strP));
                    intent.putExtra("I", Float.parseFloat(strI));
                    intent.putExtra("Y", Float.parseFloat(strY));
                    startActivity(intent);
                } catch (Exception ex) {
                    Log.e("Error", ex.getMessage());
                }
            }
        });
        LinearLayout barChartButton = findViewById(R.id.btn_barchart);
        barChartButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    final EditText P = findViewById(R.id.principal);
                    final EditText I = (EditText) findViewById(R.id.interest);
                    final EditText Y = (EditText) findViewById(R.id.years);
                    String strP = P.getText().toString();
                    String strI = I.getText().toString();
                    String strY = Y.getText().toString();

                    if (TextUtils.isEmpty(strP)) {
                        P.setError("Enter Prncipal Amount");
                        P.requestFocus();
                        return;
                    }

                    if (TextUtils.isEmpty(strI)) {
                        I.setError("Enter Interest Rate");
                        I.requestFocus();
                        return;
                    }

                    if (TextUtils.isEmpty(strY)) {
                        Y.setError("Enter no of months");
                        Y.requestFocus();
                        return;
                    }

                    ArrayList<Double> arrDbl = emiCalc.Calc_Loan_EMI(Float.parseFloat(strP), Float.parseFloat(strY), Float.parseFloat(strI));

                    Intent intent = new Intent(MainActivity.this, BarChartActivity.class);
                    intent.putExtra("P", Float.parseFloat(strP));
                    intent.putExtra("I", Float.parseFloat(strI));
                    intent.putExtra("Y", Float.parseFloat(strY));
                    startActivity(intent);
                } catch (Exception ex) {
                    Log.e("Error", ex.getMessage());
                }
            }
        });
        LinearLayout pieChartButton = findViewById(R.id.btn_piechart);
        pieChartButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    final EditText P = findViewById(R.id.principal);
                    final EditText I = (EditText) findViewById(R.id.interest);
                    final EditText Y = (EditText) findViewById(R.id.years);
                    String strP = P.getText().toString();
                    String strI = I.getText().toString();
                    String strY = Y.getText().toString();

                    if (TextUtils.isEmpty(strP)) {
                        P.setError("Enter Prncipal Amount");
                        P.requestFocus();
                        return;
                    }

                    if (TextUtils.isEmpty(strI)) {
                        I.setError("Enter Interest Rate");
                        I.requestFocus();
                        return;
                    }

                    if (TextUtils.isEmpty(strY)) {
                        Y.setError("Enter no of months");
                        Y.requestFocus();
                        return;
                    }

                    ArrayList<Double> arrDbl = emiCalc.Calc_Loan_EMI(Float.parseFloat(strP), Float.parseFloat(strY), Float.parseFloat(strI));

                    Intent intent = new Intent(MainActivity.this, PieChartActivity.class);
                    intent.putExtra("P", Float.parseFloat(strP));
                    intent.putExtra("I", Float.parseFloat(strI));
                    intent.putExtra("Y", Float.parseFloat(strY));
                    startActivity(intent);
                } catch (Exception ex) {
                    Log.e("Error", ex.getMessage());
                }
            }
        });

    }
}
