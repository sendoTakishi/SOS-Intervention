package com.example.sosintervention;

import android.content.Intent;
import android.os.Bundle;
import android.widget.CheckBox;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    // مفاتيح putExtra : استبدل AB بالأحرف الأولى من اسمك
    public static final String KEY_NOM = "MMA_EXPERT_NOM";
    public static final String KEY_SPECIALITE = "MMA_EXPERT_SPECIALITE";
    public static final String KEY_TARIF = "MMA_EXPERT_TARIF";
    public static final String KEY_TEL = "MMA_EXPERT_TEL";
    public static final String KEY_EMAIL = "MMA_EXPERT_EMAIL";
    public static final String KEY_LAT = "MMA_EXPERT_LAT";
    public static final String KEY_LNG = "MMA_EXPERT_LNG";
    public static final String KEY_DISPO = "MMA_EXPERT_DISPO";
    public static final String KEY_ICONE = "MMA_EXPERT_ICONE";
    public static final String KEY_POSITION = "MMA_EXPERT_POSITION";
    public static final String KEY_TOTAL = "MMA_EXPERT_TOTAL";

    private final ArrayList<Expert> tousLesExperts = new ArrayList<>();   // القائمة الكاملة
    private final ArrayList<Expert> expertsAffiches = new ArrayList<>();  // القائمة المعروضة
    private ExpertAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        chargerExperts();
        expertsAffiches.addAll(tousLesExperts);

        ListView listView = findViewById(R.id.listExperts);
        CheckBox cbFiltre = findViewById(R.id.cbDisponibles);

        // إنشاء المحول مرة واحدة فقط
        adapter = new ExpertAdapter(this, expertsAffiches);
        listView.setAdapter(adapter);

        // التصفية دون إنشاء محول جديد : نحدث القائمة ثم notifyDataSetChanged
        cbFiltre.setOnCheckedChangeListener((buttonView, isChecked) -> {
            adapter.clear();
            for (Expert e : tousLesExperts) {
                if (!isChecked || e.isEstDisponible()) {
                    adapter.add(e);
                }
            }
            adapter.notifyDataSetChanged();
        });

        // النقر على صف : فتح DetailActivity بنية صريحة
        listView.setOnItemClickListener((parent, view, position, id) -> {
            Expert e = adapter.getItem(position);
            Intent intent = new Intent(MainActivity.this, DetailActivity.class);
            intent.putExtra(KEY_NOM, e.getNom());
            intent.putExtra(KEY_SPECIALITE, e.getSpecialite());
            intent.putExtra(KEY_TARIF, e.getTarifHoraire());
            intent.putExtra(KEY_TEL, e.getTelephone());
            intent.putExtra(KEY_EMAIL, e.getEmail());
            intent.putExtra(KEY_LAT, e.getLatitude());
            intent.putExtra(KEY_LNG, e.getLongitude());
            intent.putExtra(KEY_DISPO, e.isEstDisponible());
            intent.putExtra(KEY_ICONE, e.getIconeResId());
            intent.putExtra(KEY_POSITION, position + 1);        // الترتيب في القائمة المعروضة
            intent.putExtra(KEY_TOTAL, adapter.getCount());     // عدد العناصر المعروضة
            startActivity(intent);
        });
    }

    // تحميل 12 خبيرا في الذاكرة
    private void chargerExperts() {
        tousLesExperts.add(new Expert("Ahmed Ben Salah", "Plombier", 40, "+21620111001", "ahmed.plomb@sos.tn", 36.8065, 10.1815, true, R.drawable.ic_plombier));
        tousLesExperts.add(new Expert("Mohamed Trabelsi", "Serrurier", 60, "+21620111002", "m.trabelsi@sos.tn", 36.8190, 10.1658, false, R.drawable.ic_serrurier));
        tousLesExperts.add(new Expert("Sami Gharbi", "Réparateur machine à café", 35, "+21620111003", "sami.cafe@sos.tn", 36.8625, 10.1956, true, R.drawable.ic_cafe));
        tousLesExperts.add(new Expert("Karim Jlassi", "Réparateur Telecom", 55, "+21620111004", "karim.telecom@sos.tn", 36.7948, 10.1432, false, R.drawable.ic_telecom));
        tousLesExperts.add(new Expert("Nabil Mansouri", "Électricien", 45, "+21620111005", "nabil.elec@sos.tn", 36.8420, 10.2090, true, R.drawable.ic_electricien));
        tousLesExperts.add(new Expert("Walid Hamdi", "Plombier", 70, "+21620111006", "walid.plomb@sos.tn", 36.8001, 10.1710, false, R.drawable.ic_plombier));
        tousLesExperts.add(new Expert("Hichem Bouzid", "Serrurier", 50, "+21620111007", "hichem.serr@sos.tn", 36.8350, 10.2300, false, R.drawable.ic_serrurier));
        tousLesExperts.add(new Expert("Yassine Chaabane", "Électricien", 65, "+21620111008", "y.chaabane@sos.tn", 36.8780, 10.3300, true, R.drawable.ic_electricien));
        tousLesExperts.add(new Expert("Fares Dridi", "Réparateur Telecom", 30, "+21620111009", "fares.tel@sos.tn", 36.7500, 10.2000, true, R.drawable.ic_telecom));
        tousLesExperts.add(new Expert("Slim Ayari", "Réparateur machine à café", 80, "+21620111010", "slim.cafe@sos.tn", 36.8900, 10.1900, false, R.drawable.ic_cafe));
        tousLesExperts.add(new Expert("Riadh Kacem", "Plombier", 25, "+21620111011", "riadh.plomb@sos.tn", 36.8100, 10.1100, true, R.drawable.ic_plombier));
        tousLesExperts.add(new Expert("Anis Zouari", "Serrurier", 90, "+21620111012", "anis.serr@sos.tn", 36.8500, 10.2700, true, R.drawable.ic_serrurier));
    }
}
