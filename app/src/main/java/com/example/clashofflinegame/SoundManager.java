package com.example.clashofflinegame;

import android.content.Context;
import android.media.AudioManager;
import android.media.SoundPool;
import android.util.Log;

public class SoundManager {
    private static final String TAG = "SoundManager";
    private SoundPool soundPool;
    private int clickSoundId = -1;
    private int errorSoundId = -1;
    private int rewardSoundId = -1;
    private boolean soundsLoaded = false;

    public SoundManager(Context context) {
        try {
            soundPool = new SoundPool(5, AudioManager.STREAM_MUSIC, 0);

            // محاولة تحميل الأصوات - إذا فشلت، نستمر بدون أصوات
            try {
                clickSoundId = soundPool.load(context, R.raw.click, 1);
                errorSoundId = soundPool.load(context, R.raw.error, 1);
                rewardSoundId = soundPool.load(context, R.raw.reward, 1);
                soundsLoaded = true;
            } catch (Exception e) {
                Log.w(TAG, "Could not load sound files, continuing without sounds");
                soundsLoaded = false;
            }
        } catch (Exception e) {
            Log.e(TAG, "Error initializing SoundManager", e);
            soundsLoaded = false;
        }
    }

    public void playClick() { 
        if (soundsLoaded && clickSoundId != -1) {
            soundPool.play(clickSoundId, 1, 1, 1, 0, 1); 
        }
    }

    public void playError() { 
        if (soundsLoaded && errorSoundId != -1) {
            soundPool.play(errorSoundId, 1, 1, 1, 0, 1); 
        }
    }

    public void playReward() { 
        if (soundsLoaded && rewardSoundId != -1) {
            soundPool.play(rewardSoundId, 1, 1, 1, 0, 1); 
        }
    }

    public void release() {
        if (soundPool != null) {
            soundPool.release();
            soundPool = null;
        }
    }
}
