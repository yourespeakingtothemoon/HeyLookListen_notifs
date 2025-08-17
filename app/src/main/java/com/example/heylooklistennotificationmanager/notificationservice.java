package com.example.heylooklistennotificationmanager;

import android.media.SoundPool;
import android.media.AudioAttributes;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;


class naviservice extends NotificationListenerService {
    private SoundPool sounds;
    private int[] ids;
    private int counter =0;

    public void onCreate() {
        super.onCreate();

        AudioAttributes attribs = new AudioAttributes.Builder()
                .setUsage(AudioAttributes.USAGE_NOTIFICATION)
                .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                .build();

        sounds = new SoundPool.Builder()
                .setMaxStreams(1)
                .setAudioAttributes(attribs)
                .build();

        ids = new int[]{
                sounds.load(this, R.raw.hey, 1),
                sounds.load(this, R.raw.look, 1),
                sounds.load(this, R.raw.listen, 1),


        };
    }

    @Override
    public void onNotificationPosted(StatusBarNotification sbn){
        int soundId = ids[counter];
        sounds.play(soundId, 1f, 1f, 1, 0, 1f);
        counter = (counter + 1) % ids.length;
    }
}

