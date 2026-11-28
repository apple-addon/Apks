package com.apple.android.music.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface c {
    void notifyEvent(int i10);

    void notifyEvent(int i10, Object obj);

    void notifyStickyEvent(int i10, Object obj);

    void postEvent(int i10, Object obj);

    void setAndNotifyAttributeChange(int i10, Object obj);

    void setAndPostAttributeChange(int i10, Object obj);
}
