package com.example.calculadorair;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import java.text.NumberFormat;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {


    private EditText editRendaMensal, editDependentes, editDeducoes;
    private TextView textRendaBruta, textBaseCalculo, textImposto;
    private Button btnCalcular, btnLimpar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        editRendaMensal = findViewById(R.id.editRendaMensal);
        editDependentes = findViewById(R.id.editDependentes);
        editDeducoes = findViewById(R.id.editDeducoes);
        textRendaBruta = findViewById(R.id.textRendaBruta);
        textBaseCalculo = findViewById(R.id.textBaseCalculo);
        textImposto = findViewById(R.id.textImposto);
        btnCalcular = findViewById(R.id.btnCalcular);
        btnLimpar = findViewById(R.id.btnLimpar);


        btnCalcular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calcularImposto();
            }
        });


        btnLimpar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                limparTudo();
            }
        });
    }


    private void calcularImposto() {
        try {

            double rendaMensal = getDoubleFromEditText(editRendaMensal, "Renda Mensal");
            int dependentes = getIntFromEditText(editDependentes, "Dependentes");
            double deducoes = getDoubleFromEditText(editDeducoes, "Deduções");

            if (rendaMensal <= 0) {
                showToast("Digite uma renda mensal válida!");
                return;
            }


            double rendaBrutaAnual = rendaMensal * 12;


            double abatimentoDependentes = dependentes * 300.0 * 12;


            double baseCalculo = rendaBrutaAnual - abatimentoDependentes - deducoes;


            if (baseCalculo < 0) {
                baseCalculo = 0;
            }


            double impostoDevido = calcularImpostoDevido(baseCalculo);


            exibirResultados(rendaBrutaAnual, baseCalculo, impostoDevido);

        } catch (Exception e) {
            showToast("Erro: " + e.getMessage());
        }
    }


    private double calcularImpostoDevido(double baseCalculo) {
        double imposto = 0.0;

        if (baseCalculo <= 18000.00) {

            imposto = 0;
        } else if (baseCalculo <= 27000.00) {

            imposto = (baseCalculo - 18000.00) * 0.15;
        } else {

            imposto = 1350.00 + ((baseCalculo - 27000.00) * 0.275);
        }

        return imposto;
    }


    private void exibirResultados(double rendaBruta, double baseCalculo, double imposto) {
        NumberFormat formatoMoeda = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));

        textRendaBruta.setText(formatoMoeda.format(rendaBruta));
        textBaseCalculo.setText(formatoMoeda.format(baseCalculo));
        textImposto.setText(formatoMoeda.format(imposto));


        if (imposto > 0) {
            textImposto.setTextColor(getResources().getColor(android.R.color.holo_red_dark));
        } else {
            textImposto.setTextColor(getResources().getColor(android.R.color.holo_green_dark));
        }
    }


    private void limparTudo() {
        editRendaMensal.setText("");
        editDependentes.setText("0");
        editDeducoes.setText("0");
        textRendaBruta.setText("R$ 0,00");
        textBaseCalculo.setText("R$ 0,00");
        textImposto.setText("R$ 0,00");
        textImposto.setTextColor(getResources().getColor(android.R.color.holo_red_dark));
        showToast("Campos limpos!");
    }


    private double getDoubleFromEditText(EditText editText, String campoNome) {
        String texto = editText.getText().toString().trim();
        if (texto.isEmpty()) {
            return 0.0;
        }
        try {
            return Double.parseDouble(texto);
        } catch (NumberFormatException e) {
            showToast(campoNome + " inválido! Use números.");
            return 0.0;
        }
    }

    private int getIntFromEditText(EditText editText, String campoNome) {
        String texto = editText.getText().toString().trim();
        if (texto.isEmpty()) {
            return 0;
        }
        try {
            return Integer.parseInt(texto);
        } catch (NumberFormatException e) {
            showToast(campoNome + " inválido! Use números inteiros.");
            return 0;
        }
    }

    private void showToast(String mensagem) {
        Toast.makeText(this, mensagem, Toast.LENGTH_SHORT).show();
    }
}