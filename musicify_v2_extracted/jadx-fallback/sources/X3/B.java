package X3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class B implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f25554b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f25555c;

    public /* synthetic */ B(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f25553a = r2
            r0.f25554b = r1
            r0.f25555c = r3
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r2 = this;
            java.lang.Object r0 = r2.f25555c
            java.lang.Object r1 = r2.f25554b
            int r2 = r2.f25553a
            switch(r2) {
                case 0: goto L1d;
                case 1: goto L11;
                default: goto L9;
            }
        L9:
            com.google.android.exoplayer2.video.VideoRendererEventListener$EventDispatcher r1 = (com.google.android.exoplayer2.video.VideoRendererEventListener.EventDispatcher) r1
            com.google.android.exoplayer2.decoder.DecoderCounters r0 = (com.google.android.exoplayer2.decoder.DecoderCounters) r0
            com.google.android.exoplayer2.video.VideoRendererEventListener.EventDispatcher.a(r1, r0)
            return
        L11:
            androidx.media3.exoplayer.drm.j$a r1 = (androidx.media3.exoplayer.drm.j.a) r1
            int r2 = r1.f31941a
            R3.v$b r1 = r1.f31942b
            androidx.media3.exoplayer.drm.j r0 = (androidx.media3.exoplayer.drm.j) r0
            r0.onDrmSessionReleased(r2, r1)
            return
        L1d:
            X3.I r1 = (X3.I) r1
            r1.getClass()
            int r2 = C3.d0.f1720a
            java.lang.Exception r0 = (java.lang.Exception) r0
            androidx.media3.exoplayer.c$b r2 = r1.f25573b
            androidx.media3.exoplayer.c r2 = r2.f31752a
            J3.a r2 = r2.f31743s
            r2.q(r0)
            return
    }
}
