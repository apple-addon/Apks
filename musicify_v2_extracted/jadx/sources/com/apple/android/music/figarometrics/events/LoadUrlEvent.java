package com.apple.android.music.figarometrics.events;

import java.util.HashMap;
import p321pb.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class LoadUrlEvent extends Event {
    private static final String CONNECTION_END_TIME = "connectionEndTime";
    private static final String CONNECTION_REUSED = "connectionReused";
    private static final String CONNECTION_START_TIME = "connectionStartTime";
    private static final String DOMAIN_LOOKUP_END_TIME = "domainLookupEndTime";
    private static final String DOMAIN_LOOKUP_START_TIME = "domainLookupStartTime";
    private static final String REQUEST_START_TIME = "requestStartTime";
    private static final String REQUEST_URL = "requestUrl";
    private static final String RESPONSE_END_TIME = "responseEndTime";
    private static final String RESPONSE_START_TIME = "responseStartTime";
    private static final String SECURE_CONNECTION_START_TIME = "secureConnectionStartTime";
    private static final String SERVICE_TIMING_APP = "appleTimingApp_ms";

    public LoadUrlEvent(a aVar) {
        super(Event.EventType.loadUrl);
        this.eventData.put(Event.TOPIC, "xp_amp_music_perf");
        this.eventData.put(REQUEST_URL, aVar.f68326a);
        this.eventData.put(CONNECTION_REUSED, Boolean.FALSE);
        this.eventData.put(DOMAIN_LOOKUP_START_TIME, Long.valueOf(aVar.f68330e));
        this.eventData.put(DOMAIN_LOOKUP_END_TIME, Long.valueOf(aVar.f68331f));
        this.eventData.put(CONNECTION_START_TIME, Long.valueOf(aVar.f68332g));
        this.eventData.put(CONNECTION_END_TIME, Long.valueOf(aVar.f68333h));
        this.eventData.put(SECURE_CONNECTION_START_TIME, Long.valueOf(aVar.f68334i));
        this.eventData.put(REQUEST_START_TIME, Long.valueOf(aVar.f68336k));
        this.eventData.put(RESPONSE_START_TIME, Long.valueOf(aVar.l));
        HashMap<String, Object> map = this.eventData;
        long j10 = aVar.f68337m;
        map.put(RESPONSE_END_TIME, Long.valueOf(j10));
        this.eventData.put(SERVICE_TIMING_APP, Long.valueOf(a.a(j10, aVar.f68329d)));
    }
}
