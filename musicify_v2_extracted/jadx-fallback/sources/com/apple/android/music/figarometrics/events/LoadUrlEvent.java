package com.apple.android.music.figarometrics.events;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class LoadUrlEvent extends com.apple.android.music.figarometrics.events.Event {
    private static final java.lang.String CONNECTION_END_TIME = "connectionEndTime";
    private static final java.lang.String CONNECTION_REUSED = "connectionReused";
    private static final java.lang.String CONNECTION_START_TIME = "connectionStartTime";
    private static final java.lang.String DOMAIN_LOOKUP_END_TIME = "domainLookupEndTime";
    private static final java.lang.String DOMAIN_LOOKUP_START_TIME = "domainLookupStartTime";
    private static final java.lang.String REQUEST_START_TIME = "requestStartTime";
    private static final java.lang.String REQUEST_URL = "requestUrl";
    private static final java.lang.String RESPONSE_END_TIME = "responseEndTime";
    private static final java.lang.String RESPONSE_START_TIME = "responseStartTime";
    private static final java.lang.String SECURE_CONNECTION_START_TIME = "secureConnectionStartTime";
    private static final java.lang.String SERVICE_TIMING_APP = "appleTimingApp_ms";

    public LoadUrlEvent(p321pb.a r6) {
            r5 = this;
            com.apple.android.music.figarometrics.events.Event$EventType r0 = com.apple.android.music.figarometrics.events.Event.EventType.loadUrl
            r5.<init>(r0)
            java.util.HashMap<java.lang.String, java.lang.Object> r0 = r5.eventData
            java.lang.String r1 = "topic"
            java.lang.String r2 = "xp_amp_music_perf"
            r0.put(r1, r2)
            java.util.HashMap<java.lang.String, java.lang.Object> r0 = r5.eventData
            java.lang.String r1 = r6.f68326a
            java.lang.String r2 = "requestUrl"
            r0.put(r2, r1)
            java.util.HashMap<java.lang.String, java.lang.Object> r0 = r5.eventData
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            java.lang.String r2 = "connectionReused"
            r0.put(r2, r1)
            java.util.HashMap<java.lang.String, java.lang.Object> r0 = r5.eventData
            long r1 = r6.f68330e
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            java.lang.String r2 = "domainLookupStartTime"
            r0.put(r2, r1)
            java.util.HashMap<java.lang.String, java.lang.Object> r0 = r5.eventData
            long r1 = r6.f68331f
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            java.lang.String r2 = "domainLookupEndTime"
            r0.put(r2, r1)
            java.util.HashMap<java.lang.String, java.lang.Object> r0 = r5.eventData
            long r1 = r6.f68332g
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            java.lang.String r2 = "connectionStartTime"
            r0.put(r2, r1)
            java.util.HashMap<java.lang.String, java.lang.Object> r0 = r5.eventData
            long r1 = r6.f68333h
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            java.lang.String r2 = "connectionEndTime"
            r0.put(r2, r1)
            java.util.HashMap<java.lang.String, java.lang.Object> r0 = r5.eventData
            long r1 = r6.f68334i
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            java.lang.String r2 = "secureConnectionStartTime"
            r0.put(r2, r1)
            java.util.HashMap<java.lang.String, java.lang.Object> r0 = r5.eventData
            long r1 = r6.f68336k
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            java.lang.String r2 = "requestStartTime"
            r0.put(r2, r1)
            java.util.HashMap<java.lang.String, java.lang.Object> r0 = r5.eventData
            long r1 = r6.l
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            java.lang.String r2 = "responseStartTime"
            r0.put(r2, r1)
            java.util.HashMap<java.lang.String, java.lang.Object> r0 = r5.eventData
            long r1 = r6.f68337m
            java.lang.Long r3 = java.lang.Long.valueOf(r1)
            java.lang.String r4 = "responseEndTime"
            r0.put(r4, r3)
            java.util.HashMap<java.lang.String, java.lang.Object> r5 = r5.eventData
            long r3 = r6.f68329d
            long r0 = p321pb.a.a(r1, r3)
            java.lang.Long r6 = java.lang.Long.valueOf(r0)
            java.lang.String r0 = "appleTimingApp_ms"
            r5.put(r0, r6)
            return
    }
}
