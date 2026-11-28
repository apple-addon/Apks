package com.apple.android.music.figarometrics.events;

import java.util.HashMap;
import p816pb.C21569a;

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

    public LoadUrlEvent(C21569a c21569a) {
        super(Event.EventType.loadUrl);
        this.eventData.put(Event.TOPIC, "xp_amp_music_perf");
        this.eventData.put(REQUEST_URL, c21569a.f70014a);
        this.eventData.put(CONNECTION_REUSED, Boolean.FALSE);
        this.eventData.put(DOMAIN_LOOKUP_START_TIME, Long.valueOf(c21569a.f70018e));
        this.eventData.put(DOMAIN_LOOKUP_END_TIME, Long.valueOf(c21569a.f70019f));
        this.eventData.put(CONNECTION_START_TIME, Long.valueOf(c21569a.f70020g));
        this.eventData.put(CONNECTION_END_TIME, Long.valueOf(c21569a.f70021h));
        this.eventData.put(SECURE_CONNECTION_START_TIME, Long.valueOf(c21569a.f70022i));
        this.eventData.put(REQUEST_START_TIME, Long.valueOf(c21569a.f70024k));
        this.eventData.put(RESPONSE_START_TIME, Long.valueOf(c21569a.f70025l));
        HashMap<String, Object> map = this.eventData;
        long j10 = c21569a.f70026m;
        map.put(RESPONSE_END_TIME, Long.valueOf(j10));
        this.eventData.put(SERVICE_TIMING_APP, Long.valueOf(C21569a.m28264a(j10, c21569a.f70017d)));
    }
}
