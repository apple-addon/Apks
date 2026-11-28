package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class E1 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8040a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8041b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8042c;

    public /* synthetic */ E1(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f8040a = r2
            r0.f8041b = r1
            r0.f8042c = r3
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r2 = this;
            int r0 = r2.f8040a
            switch(r0) {
                case 0: goto L32;
                case 1: goto L19;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r2.f8041b
            L3.m r0 = (L3.m) r0
            java.lang.Object r2 = r2.f8042c
            L3.g r2 = (L3.g) r2
            L3.i$a r0 = r0.f11500c
            L3.i r0 = r0.f11476a
            M3.b r0 = r0.f11464b
            android.net.Uri r2 = r2.f11437m
            r0.q(r2)
            return
        L19:
            java.lang.Object r0 = r2.f8041b
            K3.q r0 = (K3.C1614q) r0
            java.lang.Object r2 = r2.f8042c
            I3.e r2 = (I3.C1284e) r2
            r0.getClass()
            monitor-enter(r2)
            monitor-exit(r2)
            androidx.media3.exoplayer.c$b r0 = r0.f10419b
            int r1 = C3.d0.f1720a
            androidx.media3.exoplayer.c r0 = r0.f31752a
            J3.a r0 = r0.f31743s
            r0.r(r2)
            return
        L32:
            java.lang.Object r0 = r2.f8041b
            Zf.v r0 = (Zf.v) r0
            java.lang.Object r2 = r2.f8042c
            Zf.q r2 = (Zf.q) r2
            java.lang.Object r0 = r0.f28391a
            boolean r0 = r0 instanceof Zf.b.C0323b
            if (r0 == 0) goto L44
            r0 = 0
            r2.cancel(r0)
        L44:
            return
    }
}
