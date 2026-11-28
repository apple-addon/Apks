package com.apple.android.music.figarometrics.events;

import N8.c;
import N8.q;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ImpressionEvent extends Event {
    public ImpressionEvent(q qVar) {
        super(Event.EventType.impressions, qVar);
        ArrayList arrayListF = qVar.getMetricImpressionLogger().f();
        if (arrayListF.isEmpty()) {
            return;
        }
        this.eventData.put("impressions", arrayListF);
    }

    @Override // com.apple.android.music.figarometrics.events.Event
    public int getEventVersion() {
        return 3;
    }

    public ImpressionEvent(q qVar, List<c> list) {
        super(Event.EventType.impressions, qVar);
        if (list.isEmpty()) {
            return;
        }
        this.eventData.put("impressions", list);
    }
}
