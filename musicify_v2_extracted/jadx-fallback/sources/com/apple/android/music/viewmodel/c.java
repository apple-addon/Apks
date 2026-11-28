package com.apple.android.music.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface c {
    void notifyEvent(int r1);

    void notifyEvent(int r1, java.lang.Object r2);

    void notifyStickyEvent(int r1, java.lang.Object r2);

    void postEvent(int r1, java.lang.Object r2);

    void setAndNotifyAttributeChange(int r1, java.lang.Object r2);

    void setAndPostAttributeChange(int r1, java.lang.Object r2);
}
