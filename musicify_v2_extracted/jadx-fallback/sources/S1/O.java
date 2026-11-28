package S1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class O extends kotlin.jvm.internal.n implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f19029b;

    public /* synthetic */ O(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f19028a = r2
            r0.f19029b = r1
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r3) {
            r2 = this;
            int r0 = r2.f19028a
            switch(r0) {
                case 0: goto L11;
                default: goto L5;
            }
        L5:
            w1.L r3 = (p447w1.L) r3
            java.lang.Object r2 = r2.f19029b
            U1.F r2 = (U1.F) r2
            U1.H.a(r3, r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L11:
            oi.a r3 = (p308oi.a) r3
            java.lang.Object r2 = r2.f19029b
            S1.L r2 = (S1.L) r2
            android.os.Handler r0 = r2.getHandler()
            if (r0 == 0) goto L22
            android.os.Looper r0 = r0.getLooper()
            goto L23
        L22:
            r0 = 0
        L23:
            android.os.Looper r1 = android.os.Looper.myLooper()
            if (r0 != r1) goto L2d
            r3.invoke()
            goto L3c
        L2d:
            android.os.Handler r2 = r2.getHandler()
            if (r2 == 0) goto L3c
            S1.N r0 = new S1.N
            r1 = 0
            r0.<init>(r3, r1)
            r2.post(r0)
        L3c:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
