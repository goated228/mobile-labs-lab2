package com.example.myapplication;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

public class FirstFragment extends Fragment {

    public interface OnButtonClickListener {
        void onButtonClick(String message);
    }

    private OnButtonClickListener listener;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        if (context instanceof OnButtonClickListener) {
            listener = (OnButtonClickListener) context;
        } else {
            throw new RuntimeException("Activity must implement OnButtonClickListener");
        }
    }

    /**
     * БИЗНЕС-ЗАДАЧА ДЛЯ INTENT FLAGS:
     * В приложении есть экран "Выход" (SecondActivity).
     * После перехода на него пользователь не должен возвращаться
     * к предыдущему экрану через кнопку "Назад", так как это
     * нарушает логику выхода из системы/завершения сессии.
     * Используются флаги: FLAG_ACTIVITY_CLEAR_TOP и FLAG_ACTIVITY_NEW_TASK.
     */
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        LinearLayout layout = new LinearLayout(getContext());
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(50, 50, 50, 50);

        Button callbackButton = new Button(getContext());
        callbackButton.setText("1. Вызвать колбэк");
        callbackButton.setOnClickListener(v -> {
            listener.onButtonClick("Привет от фрагмента!");
            Toast.makeText(getContext(), "Колбэк вызван!", Toast.LENGTH_SHORT).show();
        });

        Button intentButton = new Button(getContext());
        intentButton.setText("2. Открыть SecondActivity (с флагами)");
        intentButton.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), SecondActivity.class);
            intent.putExtra("EXTRA_MESSAGE", "Это сообщение из фрагмента");

            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);

            startActivity(intent);
        });

        Button backstackButton = new Button(getContext());
        backstackButton.setText("3. Запустить мастер заказа (3 шага)");
        backstackButton.setOnClickListener(v -> {
            FragmentTransaction transaction = getParentFragmentManager().beginTransaction();
            transaction.replace(R.id.fragment_container, new Step1Fragment());
            transaction.addToBackStack("master");
            transaction.commit();
        });

        layout.addView(callbackButton);
        layout.addView(intentButton);
        layout.addView(backstackButton);

        return layout;
    }
}