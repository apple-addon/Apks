package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class I2 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8138b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8139c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8140d;

    public /* synthetic */ I2(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, int r4) {
            r0 = this;
            r0.f8137a = r4
            r0.f8138b = r1
            r0.f8139c = r2
            r0.f8140d = r3
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r4 = this;
            int r0 = r4.f8137a
            switch(r0) {
                case 0: goto L15;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r4.f8138b
            com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r0 = (com.google.android.exoplayer2.source.MediaSourceEventListener.EventDispatcher) r0
            java.lang.Object r1 = r4.f8139c
            com.google.android.exoplayer2.source.MediaSourceEventListener r1 = (com.google.android.exoplayer2.source.MediaSourceEventListener) r1
            java.lang.Object r4 = r4.f8140d
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r4 = (com.google.android.exoplayer2.source.MediaSource.MediaPeriodId) r4
            com.google.android.exoplayer2.source.MediaSourceEventListener.EventDispatcher.b(r0, r1, r4)
            return
        L15:
            java.lang.Object r0 = r4.f8138b
            J4.G2$b r0 = (J4.G2.b) r0
            J4.G2 r1 = r0.f8105b
            java.lang.Object r2 = r4.f8139c
            J4.q2$e r2 = (J4.C1452q2.e) r2
            boolean r3 = r1.o(r2)
            if (r3 == 0) goto L2e
            java.lang.Object r4 = r4.f8140d
            android.view.KeyEvent r4 = (android.view.KeyEvent) r4
            r2 = 0
            r1.b(r4, r2, r2)
            goto L42
        L2e:
            K4.B$b r4 = r2.f8957a
            r4.getClass()
            J4.a3 r1 = r1.f8084h
            r1.getClass()
            G8.r r2 = new G8.r
            r3 = 4
            r2.<init>(r1, r3)
            r3 = 1
            r1.F(r3, r2, r4, r3)
        L42:
            r4 = 0
            r0.f8104a = r4
            return
    }
}
