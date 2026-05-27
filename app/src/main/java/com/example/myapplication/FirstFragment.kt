package com.example.lab

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.Toast
import androidx.fragment.app.Fragment

class FirstFragment : Fragment() {
    interface OnButtonClickListener {
        fun onButtonClick(message: String?)
    }

    private var listener: OnButtonClickListener? = null

    override fun onAttach(context: Context) {
        super.onAttach(context)
        if (context is OnButtonClickListener) {
            listener = context as OnButtonClickListener
        } else {
            throw RuntimeException("Activity must implement OnButtonClickListener")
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
    override fun onCreateView(
        inflater: LayoutInflater?, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val layout = LinearLayout(getContext())
        layout.setOrientation(LinearLayout.VERTICAL)
        layout.setPadding(50, 50, 50, 50)

        val callbackButton = Button(getContext())
        callbackButton.setText("1. Вызвать колбэк")
        callbackButton.setOnClickListener(View.OnClickListener { v: View? ->
            listener!!.onButtonClick("Привет от фрагмента!")
            Toast.makeText(getContext(), "Колбэк вызван!", Toast.LENGTH_SHORT).show()
        })

        val intentButton = Button(getContext())
        intentButton.setText("2. Открыть SecondActivity (с флагами)")
        intentButton.setOnClickListener(View.OnClickListener { v: View? ->
            val intent: Intent = Intent(getActivity(), SecondActivity::class.java)
            intent.putExtra("EXTRA_MESSAGE", "Это сообщение из фрагмента")

            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK)
            startActivity(intent)
        })

        val backstackButton = Button(getContext())
        backstackButton.setText("3. Запустить мастер заказа (3 шага)")
        backstackButton.setOnClickListener(View.OnClickListener { v: View? ->
            val transaction = getParentFragmentManager().beginTransaction()
            transaction.replace(R.id.fragment_container, Step1Fragment())
            transaction.addToBackStack("master")
            transaction.commit()
        })

        layout.addView(callbackButton)
        layout.addView(intentButton)
        layout.addView(backstackButton)

        return layout
    }
}