package com.google.android.exoplayer2.audio;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e implements ThreadFactory {
    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return DefaultAudioSink.lambda$new$0(runnable);
    }
}
