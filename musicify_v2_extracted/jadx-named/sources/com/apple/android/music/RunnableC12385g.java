package com.apple.android.music;

import com.apple.android.music.pushnotifications.PushNotificationsHandler;

/* JADX INFO: renamed from: com.apple.android.music.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC12385g implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        PushNotificationsHandler.showPendingDialogs();
    }
}
