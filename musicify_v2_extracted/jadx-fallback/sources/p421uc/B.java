package p421uc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class B implements p308oi.q<p135g3.k, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f76539a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f76540b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f76541c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Y2.e f76542d;

    public B(java.lang.String r1, java.lang.String r2, boolean r3, Y2.e r4) {
            r0 = this;
            r0.<init>()
            r0.f76539a = r1
            r0.f76540b = r2
            r0.f76541c = r3
            r0.f76542d = r4
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(p135g3.k r10, p506z0.InterfaceC6988n r11, java.lang.Integer r12) {
            r9 = this;
            g3.k r10 = (p135g3.k) r10
            r4 = r11
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Number r12 = (java.lang.Number) r12
            r12.intValue()
            java.lang.String r11 = "$this$Column"
            kotlin.jvm.internal.l.g(r10, r11)
            z0.E1 r10 = X2.j.f25516a
            java.lang.Object r10 = r4.y(r10)
            O1.h r10 = (O1.h) r10
            long r10 = r10.f14399a
            float r10 = O1.h.b(r10)
            float r11 = p302oc.b.f67337f
            int r10 = O1.f.a(r10, r11)
            r11 = 0
            r12 = 1
            if (r10 < 0) goto L29
            r10 = r12
            goto L2a
        L29:
            r10 = r11
        L2a:
            r0 = -727302261(0xffffffffd4a63f8b, float:-5.712245E12)
            r4.P(r0)
            if (r10 == 0) goto L8d
            X2.s$a r1 = X2.s.a.f25535a
            l3.f r10 = p302oc.c.f67361f
            z0.E1 r7 = X2.j.f25520e
            java.lang.Object r0 = r4.y(r7)
            f3.a r0 = (p114f3.a) r0
            m3.a r0 = r0.f57863t
            r8 = 4
            l3.f r2 = p302oc.c.a(r10, r0, r4, r8)
            java.lang.String r10 = r9.f76540b
            if (r10 == 0) goto L52
            boolean r0 = Gj.A.Q(r10)
            if (r0 == 0) goto L50
            goto L52
        L50:
            r3 = r12
            goto L54
        L52:
            r12 = 2
            goto L50
        L54:
            java.lang.String r0 = r9.f76539a
            r5 = 48
            r6 = 0
            p236l3.e.a(r0, r1, r2, r3, r4, r5, r6)
            r12 = -727291819(0xffffffffd4a66855, float:-5.71772E12)
            r4.P(r12)
            if (r10 == 0) goto L82
            boolean r10 = Gj.A.Q(r10)
            if (r10 == 0) goto L6b
            goto L82
        L6b:
            l3.f r10 = p302oc.c.f67362g
            java.lang.Object r12 = r4.y(r7)
            f3.a r12 = (p114f3.a) r12
            m3.a r12 = r12.f57849e
            l3.f r2 = p302oc.c.a(r10, r12, r4, r8)
            r5 = 3120(0xc30, float:4.372E-42)
            r6 = 0
            java.lang.String r0 = r9.f76540b
            r3 = 1
            p236l3.e.a(r0, r1, r2, r3, r4, r5, r6)
        L82:
            r4.J()
            float r10 = (float) r8
            X2.s r10 = p135g3.B.d(r1, r10)
            p135g3.D.a(r10, r4, r11)
        L8d:
            r4.J()
            Y2.e r10 = r9.f76542d
            boolean r9 = r9.f76541c
            r12 = 0
            p421uc.G.b(r9, r12, r10, r4, r11)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }
}
