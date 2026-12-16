package com.kc.emicalc;

import static android.app.ProgressDialog.show;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import org.w3c.dom.Text;

import java.util.ArrayList;

public class MainActivity extends Activity {

    final EMICalc emiCalc = new EMICalc();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        final TextView loanDisp = (TextView) findViewById(R.id.loanamt);
        final EditText P = (EditText) findViewById(R.id.principal);
        final EditText I = (EditText) findViewById(R.id.interest);
        final EditText Y = (EditText) findViewById(R.id.years);

        final TextView emi = (TextView) findViewById(R.id.emi);
        final TextView amt_int_total = (TextView) findViewById(R.id.amt_int_total);
        final TextView amt_int_month = (TextView) findViewById(R.id.amt_int_month);
        final TextView interest_yearly = (TextView) findViewById(R.id.interest_yearly);
        final TextView interest_total = (TextView) findViewById(R.id.interest_total);
        final TextView interest_yearly_total = (TextView) findViewById(R.id.interest_yearly_total);

        P.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String loanStr = P.getText().toString();
                int n = Integer.parseInt(loanStr);
                String dispText = "";
                //dispText += emiCalc.pw((n/1000000000)," Hundred");
                dispText += emiCalc.pw((n / 10000000) % 100, " crore");
                dispText += emiCalc.pw(((n / 100000) % 100), " lakh");
                dispText += emiCalc.pw(((n / 1000) % 100), " thousand");
                dispText += emiCalc.pw(((n / 100) % 10), " hundred");
                dispText += emiCalc.pw((n % 100), " ");
                loanDisp.setText("Loan Amount Rs:" + dispText);
            }

            @Override
            public void afterTextChanged(Editable s) {

            }
        });
        LinearLayout calculateButton = findViewById(R.id.btn_calculate2);
        calculateButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String st1 = P.getText().toString();
                String st2 = I.getText().toString();
                String st3 = Y.getText().toString();

                if (TextUtils.isEmpty(st1)) {
                    P.setError("Enter Prncipal Amount");
                    P.requestFocus();
                    return;
                }

                if (TextUtils.isEmpty(st2)) {
                    I.setError("Enter Interest Rate");
                    I.requestFocus();
                    return;
                }

                if (TextUtils.isEmpty(st3)) {
                    Y.setError("Enter no of months");
                    Y.requestFocus();
                    return;
                }

                float p = Float.parseFloat(st1);
                float i = Float.parseFloat(st2);
                float y = Float.parseFloat(st3);

                ArrayList<Double> arrDbl = emiCalc.Calc_Loan_EMI(p, y, i);
                emi.setText(String.valueOf(arrDbl.get(0).toString()));
                amt_int_total.setText(String.valueOf(arrDbl.get(1).toString()));
                amt_int_month.setText(String.valueOf(arrDbl.get(2).toString()));
                interest_yearly.setText(String.valueOf(arrDbl.get(3).toString()));
                interest_total.setText(String.valueOf(arrDbl.get(4).toString()));
                interest_yearly_total.setText(String.valueOf(arrDbl.get(5).toString()));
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
                    final TextView monthAmt = (TextView) findViewById(R.id.amt_int_month);
                    final TextView yealyAmt = (TextView) findViewById(R.id.interest_yearly);
                    final TextView yealyTotAmt = (TextView) findViewById(R.id.interest_yearly_total);
                    emi.setText("");
                    total.setText("");
                    interest.setText("");
                    monthAmt.setText("");
                    yealyAmt.setText("");
                    yealyTotAmt.setText("");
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
