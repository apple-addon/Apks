package com.apple.android.music.figarometrics.events;

import java.util.LinkedList;
import p282N8.InterfaceC3945q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PageEvent extends Event {
    private static LinkedList<String> pageHistory = new LinkedList<>();

    public PageEvent(InterfaceC3945q interfaceC3945q) {
        super(Event.EventType.page, interfaceC3945q);
        this.eventData.put("pageHistory", pageHistory.toArray());
        addPageHistory(getPage());
    }

    public void addPageHistory(String str) {
        pageHistory.addLast(str);
        if (pageHistory.size() > 5) {
            pageHistory.removeFirst();
        }
    }
}
