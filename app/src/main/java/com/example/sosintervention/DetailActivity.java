package com.example.sosintervention;

import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {
    private static final String SIGNATURE = "Elaa Baklouti";
    // Fi lekher el message, ekteb esmek w la9abek el kemlin.
    private String nom, specialite, tel, email;
    private double lat, lng;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        // Nraj3ou les données elli jeyin mel MainActivity.
        Intent in = getIntent();
        nom = in.getStringExtra(MainActivity.KEY_NOM);
        specialite = in.getStringExtra(MainActivity.KEY_SPECIALITE);
        tel = in.getStringExtra(MainActivity.KEY_TEL);
        email = in.getStringExtra(MainActivity.KEY_EMAIL);
        lat = in.getDoubleExtra(MainActivity.KEY_LAT, 0);
        lng = in.getDoubleExtra(MainActivity.KEY_LNG, 0);
        double tarif = in.getDoubleExtra(MainActivity.KEY_TARIF, 0);
        boolean dispo = in.getBooleanExtra(MainActivity.KEY_DISPO, false);
        int icone = in.getIntExtra(MainActivity.KEY_ICONE, R.drawable.ic_plombier);
        int position = in.getIntExtra(MainActivity.KEY_POSITION, 0);
        int total = in.getIntExtra(MainActivity.KEY_TOTAL, 0);

        ((ImageView) findViewById(R.id.dImg)).setImageResource(icone);
        ((TextView) findViewById(R.id.dNom)).setText(nom);
        ((TextView) findViewById(R.id.dSpecialite)).setText(specialite);
        ((TextView) findViewById(R.id.dTarif)).setText("Tarif : " + tarif + " DT/h");
        ((TextView) findViewById(R.id.dTel)).setText("Téléphone : " + tel);
        ((TextView) findViewById(R.id.dEmail)).setText("Email : " + email);
        ((TextView) findViewById(R.id.dGps)).setText("GPS : " + lat + ", " + lng);
        ((TextView) findViewById(R.id.dDispo)).setText(dispo ? "Disponible" : "Indisponible");
        // Vert ken disponible, rouge ken mech disponible.
        ((TextView) findViewById(R.id.dDispo)).setTextColor(
                Color.parseColor(dispo ? "#2E7D32" : "#C62828"));
        ((TextView) findViewById(R.id.dRang)).setText("Intervenant n°" + position + " sur " + total);

        Button btnAppeler = findViewById(R.id.btnAppeler);
        Button btnLocaliser = findViewById(R.id.btnLocaliser);
        Button btnDevis = findViewById(R.id.btnDevis);

        // Contact : ne7ellou application téléphone w numéro déjà mawjoud
        btnAppeler.setOnClickListener(v -> {
            Intent i = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + tel));
            lancer(i, "Aucune application d'appel disponible");
        });

        // N7ellou Google Maps fi blasset el expert 7asb les coordonnées mte3ou
        btnLocaliser.setOnClickListener(v -> {
            Uri uri = Uri.parse("geo:" + lat + "," + lng + "?q=" + lat + "," + lng + "(" + Uri.encode(nom) + ")");
            Intent i = new Intent(Intent.ACTION_VIEW, uri);
            lancer(i, "Aucune application de cartographie disponible");
        });

        // Demande de devis : ne7ellou email fih sujet w message wajdin.
        btnDevis.setOnClickListener(v -> {
            Intent i = new Intent(Intent.ACTION_SENDTO);
            i.setData(Uri.parse("mailto:"));
            i.putExtra(Intent.EXTRA_EMAIL, new String[]{email});
            i.putExtra(Intent.EXTRA_SUBJECT, "Demande de devis - " + specialite);
            i.putExtra(Intent.EXTRA_TEXT,
                    "Bonjour " + nom + ",\n\n"
                  + "Je souhaite obtenir un devis pour une intervention en tant que "
                  + specialite + ".\n\nCordialement,\n" + SIGNATURE);
            lancer(i, "Aucune application de messagerie disponible");
        });
        // Partage les données mta3 el expert via ay application (WhatsApp, Gmail, etc).
        btnPartager.setOnClickListener(v -> {
            Intent i = new Intent(Intent.ACTION_SEND);
            i.setType("text/plain");
            i.putExtra(Intent.EXTRA_TEXT, nom + " - " + specialite + " : " + tel);
            lancer(Intent.createChooser(i, "Partager via"), "Aucune application de partage disponible");
        });
    }

    // Nethabtou ken fama application testa9bel el demande 9bal ma nesta3mlou startActivity.
    private void lancer(Intent intent, String messageErreur) {
        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        } else {
            Toast.makeText(this, messageErreur, Toast.LENGTH_LONG).show();
        }
    }
}
