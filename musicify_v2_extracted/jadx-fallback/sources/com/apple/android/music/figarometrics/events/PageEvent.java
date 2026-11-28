package com.apple.android.music.figarometrics.events;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PageEvent extends com.apple.android.music.figarometrics.events.Event {
    private static java.util.LinkedList<java.lang.String> pageHistory;

    static {
            java.util.LinkedList r0 = new java.util.LinkedList
            r0.<init>()
            com.apple.android.music.figarometrics.events.PageEvent.pageHistory = r0
            return
    }

    public PageEvent(N8.q r3) {
            r2 = this;
            com.apple.android.music.figarometrics.events.Event$EventType r0 = com.apple.android.music.figarometrics.events.Event.EventType.page
            r2.<init>(r0, r3)
            java.util.HashMap<java.lang.String, java.lang.Object> r3 = r2.eventData
            java.util.LinkedList<java.lang.String> r0 = com.apple.android.music.figarometrics.events.PageEvent.pageHistory
            java.lang.Object[] r0 = r0.toArray()
            java.lang.String r1 = "pageHistory"
            r3.put(r1, r0)
            java.lang.String r3 = r2.getPage()
            r2.addPageHistory(r3)
            return
    }

    public void addPageHistory(java.lang.String r1) {
            r0 = this;
            java.util.LinkedList<java.lang.String> r0 = com.apple.android.music.figarometrics.events.PageEvent.pageHistory
            r0.addLast(r1)
            java.util.LinkedList<java.lang.String> r0 = com.apple.android.music.figarometrics.events.PageEvent.pageHistory
            int r0 = r0.size()
            r1 = 5
            if (r0 <= r1) goto L13
            java.util.LinkedList<java.lang.String> r0 = com.apple.android.music.figarometrics.events.PageEvent.pageHistory
            r0.removeFirst()
        L13:
            return
    }
}
