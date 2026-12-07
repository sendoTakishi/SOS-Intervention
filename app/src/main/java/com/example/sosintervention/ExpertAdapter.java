package com.example.sosintervention;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.List;

// custom adapter yinheriti mel arrayadapter
public class ExpertAdapter extends ArrayAdapter<Expert> {

    public ExpertAdapter(@NonNull Context context, @NonNull List<Expert> experts) {
        super(context, 0, experts);
    }


    // Classe interne bech nkhaznou fiha les éléments w ma n3awdouch nesta3mlou findViewById kol mara
    private static class ViewHolder {
        ImageView icone;
        TextView nom, specialite, tarif, etat;
        View pastille;
    }
    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        ViewHolder h;
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext())
                    .inflate(R.layout.item_expert, parent, false);
            h = new ViewHolder();
            h.icone = convertView.findViewById(R.id.imgIcone);
            h.nom = convertView.findViewById(R.id.tvNom);
            h.specialite = convertView.findViewById(R.id.tvSpecialite);
            h.tarif = convertView.findViewById(R.id.tvTarif);
            h.etat = convertView.findViewById(R.id.tvEtat);
            h.pastille = convertView.findViewById(R.id.viewDispo);
            convertView.setTag(h); // Nkhaznou les éléments fi kol ligne
        } else {
            h = (ViewHolder) convertView.getTag(); // Nraj3ou les éléments elli khazinnahom
        }

        Expert e = getItem(position);

        h.icone.setImageResource(e.getIconeResId());
        h.nom.setText(e.getNom());
        h.specialite.setText(e.getSpecialite());
        h.tarif.setText(((int) e.getTarifHoraire() == e.getTarifHoraire()
                ? String.valueOf((int) e.getTarifHoraire())
                : String.valueOf(e.getTarifHoraire())) + " DT/h");

        h.pastille.setBackgroundResource(e.isEstDisponible()
                ? R.drawable.dot_green : R.drawable.dot_red);
        h.etat.setText(e.isEstDisponible() ? "Disponible" : "Indisponible");
        h.etat.setTextColor(Color.parseColor(e.isEstDisponible() ? "#2E7D32" : "#C62828"));

        // fi condition mech disponible w essoum akber men 50.
        if (!e.isEstDisponible() && e.getTarifHoraire() > 50) {
            convertView.setBackgroundColor(Color.parseColor("#E0E0E0"));
            h.tarif.setTextColor(Color.RED);
            h.tarif.setPaintFlags(h.tarif.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        } else {
            // Nraja3ou el style el 3adi, khater el rows yet3awdou yetsta3mlou
            convertView.setBackgroundColor(Color.TRANSPARENT);
            h.tarif.setTextColor(Color.parseColor("#444444"));
            h.tarif.setPaintFlags(h.tarif.getPaintFlags() & ~Paint.STRIKE_THRU_TEXT_FLAG);
        }
        return convertView;
    }
