package com.apple.android.music.figarometrics.events;

import O8.b;
import android.os.Build;
import gk.r;
import java.util.HashMap;
import java.util.Objects;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class DownloadCompleteEvent extends NetworkEvent {
    private static final String TAG = "DownloadCompleteEvent";
    HashMap<String, Object> downloadData;

    public DownloadCompleteEvent(Object obj) {
        super(Event.EventType.downloadComplete);
        r rVar = b.f14797a;
        l.g(obj, "obj");
        gk.l lVarB = b.b(obj);
        Objects.toString(lVarB);
        this.downloadData = b.c(lVarB.toString());
    }

    @Override // com.apple.android.music.figarometrics.events.Event
    public HashMap<String, Object> getEventData() {
        HashMap<String, Object> eventData = super.getEventData();
        eventData.put(Event.TOPIC, "xp_amp_music_perf");
        eventData.putAll(this.downloadData);
        eventData.put("cores", Integer.valueOf(getNumberOfCores()));
        eventData.put("abi", Build.SUPPORTED_ABIS[0]);
        eventData.put("application-state", getApplicationState());
        eventData.put("device-state", getDeviceState());
        eventData.putAll(getNetworkCapabilities());
        return eventData;
    }
}
