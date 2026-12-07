package com.example.sosintervention;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    // nbadel Ab b awl 7rouf ml esm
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

    private final ArrayList<Expert> tousLesExperts = new ArrayList<>();   // liste kemkla
    private final ArrayList<Expert> expertsAffiches = new ArrayList<>();  // liste li tben
    private ExpertAdapter adapter;

    @Override
    private CheckBox cbFiltre;
    private EditText etRecherche;

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        chargerExperts();
        expertsAffiches.addAll(tousLesExperts);

        ListView listView = findViewById(R.id.listExperts);
        cbFiltre = findViewById(R.id.cbDisponibles);
        etRecherche = findViewById(R.id.etRecherche);

        // n3mlo adapter mara wa7da
        adapter = new ExpertAdapter(this, expertsAffiches);
        listView.setAdapter(adapter);
        tvCompteur = findViewById(R.id.tvCompteur);

        // nsafiw blech adapter jdid w b3d notifyDataSetChanged
        // Ki tbadel el filtre, nesta3mlou nafs el fonction.
        cbFiltre.setOnCheckedChangeListener((buttonView, isChecked) -> appliquerFiltres());

// Ki tebda tekteb texte fi case mta3 recherche.
        etRecherche.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int a, int b, int c) {}
            @Override public void onTextChanged(CharSequence s, int a, int b, int c) { appliquerFiltres(); }
            @Override public void afterTextChanged(Editable s) {}
        });
        btnTri = findViewById(R.id.btnTri);

// Ki tenzel 3al bouton, yetbadel tartib mel asghar lel akber w bel3aks.
        btnTri.setOnClickListener(v -> {
            ordreTri = (ordreTri == 1) ? 2 : 1;
            btnTri.setText(ordreTri == 1 ? "Tarif ↑" : "Tarif ↓");
            appliquerFiltres();
        });
        // Ki tenzel 3al ligne, yet7ellek écran DetailActivity b Intent direct.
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
            intent.putExtra(KEY_POSITION, position + 1);        // Tartib el elements fel liste elli tbanlek.
            intent.putExtra(KEY_TOTAL, adapter.getCount());     // 9addech men élément yodhhorlek fel liste.
            startActivity(intent);
        });
    }
    // Fonction wa7da tjama3 les conditions mta3 el filtrage lkol, bla ma na3mlou Adapter jdid.
    private void appliquerFiltres() {
        String texte = etRecherche.getText().toString().trim().toLowerCase();
        boolean seulementDispo = cbFiltre.isChecked();

        adapter.clear();
        for (Expert e : tousLesExperts) {
            boolean okDispo = !seulementDispo || e.isEstDisponible();
            boolean okNom = e.getNom().toLowerCase().contains(texte);
            if (okDispo && okNom) {
                adapter.add(e);
            }
        }
        if (ordreTri == 1) {
            adapter.sort((a, b) -> Double.compare(a.getTarifHoraire(), b.getTarifHoraire()));
        } else if (ordreTri == 2) {
            adapter.sort((a, b) -> Double.compare(b.getTarifHoraire(), a.getTarifHoraire()));
        }
        adapter.notifyDataSetChanged();
        // Affichage mta3 3dad el experts elli dhahroulek.
        tvCompteur.setText(adapter.getCount() + " experts");
    }

    private Button btnTri;
    private int ordreTri = 0; // 0 = Bla tartib, 1 = Tas3oudi, 2 = Tanazoli.
    // Chargement mta3 12 experts fel mémoire.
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
