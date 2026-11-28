package com.apple.android.music.commerce.jsinterface.listener;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface StoreEventsListener {
    android.content.Context getAppContext();

    void handleMessage(int r1, android.os.Bundle r2);

    void handleMessageInMainThread(int r1, android.os.Bundle r2);
}
