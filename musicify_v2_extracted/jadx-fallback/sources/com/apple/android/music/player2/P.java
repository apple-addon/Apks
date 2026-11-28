package com.apple.android.music.player2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class P implements p308oi.a<kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player2.FullScreenVideoViewModel f47291a;

    public P(com.apple.android.music.player2.FullScreenVideoViewModel r1) {
            r0 = this;
            r0.<init>()
            r0.f47291a = r1
            return
    }

    @Override // p308oi.a
    public final kotlin.Unit invoke() {
            r5 = this;
            com.apple.android.music.player2.FullScreenVideoViewModel r5 = r5.f47291a
            J4.x r0 = r5.getMediaBrowser()
            if (r0 == 0) goto L1d
            long r1 = r0.getCurrentPosition()
            r3 = 10000(0x2710, float:1.4013E-41)
            long r3 = (long) r3
            long r1 = r1 - r3
            r3 = 0
            long r1 = java.lang.Math.max(r3, r1)
            r0.seekTo(r1)
            r0 = 1
            r5.setArePlayerControlsVisible(r0)
        L1d:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
