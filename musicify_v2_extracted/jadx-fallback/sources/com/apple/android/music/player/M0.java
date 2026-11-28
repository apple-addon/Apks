package com.apple.android.music.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class M0 extends Sh.b {
    @Override // p522zh.o
    public final void onError(java.lang.Throwable r1) {
            r0 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r1, r0)
            com.apple.android.music.player.L0 r0 = com.apple.android.music.player.L0.f45981a
            r1.getMessage()
            return
    }

    @Override // p522zh.o, Ve.g
    public final void onSuccess(java.lang.Object r1) {
            r0 = this;
            com.apple.android.medialibrary.results.SVMediaError r1 = (com.apple.android.medialibrary.results.SVMediaError) r1
            java.lang.String r0 = "svMediaError"
            kotlin.jvm.internal.l.g(r1, r0)
            com.apple.android.music.player.L0 r0 = com.apple.android.music.player.L0.f45981a
            com.apple.android.medialibrary.results.SVMediaError$a r0 = r1.code()
            java.util.Objects.toString(r0)
            return
    }
}
