package com.apple.android.music.figarometrics.events;

import android.os.Build;
import java.util.HashMap;
import java.util.Objects;
import kotlin.jvm.internal.C19981l;
import p302O8.C4408b;
import p660gk.AbstractC18817l;
import p660gk.C18823r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PlaybackSessionEvent extends NetworkEvent {
    private static final String TAG = "PlaybackSessionEvent";
    HashMap<String, Object> performanceData;

    public PlaybackSessionEvent(Object obj) {
        super(Event.EventType.playbackSession);
        C18823r c18823r = C4408b.f14986a;
        C19981l.m26525g(obj, "obj");
        AbstractC18817l abstractC18817lM6743b = C4408b.m6743b(obj);
        Objects.toString(abstractC18817lM6743b);
        this.performanceData = C4408b.m6744c(abstractC18817lM6743b.toString());
    }

    @Override // com.apple.android.music.figarometrics.events.Event
    public HashMap<String, Object> getEventData() {
        HashMap<String, Object> eventData = super.getEventData();
        eventData.put(Event.TOPIC, "xp_amp_music_perf");
        eventData.putAll(this.performanceData);
        eventData.put("cores", Integer.valueOf(getNumberOfCores()));
        eventData.put("abi", Build.SUPPORTED_ABIS[0]);
        eventData.put("application-state", getApplicationState());
        eventData.put("device-state", getDeviceState());
        eventData.putAll(getNetworkCapabilities());
        return eventData;
    }
}
