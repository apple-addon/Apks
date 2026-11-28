package p378s7;

/* JADX INFO: renamed from: s7.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6291j implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f75379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f75380b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<java.lang.String, kotlin.Unit> f75381c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f75382d;

    public C6291j(java.lang.String r1, boolean r2, p308oi.l<? super java.lang.String, kotlin.Unit> r3, long r4) {
            r0 = this;
            r0.<init>()
            r0.f75379a = r1
            r0.f75380b = r2
            r0.f75381c = r3
            r0.f75382d = r4
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r13, java.lang.Integer r14) {
            r12 = this;
            r5 = r13
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Number r14 = (java.lang.Number) r14
            int r13 = r14.intValue()
            r13 = r13 & 3
            r14 = 2
            if (r13 != r14) goto L1a
            boolean r13 = r5.j()
            if (r13 != 0) goto L15
            goto L1a
        L15:
            r5.I()
            goto Lca
        L1a:
            java.lang.String r13 = r12.f75379a
            int r13 = r13.length()
            if (r13 <= 0) goto Lca
            O0.e r13 = O0.c.a.f14343e
            O0.i$a r14 = O0.i.a.f14365a
            boolean r0 = r12.f75380b
            if (r0 == 0) goto L30
            r0 = 1065353216(0x3f800000, float:1.0)
            O0.i r14 = S.C2062f1.c(r14, r0)
        L30:
            r6 = r14
            r14 = 805593474(0x30046182, float:4.8159887E-10)
            r5.P(r14)
            oi.l<java.lang.String, kotlin.Unit> r14 = r12.f75381c
            boolean r0 = r5.O(r14)
            java.lang.Object r1 = r5.A()
            if (r0 != 0) goto L47
            z0.n$a$a r0 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != r0) goto L51
        L47:
            Ck.e0 r1 = new Ck.e0
            r0 = 13
            r1.<init>(r14, r0)
            r5.t(r1)
        L51:
            r10 = r1
            oi.a r10 = (p308oi.a) r10
            r5.J()
            r8 = 0
            r11 = 15
            r7 = 0
            r9 = 0
            O0.i r14 = K.U.c(r6, r7, r8, r9, r10, r11)
            r0 = 0
            m1.a0 r13 = S.C2076l.d(r13, r0)
            long r0 = r5.m()
            int r0 = java.lang.Long.hashCode(r0)
            z0.J0 r1 = r5.q()
            O0.i r14 = O0.h.c(r14, r5)
            o1.g$a r2 = p291o1.InterfaceC5563g.f66765I
            r2.getClass()
            o1.E$a r2 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r3 = r5.k()
            if (r3 == 0) goto Lc5
            r5.G()
            boolean r3 = r5.g()
            if (r3 == 0) goto L8f
            r5.H(r2)
            goto L92
        L8f:
            r5.r()
        L92:
            o1.g$a$c r2 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r13, r2, r5)
            o1.g$a$e r13 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r1, r13, r5)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r0)
            o1.g$a$b r0 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r5, r13, r0)
            o1.g$a$a r13 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r5, r13)
            o1.g$a$d r13 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r14, r13, r5)
            r13 = 2131232871(0x7f080867, float:1.8081863E38)
            r14 = 6
            Z0.c r0 = p411u1.c.a(r13, r5, r14)
            r6 = 56
            r7 = 4
            r1 = 0
            r2 = 0
            long r3 = r12.f75382d
            p446w0.R1.b(r0, r1, r2, r3, r5, r6, r7)
            r5.u()
            goto Lca
        Lc5:
            Nj.K.g()
            r12 = 0
            throw r12
        Lca:
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
    }
}
