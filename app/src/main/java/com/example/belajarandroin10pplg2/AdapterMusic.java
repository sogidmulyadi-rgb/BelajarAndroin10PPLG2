package com.example.belajarandroin10pplg2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class AdapterMusic extends RecyclerView.Adapter<AdapterMusic.ViewHolder> {
    private List<ModelMusic> listMusic;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(ModelMusic music);
    }

    public AdapterMusic(List<ModelMusic> listMusic, OnItemClickListener listener) {
        this.listMusic = listMusic;
        this.listener = listener;
    }

    // pemegang komponen dan membuat tampilanya
    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvJudul, tvPenyanyi, tvNomer, tvDetail;
        ImageView imgAlbum;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvJudul = itemView.findViewById(R.id.tvnamamusic);
            tvPenyanyi = itemView.findViewById(R.id.tvnamaartist);
            imgAlbum = itemView.findViewById(R.id.imgmusic);
            tvNomer = itemView.findViewById(R.id.tvnomermusic);
        }
    }

    @NonNull
    @Override
    // mengambil desain album di activity_musik_layout dan membuat wadah album kosong untuk musicnya
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.activity_musik_layout, parent, false);
        return new ViewHolder(view);
    }

    @Override
    // pengisian data album ke dalam wadah album yang kosong menggunakan viewholder
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        ModelMusic music = listMusic.get(position);

        holder.tvJudul.setText(music.getJudul());
        holder.tvPenyanyi.setText(music.getArtist());
        holder.imgAlbum.setImageResource(music.getImagemusic());
        holder.tvNomer.setText(music.getNomer());

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(music);
            }
        });
    }

    @Override
    // ngasih tau banyaknya album yang dibuat/ada
    public int getItemCount() {
        return listMusic.size();
    }
}