package com.apple.android.music.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class A0 extends Sh.b {
    @Override // p522zh.o
    public final void onError(java.lang.Throwable r1) {
            r0 = this;
            r1.toString()
            return
    }

    @Override // p522zh.o, Ve.g
    public final void onSuccess(java.lang.Object r1) {
            r0 = this;
            com.apple.android.medialibrary.results.SVMediaError r1 = (com.apple.android.medialibrary.results.SVMediaError) r1
            com.apple.android.medialibrary.results.SVMediaError$a r0 = r1.code()
            r0.toString()
            return
    }
}
