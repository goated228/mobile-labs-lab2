package com.example.myapplication;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

public class Step3Fragment extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        LinearLayout layout = new LinearLayout(getContext());
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(50, 50, 50, 50);

        TextView title = new TextView(getContext());
        title.setText("ШАГ 3: Подтверждение");
        title.setTextSize(24);

        Button finishButton = new Button(getContext());
        finishButton.setText("Подтвердить заказ");
        finishButton.setOnClickListener(v -> {
            Toast.makeText(getContext(), "Заказ оформлен!", Toast.LENGTH_LONG).show();
            getParentFragmentManager().popBackStack(null, androidx.fragment.app.FragmentManager.POP_BACK_STACK_INCLUSIVE);
        });

        layout.addView(title);
        layout.addView(finishButton);

        return layout;
    }
}
