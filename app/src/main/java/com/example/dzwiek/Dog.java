package com.example.dzwiek;

import android.content.Context;
import android.media.MediaPlayer;

public class Dog implements Animal {
    @Override

    public String getName(){
        return "Pies";
    }

    @Override
    public int getImg(){
        return R.drawable.pies;
    }

    @Override
    public void makeSound(Context context){
        MediaPlayer mp = MediaPlayer.create(context, R.raw.pies);
        mp.start();

    }
}
