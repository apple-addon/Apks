package com.apple.android.music.figarometrics.events;

import java.util.ArrayList;
import java.util.List;
import p282N8.C3931c;
import p282N8.InterfaceC3945q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ImpressionEvent extends Event {
    public ImpressionEvent(InterfaceC3945q interfaceC3945q) {
        super(Event.EventType.impressions, interfaceC3945q);
        ArrayList arrayListMo6033f = interfaceC3945q.getMetricImpressionLogger().mo6033f();
        if (arrayListMo6033f.isEmpty()) {
            return;
        }
        this.eventData.put("impressions", arrayListMo6033f);
    }

    @Override // com.apple.android.music.figarometrics.events.Event
    public int getEventVersion() {
        return 3;
    }

    public ImpressionEvent(InterfaceC3945q interfaceC3945q, List<C3931c> list) {
        super(Event.EventType.impressions, interfaceC3945q);
        if (list.isEmpty()) {
            return;
        }
        this.eventData.put("impressions", list);
    }
}
