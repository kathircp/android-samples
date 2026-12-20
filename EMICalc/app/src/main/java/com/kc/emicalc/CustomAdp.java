package com.kc.emicalc;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.ArrayList;

/**
 * Created by Raja on 23/03/18.
 */

class CustomAdp extends BaseAdapter {

    Activity activity;
    ArrayList<DataModal> str;
    LayoutInflater inf;
    Context ctx;

    public CustomAdp(Activity activity, ArrayList<DataModal> str, Context ctx)
    {
        this.ctx = ctx;
        this.str=str;
        this.activity=activity;
        inf = (LayoutInflater) this.activity.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
    }

    @Override
    public int getCount() {

        return str.size();
    }

    @Override
    public Object getItem(int position) {
        return str.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        convertView= inf.inflate(R.layout.rowlayout, parent, false);

        TextView t1 = (TextView) convertView.findViewById(R.id.txtmonth);
        TextView t5 = (TextView) convertView.findViewById(R.id.txtbalance);
        TextView t6 = (TextView) convertView.findViewById(R.id.txtinterest);
        TextView t7 = (TextView) convertView.findViewById(R.id.txtprincipal);

        t1.setText(str.get(position).getMonth());
        t5.setText(str.get(position).getBalance());
        t6.setText(str.get(position).getInterest());
        t7.setText(str.get(position).getPrincipal());

        return convertView;
    }
}

