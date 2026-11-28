package J4;

/* JADX INFO: renamed from: J4.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1399g implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8578a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8579b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8580c;

    public /* synthetic */ RunnableC1399g(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f8578a = r2
            r0.f8579b = r1
            r0.f8580c = r3
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r2 = this;
            int r0 = r2.f8578a
            switch(r0) {
                case 0: goto L11;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r2.f8579b
            com.google.android.exoplayer2.video.VideoRendererEventListener$EventDispatcher r0 = (com.google.android.exoplayer2.video.VideoRendererEventListener.EventDispatcher) r0
            java.lang.Object r2 = r2.f8580c
            com.google.android.exoplayer2.Format r2 = (com.google.android.exoplayer2.Format) r2
            com.google.android.exoplayer2.video.VideoRendererEventListener.EventDispatcher.g(r0, r2)
            return
        L11:
            java.lang.Object r0 = r2.f8579b
            J4.G2 r0 = (J4.G2) r0
            boolean r1 = r0.p()
            if (r1 == 0) goto L1c
            goto L23
        L1c:
            java.lang.Object r2 = r2.f8580c
            J4.q2$e r2 = (J4.C1452q2.e) r2
            r0.u(r2)
        L23:
            return
    }
}
