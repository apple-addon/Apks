package p421uc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class D implements p308oi.q<p135g3.k, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.ArrayList f76550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f76551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f76552c;

    public D(java.util.ArrayList r1, p506z0.InterfaceC7000t0 r2, p506z0.InterfaceC7000t0 r3) {
            r0 = this;
            r0.<init>()
            r0.f76550a = r1
            r0.f76551b = r2
            r0.f76552c = r3
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(p135g3.k r8, p506z0.InterfaceC6988n r9, java.lang.Integer r10) {
            r7 = this;
            g3.k r8 = (p135g3.k) r8
            r4 = r9
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Number r10 = (java.lang.Number) r10
            r10.intValue()
            java.lang.String r9 = "$this$Column"
            kotlin.jvm.internal.l.g(r8, r9)
            z0.E1 r8 = X2.j.f25517b
            java.lang.Object r8 = r4.y(r8)
            android.content.Context r8 = (android.content.Context) r8
            r9 = 2132017659(0x7f1401fb, float:1.9673603E38)
            java.lang.String r0 = r8.getString(r9)
            java.lang.String r8 = "getString(...)"
            kotlin.jvm.internal.l.f(r0, r8)
            X2.s$a r8 = X2.s.a.f25535a
            float r9 = p302oc.b.f67341j
            float r10 = p302oc.b.f67348r
            float r10 = r10 + r9
            float r1 = p302oc.b.f67329Y
            float r2 = p302oc.b.f67330Z
            X2.s r1 = p135g3.t.c(r8, r9, r1, r10, r2)
            l3.f r8 = p302oc.c.f67363h
            z0.E1 r9 = X2.j.f25520e
            java.lang.Object r9 = r4.y(r9)
            f3.a r9 = (p114f3.a) r9
            m3.a r9 = r9.f57849e
            r10 = 4
            l3.f r2 = p302oc.c.a(r8, r9, r4, r10)
            r3 = 1
            r5 = 3072(0xc00, float:4.305E-42)
            r6 = 0
            p236l3.e.a(r0, r1, r2, r3, r4, r5, r6)
            java.util.ArrayList r8 = r7.f76550a
            if (r8 != 0) goto L4f
            goto L72
        L4f:
            z0.t0 r9 = r7.f76551b
            java.lang.Object r9 = r9.getValue()
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            z0.t0 r7 = r7.f76552c
            java.lang.Object r7 = r7.getValue()
            mc.O$d r7 = (mc.O.d) r7
            java.lang.String r7 = r7.f65286c
            java.util.List r0 = p421uc.G.j(r8, r9, r7)
            H0.h r3 = p421uc.C6293a.f76582c
            r1 = 0
            r5 = 24576(0x6000, float:3.4438E-41)
            r2 = 0
            p322pc.c0.a(r0, r1, r2, r3, r4, r5)
        L72:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
