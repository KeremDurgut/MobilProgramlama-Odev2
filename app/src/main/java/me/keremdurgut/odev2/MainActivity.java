package me.keremdurgut.odev2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    // RadioGroup'lar
    private RadioGroup ekmekRadioGrp, kofteRadioGrp, icecekRadioGrp;

    // CheckBox'lar
    private CheckBox marulChckBx, domatesChckBx, soganChckBx, tursuChckBx, peynirChckBx;

    // Toplam fiyat ve buton
    private TextView toplamFiyatTV;
    private Button kaydetBtn;
    private TextView siparisOnayTV;

    // Bölüm başlıkları (açılır-kapanır)
    private TextView ekmekBaslikTV, kofteBaslikTV, icecekBaslikTV, malzemeBaslikTV;

    // Malzeme içerik konteyneri
    private LinearLayout malzemelerLL;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.mainLL), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // UI elemanlarını bağla
        ekmekRadioGrp = findViewById(R.id.ekmekRadioGrp);
        kofteRadioGrp = findViewById(R.id.kofteRadioGrp);
        icecekRadioGrp = findViewById(R.id.icecekRadioGrp);

        marulChckBx = findViewById(R.id.marulChckBx);
        domatesChckBx = findViewById(R.id.domatesChckBx);
        soganChckBx = findViewById(R.id.soganChckBx);
        tursuChckBx = findViewById(R.id.tursuChckBx);
        peynirChckBx = findViewById(R.id.peynirChckBx);

        toplamFiyatTV = findViewById(R.id.toplamFiyatTV);
        kaydetBtn = findViewById(R.id.kaydetBtn);
        siparisOnayTV = findViewById(R.id.siparisOnayTV);

        ekmekBaslikTV = findViewById(R.id.ekmekBaslikTV);
        kofteBaslikTV = findViewById(R.id.kofteBaslikTV);
        icecekBaslikTV = findViewById(R.id.icecekBaslikTV);
        malzemeBaslikTV = findViewById(R.id.malzemeBaslikTV);

        malzemelerLL = findViewById(R.id.malzemelerLL);

        // ========== AÇILIR-KAPANIR BÖLÜMLER ==========

        ekmekBaslikTV.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                toggleBolum(ekmekRadioGrp, ekmekBaslikTV, "Ekmek Seçimi");
            }
        });

        kofteBaslikTV.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                toggleBolum(kofteRadioGrp, kofteBaslikTV, "Köfte Seçimi");
            }
        });

        icecekBaslikTV.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                toggleBolum(icecekRadioGrp, icecekBaslikTV, "İçecek Seçimi");
            }
        });

        malzemeBaslikTV.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                toggleBolum(malzemelerLL, malzemeBaslikTV, "İç Malzeme (Max 3)");
            }
        });

        // ========== RADIOGROUP LISTENER'LAR ==========

        ekmekRadioGrp.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                RadioButton secilen = findViewById(checkedId);
                if (secilen != null) {
                    Toast.makeText(MainActivity.this, secilen.getText().toString(), Toast.LENGTH_SHORT).show();
                }
                hesaplaToplamFiyat();
            }
        });

        kofteRadioGrp.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                RadioButton secilen = findViewById(checkedId);
                if (secilen != null) {
                    Toast.makeText(MainActivity.this, secilen.getText().toString(), Toast.LENGTH_SHORT).show();
                }
                hesaplaToplamFiyat();
            }
        });

        icecekRadioGrp.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                RadioButton secilen = findViewById(checkedId);
                if (secilen != null) {
                    Toast.makeText(MainActivity.this, secilen.getText().toString(), Toast.LENGTH_SHORT).show();
                }
                hesaplaToplamFiyat();
            }
        });

        // ========== CHECKBOX LISTENER'LAR ==========

        View.OnClickListener checkBoxListener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                CheckBox tiklanilan = (CheckBox) v;

                // Seçili CheckBox sayısını hesapla
                int seciliSayisi = 0;
                if (marulChckBx.isChecked()) seciliSayisi++;
                if (domatesChckBx.isChecked()) seciliSayisi++;
                if (soganChckBx.isChecked()) seciliSayisi++;
                if (tursuChckBx.isChecked()) seciliSayisi++;
                if (peynirChckBx.isChecked()) seciliSayisi++;

                // En fazla 3 malzeme kontrolü
                if (seciliSayisi > 3) {
                    tiklanilan.setChecked(false);
                    Toast.makeText(MainActivity.this, "En fazla 3 malzeme seçebilirsiniz!", Toast.LENGTH_SHORT).show();
                } else {
                    if (tiklanilan.isChecked()) {
                        Toast.makeText(MainActivity.this, tiklanilan.getText().toString() + " seçildi", Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(MainActivity.this, tiklanilan.getText().toString() + " kaldırıldı", Toast.LENGTH_SHORT).show();
                    }
                }

                hesaplaToplamFiyat();
            }
        };

        marulChckBx.setOnClickListener(checkBoxListener);
        domatesChckBx.setOnClickListener(checkBoxListener);
        soganChckBx.setOnClickListener(checkBoxListener);
        tursuChckBx.setOnClickListener(checkBoxListener);
        peynirChckBx.setOnClickListener(checkBoxListener);

        // ========== KAYDET BUTONU ==========

        kaydetBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int toplam = hesaplaToplamFiyat();
                Toast.makeText(MainActivity.this, "Toplam Tutar: " + toplam + " ₺", Toast.LENGTH_LONG).show();
                siparisOnayTV.setVisibility(View.VISIBLE);
            }
        });
    }

    // Bölüm açılır-kapanır
    private void toggleBolum(View icerik, TextView baslik, String baslikMetni) {
        if (icerik.getVisibility() == View.GONE) {
            icerik.setVisibility(View.VISIBLE);
            baslik.setText(baslikMetni + "  ▲");
        } else {
            icerik.setVisibility(View.GONE);
            baslik.setText(baslikMetni + "  ▼");
        }
    }

    // Toplam fiyatı hesapla ve TextView'i güncelle
    private int hesaplaToplamFiyat() {
        int toplam = 0;

        // Ekmek fiyatı
        int ekmekId = ekmekRadioGrp.getCheckedRadioButtonId();
        if (ekmekId == R.id.normalEkmekRadioBtn) {
            toplam += 10;
        } else if (ekmekId == R.id.tamBugdayRadioBtn) {
            toplam += 15;
        } else if (ekmekId == R.id.briocheRadioBtn) {
            toplam += 20;
        }

        // Köfte fiyatı
        int kofteId = kofteRadioGrp.getCheckedRadioButtonId();
        if (kofteId == R.id.danaKofteRadioBtn) {
            toplam += 40;
        } else if (kofteId == R.id.tavukKofteRadioBtn) {
            toplam += 35;
        }

        // İçecek fiyatı
        int icecekId = icecekRadioGrp.getCheckedRadioButtonId();
        if (icecekId == R.id.kolaRadioBtn) {
            toplam += 15;
        } else if (icecekId == R.id.ayranRadioBtn) {
            toplam += 10;
        } else if (icecekId == R.id.limonataRadioBtn) {
            toplam += 12;
        }

        // İç malzeme fiyatları
        if (marulChckBx.isChecked()) toplam += 5;
        if (domatesChckBx.isChecked()) toplam += 5;
        if (soganChckBx.isChecked()) toplam += 3;
        if (tursuChckBx.isChecked()) toplam += 4;
        if (peynirChckBx.isChecked()) toplam += 7;

        // TextView'i güncelle
        toplamFiyatTV.setText("Toplam: " + toplam + " ₺");

        return toplam;
    }
}