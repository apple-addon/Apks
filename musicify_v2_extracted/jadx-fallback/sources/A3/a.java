package A3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f161a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f162b;

    public /* synthetic */ a(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f161a = r2
            r0.f162b = r1
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r3 = this;
            java.lang.Object r0 = r3.f162b
            int r3 = r3.f161a
            switch(r3) {
                case 0: goto L39;
                case 1: goto L29;
                case 2: goto L1f;
                case 3: goto L15;
                case 4: goto Lf;
                default: goto L7;
            }
        L7:
            jb.j r0 = (p203jb.j) r0
            com.apple.android.music.storeapi.stores.BagInMemoryStore r3 = r0.f61053b
            r3.clear()
            return
        Lf:
            com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper$Callback r0 = (com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper.Callback) r0
            r0.onPrepared()
            return
        L15:
            int r3 = com.apple.android.music.commerce.activities.StoreBaseActivity.f39972n0
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            oi.l r0 = (p308oi.l) r0
            r0.invoke(r3)
            return
        L1f:
            X3.e$a r0 = (X3.C2711e.a) r0
            X3.e r3 = r0.f25591b
            X3.J$a r3 = r3.f25587h
            r3.a()
            return
        L29:
            J4.a3 r0 = (J4.C1373a3) r0
            J4.G2 r3 = r0.f8389f
            android.os.Handler r3 = r3.l
            A3.b r1 = new A3.b
            r2 = 1
            r1.<init>(r0, r2)
            C3.d0.S(r3, r1)
            return
        L39:
            A3.c r0 = (A3.c) r0
            android.content.Context r3 = r0.f165a
            A3.c$a r0 = r0.f166b
            r3.unregisterReceiver(r0)
            return
    }
}
