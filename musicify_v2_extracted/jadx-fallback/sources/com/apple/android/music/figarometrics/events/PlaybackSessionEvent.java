package com.apple.android.music.figarometrics.events;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PlaybackSessionEvent extends com.apple.android.music.figarometrics.events.NetworkEvent {
    private static final java.lang.String TAG = "PlaybackSessionEvent";
    java.util.HashMap<java.lang.String, java.lang.Object> performanceData;

    public PlaybackSessionEvent(java.lang.Object r2) {
            r1 = this;
            com.apple.android.music.figarometrics.events.Event$EventType r0 = com.apple.android.music.figarometrics.events.Event.EventType.playbackSession
            r1.<init>(r0)
            gk.r r0 = O8.b.f14797a
            java.lang.String r0 = "obj"
            kotlin.jvm.internal.l.g(r2, r0)
            gk.l r2 = O8.b.b(r2)
            java.util.Objects.toString(r2)
            java.lang.String r2 = r2.toString()
            java.util.HashMap r2 = O8.b.c(r2)
            r1.performanceData = r2
            return
    }

    @Override // com.apple.android.music.figarometrics.events.Event
    public java.util.HashMap<java.lang.String, java.lang.Object> getEventData() {
            r3 = this;
            java.util.HashMap r0 = super.getEventData()
            java.lang.String r1 = "topic"
            java.lang.String r2 = "xp_amp_music_perf"
            r0.put(r1, r2)
            java.util.HashMap<java.lang.String, java.lang.Object> r1 = r3.performanceData
            r0.putAll(r1)
            int r1 = r3.getNumberOfCores()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r2 = "cores"
            r0.put(r2, r1)
            java.lang.String[] r1 = android.os.Build.SUPPORTED_ABIS
            r2 = 0
            r1 = r1[r2]
            java.lang.String r2 = "abi"
            r0.put(r2, r1)
            java.lang.String r1 = "application-state"
            java.lang.String r2 = r3.getApplicationState()
            r0.put(r1, r2)
            java.lang.String r1 = "device-state"
            java.lang.String r2 = r3.getDeviceState()
            r0.put(r1, r2)
            java.util.Map r3 = r3.getNetworkCapabilities()
            r0.putAll(r3)
            return r0
    }
}
