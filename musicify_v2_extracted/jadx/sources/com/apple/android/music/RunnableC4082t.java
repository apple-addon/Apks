package com.apple.android.music;

import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;

/* JADX INFO: renamed from: com.apple.android.music.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC4082t implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        MediaApiRepositoryHolder.INSTANCE.clearBlocking();
    }
}
