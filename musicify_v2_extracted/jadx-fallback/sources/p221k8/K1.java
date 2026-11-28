package p221k8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class K1 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f62043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f62044b;

    public /* synthetic */ K1(p506z0.InterfaceC7000t0 r1, int r2) {
            r0 = this;
            r0.f62043a = r2
            r0.f62044b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r5) {
            r4 = this;
            int r0 = r4.f62043a
            switch(r0) {
                case 0: goto Lf;
                default: goto L5;
            }
        L5:
            m1.A r5 = (p252m1.A) r5
            z0.t0 r4 = r4.f62044b
            r4.setValue(r5)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        Lf:
            O1.c r5 = (O1.c) r5
            java.lang.String r0 = "$this$offset"
            kotlin.jvm.internal.l.g(r5, r0)
            z0.t0 r4 = r4.f62044b
            java.lang.Object r4 = r4.getValue()
            U0.d r4 = (U0.d) r4
            float r4 = r4.f21748d
            int r4 = p347qi.a.b(r4)
            r5 = 0
            long r0 = (long) r5
            r5 = 32
            long r0 = r0 << r5
            long r4 = (long) r4
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r2
            long r4 = r4 | r0
            O1.j r0 = new O1.j
            r0.<init>(r4)
            return r0
    }
}
