package Va;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class x implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23695a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC6995q0 f23696b;

    public /* synthetic */ x(p506z0.InterfaceC6995q0 r1, int r2) {
            r0 = this;
            r0.f23695a = r2
            r0.f23696b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r10) {
            r9 = this;
            int r0 = r9.f23695a
            switch(r0) {
                case 0: goto L67;
                default: goto L5;
            }
        L5:
            r1 = r10
            X0.e r1 = (X0.e) r1
            java.lang.String r10 = "$this$Canvas"
            kotlin.jvm.internal.l.g(r1, r10)
            long r2 = V0.C2558y.f23307e
            V0.y r10 = new V0.y
            r10.<init>(r2)
            long r2 = V0.C2558y.f23310h
            V0.y r0 = new V0.y
            r0.<init>(r2)
            V0.y r4 = new V0.y
            r4.<init>(r2)
            V0.y[] r10 = new V0.C2558y[]{r10, r0, r4}
            java.util.List r10 = p042bi.o.t(r10)
            r2 = 0
            r0 = 0
            r4 = 14
            V0.Z r2 = V0.AbstractC2555v.a.e(r0, r4, r2, r10)
            z0.q0 r9 = r9.f23696b
            float r10 = r9.a()
            r0 = 4
            float r0 = (float) r0
            float r3 = r10 / r0
            float r10 = r9.a()
            r0 = 2
            float r0 = (float) r0
            float r10 = r10 / r0
            float r9 = r9.a()
            float r9 = r9 / r0
            int r10 = java.lang.Float.floatToRawIntBits(r10)
            long r4 = (long) r10
            int r9 = java.lang.Float.floatToRawIntBits(r9)
            long r9 = (long) r9
            r0 = 32
            long r4 = r4 << r0
            r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r9 = r9 & r6
            long r4 = r4 | r9
            X0.i r6 = X0.i.f25382a
            r8 = 40
            r7 = 15
            X0.e.M1(r1, r2, r3, r4, r6, r7, r8)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L67:
            m1.A r10 = (p252m1.A) r10
            java.lang.String r0 = "coordinates"
            kotlin.jvm.internal.l.g(r10, r0)
            r0 = 0
            long r0 = r10.I(r0)
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            int r10 = (int) r0
            float r10 = java.lang.Float.intBitsToFloat(r10)
            z0.q0 r9 = r9.f23696b
            r9.o(r10)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }
}
