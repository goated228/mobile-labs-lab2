package com.example.myapplication;

import android.os.Bundle;

import androidx.fragment.app.FragmentTransaction;

import com.example.lab.FirstFragment;
import com.example.lab.base.BaseActivity;

public class MainActivity extends BaseActivity
        implements FirstFragment.OnButtonClickListener {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        if (savedInstanceState == null) {
            FirstFragment fragment = new FirstFragment();
            FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
            transaction.add(R.id.fragment_container, fragment);
            transaction.commit();
        }
    }

    @Override
    public void onButtonClick(String message) {
        showLongToast("Activity получила: " + message);
    }
}