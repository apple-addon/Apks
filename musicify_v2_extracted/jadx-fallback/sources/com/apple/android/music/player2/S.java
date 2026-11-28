package com.apple.android.music.player2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class S implements p308oi.a<kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player2.FullScreenVideoViewModel f47293a;

    public S(com.apple.android.music.player2.FullScreenVideoViewModel r1) {
            r0 = this;
            r0.<init>()
            r0.f47293a = r1
            return
    }

    @Override // p308oi.a
    public final kotlin.Unit invoke() {
            r8 = this;
            com.apple.android.music.player2.FullScreenVideoViewModel r8 = r8.f47293a
            J4.x r0 = r8.getMediaBrowser()
            if (r0 == 0) goto L26
            long r1 = r0.getCurrentPosition()
            long r3 = r0.getDuration()
            r5 = 0
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 >= 0) goto L17
            r3 = r5
        L17:
            r5 = 10000(0x2710, float:1.4013E-41)
            long r5 = (long) r5
            long r1 = r1 + r5
            long r1 = java.lang.Math.min(r1, r3)
            r0.seekTo(r1)
            r0 = 1
            r8.setArePlayerControlsVisible(r0)
        L26:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}
