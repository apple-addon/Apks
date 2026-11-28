package com.apple.android.music.figarometrics.events;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class CarPlaybackEvent extends com.apple.android.music.figarometrics.events.Event {
    public static final java.lang.String AUTOMOTIVE_OS = "Android Automotive OS";
    public static final java.lang.String CLIENT_ID = "clientId";
    public static final java.lang.String KEY_ACTION_CONTEXT = "actionContext";
    public static final java.lang.String KEY_DSID = "dsId";
    public static final java.lang.String KEY_HARDWARE_BRAND = "hardwareBrand";
    public static final java.lang.String KEY_HARDWARE_FAMILY = "hardwareFamily";
    public static final java.lang.String KEY_HARDWARE_MODEL = "hardwareModel";
    public static final java.lang.String KEY_PLAYBACK_DURATION = "playbackDuration";
    public static final java.lang.String KEY_PLAYBACK_END_TIME = "playbackEndTime";
    public static final java.lang.String KEY_PLAYBACK_START_TIME = "playbackStartTime";
    public static final java.lang.String KEY_PLAY_COUNT = "playCount";
    public static final java.lang.String KEY_RANGE_END_TIME = "rangeEndTime";
    public static final java.lang.String KEY_RANGE_START_TIME = "rangeStartTime";
    public static final java.lang.String KEY_TIMEZONE_OFFSET = "timezoneOffset";
    public static final java.lang.String KEY_TOTAL_DURATION = "totalDuration";
    public static final java.lang.String KEY_VEHICLE_MANUFACTURER = "vehicleManufacturer";
    public static final java.lang.String SEGMENT = "aaos_play_summary";
    public static final java.lang.String TOPIC = "xp_ase_music";

    public CarPlaybackEvent(long r4, long r6, long r8) {
            r3 = this;
            com.apple.android.music.figarometrics.events.Event$EventType r0 = com.apple.android.music.figarometrics.events.Event.EventType.playsSummary
            r3.<init>(r0)
            java.util.HashMap<java.lang.String, java.lang.Object> r0 = r3.eventData
            java.lang.String r1 = "topic"
            java.lang.String r2 = "xp_ase_music"
            r0.put(r1, r2)
            java.util.HashMap<java.lang.String, java.lang.Object> r0 = r3.eventData
            java.lang.String r1 = "segment"
            java.lang.String r2 = "aaos_play_summary"
            r0.put(r1, r2)
            java.util.HashMap<java.lang.String, java.lang.Object> r0 = r3.eventData
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            java.lang.String r5 = "playbackStartTime"
            r0.put(r5, r4)
            java.util.HashMap<java.lang.String, java.lang.Object> r4 = r3.eventData
            long r5 = r3.getDeResDay(r6)
            java.lang.Long r5 = java.lang.Long.valueOf(r5)
            java.lang.String r6 = "playbackEndTime"
            r4.put(r6, r5)
            java.util.HashMap<java.lang.String, java.lang.Object> r3 = r3.eventData
            java.lang.Long r4 = java.lang.Long.valueOf(r8)
            java.lang.String r5 = "playbackDuration"
            r3.put(r5, r4)
            return
    }

    private long getDeResDay(long r1) {
            r0 = this;
            java.util.Calendar r0 = java.util.Calendar.getInstance()
            r0.setTimeInMillis(r1)
            r1 = 11
            r2 = 0
            r0.set(r1, r2)
            r1 = 12
            r0.set(r1, r2)
            r1 = 13
            r0.set(r1, r2)
            r1 = 14
            r0.set(r1, r2)
            long r0 = r0.getTimeInMillis()
            return r0
    }
}
