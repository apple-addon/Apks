package com.apple.android.music.figarometrics.events;

import N8.q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class EnterEvent extends Event {

    /* JADX INFO: compiled from: MusicApp */
    public enum EnterType {
        launch,
        link,
        taskSwitch
    }

    public EnterEvent(q qVar, String str, EnterType enterType) {
        super(Event.EventType.enter, qVar);
        this.eventData.put("type", enterType.name());
        if (str != null) {
            this.eventData.put("openUrl", str);
        }
    }
}
