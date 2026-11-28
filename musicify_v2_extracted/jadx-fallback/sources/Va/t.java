package Va;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class t implements p308oi.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f23665a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f23666b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f23667c;

    public /* synthetic */ t(float r1, float r2, long r3) {
            r0 = this;
            r0.<init>()
            r0.f23665a = r1
            r0.f23666b = r2
            r0.f23667c = r3
            return
    }

    @Override // p308oi.q
    public final java.lang.Object invoke(java.lang.Object r7, java.lang.Object r8, java.lang.Object r9) {
            r6 = this;
            V0.X r7 = (V0.X) r7
            U0.f r8 = (U0.f) r8
            O1.n r9 = (O1.n) r9
            java.lang.String r0 = "$this$GenericShape"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "<unused var>"
            kotlin.jvm.internal.l.g(r9, r0)
            long r0 = r8.f21757a
            r9 = 32
            long r0 = r0 >> r9
            int r0 = (int) r0
            float r0 = java.lang.Float.intBitsToFloat(r0)
            r1 = 2
            float r1 = (float) r1
            float r0 = r0 / r1
            float r2 = r6.f23665a
            float r0 = r0 - r2
            long r2 = r8.f21757a
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r4
            int r8 = (int) r2
            float r8 = java.lang.Float.intBitsToFloat(r8)
            float r8 = r8 / r1
            float r1 = r6.f23666b
            float r8 = r8 - r1
            int r0 = java.lang.Float.floatToRawIntBits(r0)
            long r0 = (long) r0
            int r8 = java.lang.Float.floatToRawIntBits(r8)
            long r2 = (long) r8
            long r8 = r0 << r9
            long r0 = r2 & r4
            long r8 = r8 | r0
            long r0 = r6.f23667c
            U0.d r6 = L0.a.e(r8, r0)
            V0.X$a r8 = V0.X.a.CounterClockwise
            r7.G(r6, r8)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
