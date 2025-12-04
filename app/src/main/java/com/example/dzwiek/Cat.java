package com.example.dzwiek;

import android.content.Context;
import android.media.MediaPlayer;

public class Cat implements Animal {

    @Override
    public String getName() {
        return "Kot";
    }

    @Override
    public int getImg() {
        return R.drawable.kot;
    }

    @Override
    public void makeSound(Context context) {
        MediaPlayer mp = MediaPlayer.create(context, R.raw.kot);
        mp.start();
    }
}
