package com.apple.android.music.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PLSkipViewModel extends androidx.lifecycle.AndroidViewModel {
    private boolean skipEvent;

    public PLSkipViewModel(android.app.Application r1) {
            r0 = this;
            r0.<init>(r1)
            r1 = 0
            r0.skipEvent = r1
            return
    }

    public boolean isSkipEvent() {
            r0 = this;
            boolean r0 = r0.skipEvent
            return r0
    }

    public void setSkipEvent(boolean r1) {
            r0 = this;
            r0.skipEvent = r1
            return
    }
}
