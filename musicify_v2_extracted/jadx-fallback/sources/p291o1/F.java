package p291o1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class F extends kotlin.jvm.internal.n implements p308oi.a<kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p291o1.E f66514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.F<p447w1.C6562q> f66515b;

    public F(p291o1.E r1, kotlin.jvm.internal.F<p447w1.C6562q> r2) {
            r0 = this;
            r0.f66514a = r1
            r0.f66515b = r2
            r1 = 0
            r0.<init>(r1)
            return
    }

    @Override // p308oi.a
    public final kotlin.Unit invoke() {
            r9 = this;
            o1.E r0 = r9.f66514a
            o1.b0 r0 = r0.f66494i0
            O0.i$c r1 = r0.f66680f
            int r1 = r1.f14370d
            r1 = r1 & 8
            if (r1 == 0) goto L88
            o1.I0 r0 = r0.f66679e
        Le:
            if (r0 == 0) goto L88
            int r1 = r0.f14369c
            r1 = r1 & 8
            if (r1 == 0) goto L85
            r1 = 0
            r2 = r0
            r3 = r1
        L19:
            if (r2 == 0) goto L85
            boolean r4 = r2 instanceof p291o1.G0
            r5 = 1
            if (r4 == 0) goto L47
            o1.G0 r2 = (p291o1.G0) r2
            boolean r4 = r2.T()
            kotlin.jvm.internal.F<w1.q> r6 = r9.f66515b
            if (r4 == 0) goto L33
            w1.q r4 = new w1.q
            r4.<init>()
            r6.f62969a = r4
            r4.f80181d = r5
        L33:
            boolean r4 = r2.X1()
            if (r4 == 0) goto L3f
            T r4 = r6.f62969a
            w1.q r4 = (p447w1.C6562q) r4
            r4.f80180c = r5
        L3f:
            T r4 = r6.f62969a
            w1.L r4 = (p447w1.L) r4
            r2.I0(r4)
            goto L80
        L47:
            int r4 = r2.f14369c
            r4 = r4 & 8
            if (r4 == 0) goto L80
            boolean r4 = r2 instanceof p291o1.AbstractC5575m
            if (r4 == 0) goto L80
            r4 = r2
            o1.m r4 = (p291o1.AbstractC5575m) r4
            O0.i$c r4 = r4.f66782M
            r6 = 0
            r7 = r6
        L58:
            if (r4 == 0) goto L7d
            int r8 = r4.f14369c
            r8 = r8 & 8
            if (r8 == 0) goto L7a
            int r7 = r7 + 1
            if (r7 != r5) goto L66
            r2 = r4
            goto L7a
        L66:
            if (r3 != 0) goto L71
            B0.c r3 = new B0.c
            r8 = 16
            O0.i$c[] r8 = new O0.i.c[r8]
            r3.<init>(r6, r8)
        L71:
            if (r2 == 0) goto L77
            r3.e(r2)
            r2 = r1
        L77:
            r3.e(r4)
        L7a:
            O0.i$c r4 = r4.f14372f
            goto L58
        L7d:
            if (r7 != r5) goto L80
            goto L19
        L80:
            O0.i$c r2 = p291o1.C5571k.b(r3)
            goto L19
        L85:
            O0.i$c r0 = r0.f14371e
            goto Le
        L88:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }
}
