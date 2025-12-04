package com.example.dzwiek;

import android.content.Context;
import android.media.MediaPlayer;

public class Cow implements Animal {

    @Override
    public String getName() {
        return "Krowa";
    }

    @Override
    public int getImg() {
        return R.drawable.krowa;
    }

    @Override
    public void makeSound(Context context) {
        MediaPlayer mp = MediaPlayer.create(context, R.raw.krowa);
        mp.start();
    }
}
