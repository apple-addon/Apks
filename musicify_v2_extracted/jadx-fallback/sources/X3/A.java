package X3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class A implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25549a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f25550b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f25551c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f25552d;

    public /* synthetic */ A(X3.I r2, java.lang.Object r3, long r4) {
            r1 = this;
            r0 = 0
            r1.f25549a = r0
            r1.<init>()
            r1.f25551c = r2
            r1.f25552d = r3
            r1.f25550b = r4
            return
    }

    public /* synthetic */ A(p443vg.z r2, long r3, java.lang.String r5) {
            r1 = this;
            r0 = 1
            r1.f25549a = r0
            r1.<init>()
            r1.f25551c = r2
            r1.f25550b = r3
            r1.f25552d = r5
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r4 = this;
            java.lang.Object r0 = r4.f25552d
            long r1 = r4.f25550b
            java.lang.Object r3 = r4.f25551c
            int r4 = r4.f25549a
            switch(r4) {
                case 0: goto L26;
                default: goto Lb;
            }
        Lb:
            vg.z r3 = (p443vg.z) r3
            vg.u r4 = r3.f77872h
            vg.D r3 = r4.f77850n
            if (r3 == 0) goto L1c
            java.util.concurrent.atomic.AtomicBoolean r3 = r3.f77756e
            boolean r3 = r3.get()
            if (r3 == 0) goto L1c
            goto L25
        L1c:
            xg.f r4 = r4.f77846i
            xg.d r4 = r4.f83866b
            java.lang.String r0 = (java.lang.String) r0
            r4.e(r1, r0)
        L25:
            return
        L26:
            X3.I r3 = (X3.I) r3
            r3.getClass()
            int r4 = C3.d0.f1720a
            androidx.media3.exoplayer.c$b r4 = r3.f25573b
            androidx.media3.exoplayer.c r4 = r4.f31752a
            J3.a r3 = r4.f31743s
            r3.s(r1, r0)
            android.view.Surface r1 = r4.f31703T
            if (r1 != r0) goto L47
            F9.b r0 = new F9.b
            r1 = 1
            r0.<init>(r1)
            r1 = 26
            C3.w<z3.F$c> r4 = r4.f31732m
            r4.f(r1, r0)
        L47:
            return
    }
}
