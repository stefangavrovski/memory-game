package com.example.memorytest;
import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.SoundPool;
import android.os.Build;

public class SoundManager {
    private SoundPool soundPool;
    private int cardFlipSound;

    public SoundManager(Context context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            AudioAttributes attributes = new AudioAttributes.Builder()
                    .setUsage(AudioAttributes.USAGE_GAME)
                    .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                    .build();
            soundPool = new SoundPool.Builder()
                    .setMaxStreams(5)
                    .setAudioAttributes(attributes)
                    .build();
        } else {
            soundPool = new SoundPool(5, AudioManager.STREAM_MUSIC, 0);
        }
        cardFlipSound = soundPool.load(context, R.raw.card_flip_sound, 1);
    }

    public void playCardFlipSound() {
        soundPool.play(cardFlipSound, 1, 1, 1, 0, 1);
    }

    public void release() {
        soundPool.release();
    }
}
