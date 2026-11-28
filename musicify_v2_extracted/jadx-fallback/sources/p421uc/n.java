package p421uc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class n implements p308oi.q<p135g3.k, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f76648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f76649b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f76650c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f76651d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Y2.e f76652e;

    public n(java.lang.String r1, java.lang.String r2, java.lang.String r3, boolean r4, Y2.e r5) {
            r0 = this;
            r0.<init>()
            r0.f76648a = r1
            r0.f76649b = r2
            r0.f76650c = r3
            r0.f76651d = r4
            r0.f76652e = r5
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
            r8 = -680862786(0xffffffffd76adbbe, float:-2.582295E14)
            r4.P(r8)
            X2.s$a r1 = X2.s.a.f25535a
            r8 = 0
            java.lang.String r0 = r7.f76648a
            if (r0 == 0) goto L33
            l3.f r9 = p302oc.c.f67363h
            z0.E1 r10 = X2.j.f25520e
            java.lang.Object r10 = r4.y(r10)
            f3.a r10 = (p114f3.a) r10
            m3.a r10 = r10.f57849e
            l3.f r2 = p302oc.c.a(r9, r10, r4, r8)
            r3 = 1
            r5 = 3120(0xc30, float:4.372E-42)
            r6 = 0
            p236l3.e.a(r0, r1, r2, r3, r4, r5, r6)
        L33:
            r4.J()
            l3.f r9 = p302oc.c.f67357b
            z0.E1 r10 = X2.j.f25520e
            java.lang.Object r0 = r4.y(r10)
            f3.a r0 = (p114f3.a) r0
            m3.a r0 = r0.f57863t
            l3.f r2 = p302oc.c.a(r9, r0, r4, r8)
            java.lang.String r9 = r7.f76650c
            if (r9 == 0) goto L54
            boolean r0 = Gj.A.Q(r9)
            if (r0 == 0) goto L51
            goto L54
        L51:
            r0 = 1
        L52:
            r3 = r0
            goto L56
        L54:
            r0 = 2
            goto L52
        L56:
            java.lang.String r0 = r7.f76649b
            r5 = 48
            r6 = 0
            p236l3.e.a(r0, r1, r2, r3, r4, r5, r6)
            r0 = -680838207(0xffffffffd76b3bc1, float:-2.5864187E14)
            r4.P(r0)
            if (r9 == 0) goto L84
            boolean r9 = Gj.A.Q(r9)
            if (r9 == 0) goto L6d
            goto L84
        L6d:
            l3.f r9 = p302oc.c.f67356a
            java.lang.Object r10 = r4.y(r10)
            f3.a r10 = (p114f3.a) r10
            m3.a r10 = r10.f57849e
            l3.f r2 = p302oc.c.a(r9, r10, r4, r8)
            r5 = 3120(0xc30, float:4.372E-42)
            r6 = 0
            java.lang.String r0 = r7.f76650c
            r3 = 1
            p236l3.e.a(r0, r1, r2, r3, r4, r5, r6)
        L84:
            r4.J()
            float r9 = p302oc.b.f67328X
            X2.s r9 = p135g3.B.d(r1, r9)
            p135g3.D.a(r9, r4, r8)
            Y2.e r9 = r7.f76652e
            boolean r7 = r7.f76651d
            r10 = 0
            p421uc.G.b(r7, r10, r9, r4, r8)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
