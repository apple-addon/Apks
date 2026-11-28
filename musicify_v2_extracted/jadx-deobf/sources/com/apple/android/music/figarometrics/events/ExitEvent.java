package com.apple.android.music.figarometrics.events;

import p282N8.InterfaceC3945q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ExitEvent extends Event {

    /* JADX INFO: compiled from: MusicApp */
    public enum ExitType {
        quit,
        taskSwitch
    }

    public ExitEvent(InterfaceC3945q interfaceC3945q, ExitType exitType, String str) {
        super(Event.EventType.exit, interfaceC3945q);
        this.eventData.put("type", exitType.name());
        if (str != null) {
            this.eventData.put("destinationUrl", str);
        }
    }
}
