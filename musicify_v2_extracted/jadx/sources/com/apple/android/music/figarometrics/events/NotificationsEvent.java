package com.apple.android.music.figarometrics.events;

import O8.b;
import java.util.HashMap;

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
            HashMap<String, Object> mapC = b.c(str);
            HashMap<String, Object> map = this.eventData;
            if (map != null) {
                map.putAll(mapC);
            }
        }
    }

    @Override // com.apple.android.music.figarometrics.events.Event
    public int getEventVersion() {
        return 1;
    }
}
