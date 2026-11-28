package p466x0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B0 implements p308oi.q<O0.i, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ I.C0.d f82471a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f82472b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p507z1.X f82473c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> f82474d;

    public B0(I.C0.d r1, long r2, p507z1.X r4, p308oi.p r5) {
            r0 = this;
            r0.<init>()
            r0.f82471a = r1
            r0.f82472b = r2
            r0.f82473c = r4
            r0.f82474d = r5
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(O0.i r7, p506z0.InterfaceC6988n r8, java.lang.Integer r9) {
            r6 = this;
            O0.i r7 = (O0.i) r7
            r4 = r8
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Number r9 = (java.lang.Number) r9
            int r8 = r9.intValue()
            r9 = r8 & 6
            if (r9 != 0) goto L19
            boolean r9 = r4.O(r7)
            if (r9 == 0) goto L17
            r9 = 4
            goto L18
        L17:
            r9 = 2
        L18:
            r8 = r8 | r9
        L19:
            r9 = r8 & 19
            r0 = 18
            r1 = 0
            r2 = 1
            if (r9 == r0) goto L23
            r9 = r2
            goto L24
        L23:
            r9 = r1
        L24:
            r8 = r8 & r2
            boolean r8 = r4.s(r8, r9)
            if (r8 == 0) goto Lb4
            I.C0$d r8 = r6.f82471a
            boolean r9 = r4.O(r8)
            java.lang.Object r0 = r4.A()
            if (r9 != 0) goto L3b
            z0.n$a$a r9 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != r9) goto L44
        L3b:
            Sa.J r0 = new Sa.J
            r9 = 7
            r0.<init>(r8, r9)
            r4.t(r0)
        L44:
            oi.l r0 = (p308oi.l) r0
            O0.i r7 = V0.L.a(r7, r0)
            O0.e r8 = O0.c.a.f14339a
            m1.a0 r8 = S.C2076l.d(r8, r1)
            int r9 = r4.K()
            z0.J0 r0 = r4.q()
            O0.i r7 = O0.h.c(r7, r4)
            o1.g$a r1 = p291o1.InterfaceC5563g.f66765I
            r1.getClass()
            o1.E$a r1 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r2 = r4.k()
            if (r2 == 0) goto Laf
            r4.G()
            boolean r2 = r4.g()
            if (r2 == 0) goto L76
            r4.H(r1)
            goto L79
        L76:
            r4.r()
        L79:
            o1.g$a$c r1 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r8, r1, r4)
            o1.g$a$e r8 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r0, r8, r4)
            o1.g$a$b r8 = p291o1.InterfaceC5563g.a.f66772g
            boolean r0 = r4.g()
            if (r0 != 0) goto L99
            java.lang.Object r0 = r4.A()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r9)
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L9c
        L99:
            F9.f.d(r9, r4, r9, r8)
        L9c:
            o1.g$a$d r8 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r7, r8, r4)
            z1.X r2 = r6.f82473c
            long r0 = r6.f82472b
            oi.p<z0.n, java.lang.Integer, kotlin.Unit> r3 = r6.f82474d
            r5 = 0
            p466x0.G0.b(r0, r2, r3, r4, r5)
            r4.u()
            goto Lb7
        Laf:
            Nj.K.g()
            r6 = 0
            throw r6
        Lb4:
            r4.I()
        Lb7:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
