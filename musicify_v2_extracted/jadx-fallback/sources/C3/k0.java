package C3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k0 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f1773b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f1774c;

    public /* synthetic */ k0(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f1772a = r2
            r0.f1773b = r1
            r0.f1774c = r3
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r4 = this;
            int r0 = r4.f1772a
            switch(r0) {
                case 0: goto L1f;
                case 1: goto L11;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r4.f1773b
            com.google.android.exoplayer2.audio.AudioRendererEventListener$EventDispatcher r0 = (com.google.android.exoplayer2.audio.AudioRendererEventListener.EventDispatcher) r0
            java.lang.Object r4 = r4.f1774c
            com.google.android.exoplayer2.decoder.DecoderCounters r4 = (com.google.android.exoplayer2.decoder.DecoderCounters) r4
            com.google.android.exoplayer2.audio.AudioRendererEventListener.EventDispatcher.g(r0, r4)
            return
        L11:
            java.lang.Object r0 = r4.f1773b
            J4.i4 r0 = (J4.i4) r0
            J4.k<android.os.IBinder> r0 = r0.f8626h
            java.lang.Object r4 = r4.f1774c
            J4.q2$e r4 = (J4.C1452q2.e) r4
            r0.d(r4)
            return
        L1f:
            java.lang.Object r0 = r4.f1773b
            C3.n0 r0 = (C3.n0) r0
            C3.n0$a r0 = r0.f1791a
            r0.getClass()
            java.lang.Object r4 = r4.f1774c
            java.util.concurrent.atomic.AtomicBoolean r4 = (java.util.concurrent.atomic.AtomicBoolean) r4
            boolean r1 = r4.get()
            if (r1 == 0) goto L42
            java.lang.Thread r1 = new java.lang.Thread
            C3.m0 r2 = new C3.m0
            r3 = 0
            r2.<init>(r0, r3, r4)
            java.lang.String r4 = "ExoPlayer:WifiLockManager"
            r1.<init>(r2, r4)
            r1.start()
        L42:
            return
    }
}
