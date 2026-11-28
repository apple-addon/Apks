package com.apple.android.music.figarometrics.events;

import p282N8.InterfaceC3945q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class EnterEvent extends Event {

    /* JADX INFO: compiled from: MusicApp */
    public enum EnterType {
        launch,
        link,
        taskSwitch
    }

    public EnterEvent(InterfaceC3945q interfaceC3945q, String str, EnterType enterType) {
        super(Event.EventType.enter, interfaceC3945q);
        this.eventData.put("type", enterType.name());
        if (str != null) {
            this.eventData.put("openUrl", str);
        }
    }
}
