package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class U0 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f8284b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8285c;

    public /* synthetic */ U0(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f8283a = r2
            r0.f8285c = r3
            r0.f8284b = r1
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r6 = this;
            int r0 = r6.f8284b
            java.lang.Object r1 = r6.f8285c
            r2 = 0
            int r6 = r6.f8283a
            switch(r6) {
                case 0: goto L4b;
                default: goto La;
            }
        La:
            K3.q r1 = (K3.C1614q) r1
            r1.getClass()
            int r6 = C3.d0.f1720a
            androidx.media3.exoplayer.c$b r6 = r1.f10419b
            androidx.media3.exoplayer.c r6 = r6.f31752a
            C3.f<java.lang.Integer> r6 = r6.f31686C
            I3.N r1 = new I3.N
            r1.<init>(r0)
            r6.getClass()
            android.os.Looper r3 = android.os.Looper.myLooper()
            C3.t r4 = r6.f1742b
            android.os.Looper r4 = r4.getLooper()
            r5 = 1
            if (r3 != r4) goto L2e
            r3 = r5
            goto L2f
        L2e:
            r3 = r2
        L2f:
            F3.m.y(r3)
            int r3 = r6.f1746f
            int r3 = r3 + r5
            r6.f1746f = r3
            C3.d r3 = new C3.d
            r3.<init>(r6, r2, r1)
            r6.a(r3)
            T r1 = r6.f1744d
            java.lang.Integer r1 = (java.lang.Integer) r1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r6.b(r0)
            return
        L4b:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r0)
            J4.e1 r1 = (J4.C1391e1) r1
            F.b<java.lang.Integer> r3 = r1.f8507k
            r3.remove(r6)
            android.util.SparseArray<J4.B$c> r6 = r1.l
            r6.delete(r0)
            J4.w4 r6 = r1.f8509n
            if (r6 == 0) goto L7a
            J4.w4$a r6 = r6.f9097a
            int r6 = r6.y()
            r0 = 5
            if (r6 >= r0) goto L7a
            boolean r6 = r3.isEmpty()
            if (r6 == 0) goto L7a
            android.os.Handler r6 = r1.f8508m
            J4.Z0 r0 = new J4.Z0
            r0.<init>(r1, r2)
            r1 = 500(0x1f4, double:2.47E-321)
            r6.postDelayed(r0, r1)
        L7a:
            return
    }
}
