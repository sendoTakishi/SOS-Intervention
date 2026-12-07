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

// المحول المخصص يرث من ArrayAdapter كما هو مطلوب
public class ExpertAdapter extends ArrayAdapter<Expert> {

    public ExpertAdapter(@NonNull Context context, @NonNull List<Expert> experts) {
        super(context, 0, experts);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        // إعادة استعمال الصف إن وجد
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext())
                    .inflate(R.layout.item_expert, parent, false);
        }

        Expert e = getItem(position);

        ImageView icone = convertView.findViewById(R.id.imgIcone);
        TextView nom = convertView.findViewById(R.id.tvNom);
        TextView specialite = convertView.findViewById(R.id.tvSpecialite);
        TextView tarif = convertView.findViewById(R.id.tvTarif);
        View pastille = convertView.findViewById(R.id.viewDispo);

        icone.setImageResource(e.getIconeResId());
        nom.setText(e.getNom());
        specialite.setText(e.getSpecialite());
        tarif.setText(((int) e.getTarifHoraire() == e.getTarifHoraire()
                ? String.valueOf((int) e.getTarifHoraire())
                : String.valueOf(e.getTarifHoraire())) + " DT/h");

        // نقطة التوفر : خضراء إذا متاح وحمراء خلاف ذلك
        pastille.setBackgroundResource(e.isEstDisponible()
                ? R.drawable.dot_green : R.drawable.dot_red);

        // الشرط : غير متاح و السعر أكبر تماما من 50
        if (!e.isEstDisponible() && e.getTarifHoraire() > 50) {
            convertView.setBackgroundColor(Color.parseColor("#E0E0E0")); // رمادي فاتح
            tarif.setTextColor(Color.RED);
            tarif.setPaintFlags(tarif.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG); // نص مشطوب
        } else {
            // إعادة الأسلوب الافتراضي (ضروري لأن الصفوف يعاد استعمالها)
            convertView.setBackgroundColor(Color.TRANSPARENT);
            tarif.setTextColor(Color.parseColor("#444444"));
            tarif.setPaintFlags(tarif.getPaintFlags() & ~Paint.STRIKE_THRU_TEXT_FLAG);
        }
        return convertView;
    }
}
