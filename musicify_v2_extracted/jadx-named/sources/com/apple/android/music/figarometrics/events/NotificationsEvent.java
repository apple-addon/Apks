package com.apple.android.music.figarometrics.events;

import java.util.HashMap;
import p302O8.C4408b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class NotificationsEvent extends Event {

    /* JADX INFO: compiled from: MusicApp */
    public enum TargetType {
        notification,
        button
    }

    public NotificationsEvent(Event.EventType eventType, TargetType targetType, String str) {
        super(eventType);
        if (targetType != null) {
            this.eventData.put("targetType", targetType);
        }
        if (str != null) {
            HashMap<String, Object> mapM6744c = C4408b.m6744c(str);
            HashMap<String, Object> map = this.eventData;
            if (map != null) {
                map.putAll(mapM6744c);
            }
        }
    }

    @Override // com.apple.android.music.figarometrics.events.Event
    public int getEventVersion() {
        return 1;
    }
}
