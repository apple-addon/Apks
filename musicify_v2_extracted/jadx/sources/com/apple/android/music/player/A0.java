package com.apple.android.music.player;

import com.apple.android.medialibrary.results.SVMediaError;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class A0 extends Sh.b {
    @Override // p522zh.o
    public final void onError(Throwable th2) {
        th2.toString();
    }

    @Override // p522zh.o, Ve.g
    public final void onSuccess(Object obj) {
        ((SVMediaError) obj).code().toString();
    }
}
