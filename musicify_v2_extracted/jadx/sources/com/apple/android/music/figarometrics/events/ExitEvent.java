package com.apple.android.music.figarometrics.events;

import N8.q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ExitEvent extends Event {

    /* JADX INFO: compiled from: MusicApp */
    public enum ExitType {
        quit,
        taskSwitch
    }

    public ExitEvent(q qVar, ExitType exitType, String str) {
        super(Event.EventType.exit, qVar);
        this.eventData.put("type", exitType.name());
        if (str != null) {
            this.eventData.put("destinationUrl", str);
        }
    }
}
