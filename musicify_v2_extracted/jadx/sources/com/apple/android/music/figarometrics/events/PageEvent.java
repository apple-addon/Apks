package com.apple.android.music.figarometrics.events;

import N8.q;
import java.util.LinkedList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PageEvent extends Event {
    private static LinkedList<String> pageHistory = new LinkedList<>();

    public PageEvent(q qVar) {
        super(Event.EventType.page, qVar);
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
