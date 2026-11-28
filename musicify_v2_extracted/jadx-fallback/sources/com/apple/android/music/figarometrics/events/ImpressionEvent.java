package com.apple.android.music.figarometrics.events;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ImpressionEvent extends com.apple.android.music.figarometrics.events.Event {
    public ImpressionEvent(N8.q r2) {
            r1 = this;
            com.apple.android.music.figarometrics.events.Event$EventType r0 = com.apple.android.music.figarometrics.events.Event.EventType.impressions
            r1.<init>(r0, r2)
            N8.d r2 = r2.getMetricImpressionLogger()
            java.util.ArrayList r2 = r2.f()
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L1a
            java.util.HashMap<java.lang.String, java.lang.Object> r1 = r1.eventData
            java.lang.String r0 = "impressions"
            r1.put(r0, r2)
        L1a:
            return
    }

    public ImpressionEvent(N8.q r2, java.util.List<N8.c> r3) {
            r1 = this;
            com.apple.android.music.figarometrics.events.Event$EventType r0 = com.apple.android.music.figarometrics.events.Event.EventType.impressions
            r1.<init>(r0, r2)
            boolean r2 = r3.isEmpty()
            if (r2 != 0) goto L12
            java.util.HashMap<java.lang.String, java.lang.Object> r1 = r1.eventData
            java.lang.String r2 = "impressions"
            r1.put(r2, r3)
        L12:
            return
    }

    @Override // com.apple.android.music.figarometrics.events.Event
    public int getEventVersion() {
            r0 = this;
            r0 = 3
            return r0
    }
}
