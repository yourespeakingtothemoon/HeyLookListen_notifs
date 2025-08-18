package com.example.heylooklistennotificationmanager;

import android.media.SoundPool;
import android.media.AudioAttributes;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;


public class NaviService extends NotificationListenerService {
    private SoundPool sounds;
    private int[] ids;
    private int counter = 0;

    //private String prevKey;
    private Map<String, String> lastContentByApp = new HashMap<>();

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
    public void onNotificationPosted(StatusBarNotification sbn) {
        if (sbn.isOngoing()) return;
        String app = sbn.getPackageName();
        String text = Objects.toString(sbn.getNotification().extras.getCharSequence("android.text"), "");
        String lastText = lastContentByApp.get(app);
        if (Objects.equals(text, lastText)) return;
        lastContentByApp.put(app, text);
        soundHandler();
    }

    private void soundHandler(){
        new android.os.Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                int soundId = ids[counter];
                sounds.play(soundId, 1f, 1f, 1, 0, 1f);
                counter = (counter + 1) % ids.length;
            }
        }, 500);

      //  int soundId = ids[counter];
      //  sounds.play(soundId, 1f, 1f, 1, 0, 1f);
      //  counter = (counter + 1) % ids.length;
    }

    public String getPrevKey() {
        return prevKey;
    }

    public void setPrevKey(String prevKey) {
        this.prevKey = prevKey;
    }
}


