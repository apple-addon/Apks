package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class M2 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, S.t1> f78374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ I.C1231c<java.lang.Float, I.C1255o> f78375b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p446w0.C6461n4 f78376c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> f78377d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ H0.h f78378e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<kotlin.Unit> f78379f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Nj.G f78380g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f78381h;

    public M2(p308oi.p r1, I.C1231c r2, p446w0.C6461n4 r3, p308oi.p r4, H0.h r5, p308oi.a r6, Nj.G r7, boolean r8) {
            r0 = this;
            r0.<init>()
            r0.f78374a = r1
            r0.f78375b = r2
            r0.f78376c = r3
            r0.f78377d = r4
            r0.f78378e = r5
            r0.f78379f = r6
            r0.f78380g = r7
            r0.f78381h = r8
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r14, java.lang.Integer r15) {
            r13 = this;
            z0.n r14 = (p506z0.InterfaceC6988n) r14
            java.lang.Number r15 = (java.lang.Number) r15
            int r15 = r15.intValue()
            r0 = r15 & 3
            r1 = 2
            r2 = 1
            r3 = 0
            if (r0 == r1) goto L11
            r0 = r2
            goto L12
        L11:
            r0 = r3
        L12:
            r15 = r15 & r2
            boolean r15 = r14.s(r15, r0)
            if (r15 == 0) goto L10e
            O0.i$a r15 = O0.i.a.f14365a
            r0 = 1065353216(0x3f800000, float:1.0)
            O0.i r15 = S.C2062f1.e(r15, r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            oi.p<z0.n, java.lang.Integer, S.t1> r1 = r13.f78374a
            java.lang.Object r0 = r1.invoke(r14, r0)
            S.t1 r0 = (S.t1) r0
            O0.i r15 = S.y1.c(r15, r0)
            I.c<java.lang.Float, I.o> r0 = r13.f78375b
            boolean r1 = r14.C(r0)
            java.lang.Object r4 = r14.A()
            if (r1 != 0) goto L41
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r4 != r1) goto L4b
        L41:
            Sb.p5 r4 = new Sb.p5
            r1 = 8
            r4.<init>(r0, r1)
            r14.t(r4)
        L4b:
            oi.l r4 = (p308oi.l) r4
            O0.i r15 = V0.L.a(r15, r4)
            bb.a r0 = new bb.a
            w0.n4 r5 = r13.f78376c
            r1 = 6
            r0.<init>(r5, r1)
            O0.i r15 = V0.L.a(r15, r0)
            S.e$l r0 = S.C2057e.f18733c
            O0.e$a r1 = O0.c.a.f14350m
            S.z r0 = S.C2099x.a(r0, r1, r14, r3)
            int r1 = r14.K()
            z0.J0 r3 = r14.q()
            O0.i r15 = O0.h.c(r15, r14)
            o1.g$a r4 = p291o1.InterfaceC5563g.f66765I
            r4.getClass()
            o1.E$a r4 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r6 = r14.k()
            if (r6 == 0) goto L109
            r14.G()
            boolean r6 = r14.g()
            if (r6 == 0) goto L8b
            r14.H(r4)
            goto L8e
        L8b:
            r14.r()
        L8e:
            o1.g$a$c r4 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r0, r4, r14)
            o1.g$a$e r0 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r3, r0, r14)
            o1.g$a$b r0 = p291o1.InterfaceC5563g.a.f66772g
            boolean r3 = r14.g()
            if (r3 != 0) goto Lae
            java.lang.Object r3 = r14.A()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r1)
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 != 0) goto Lb1
        Lae:
            F9.f.d(r1, r14, r1, r0)
        Lb1:
            o1.g$a$d r0 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r15, r0, r14)
            S.B r15 = S.B.f18549a
            oi.p<z0.n, java.lang.Integer, kotlin.Unit> r12 = r13.f78377d
            if (r12 == 0) goto Lf2
            r0 = 1352934765(0x50a4256d, float:2.203133E10)
            r14.P(r0)
            r0 = 2132018792(0x7f140668, float:1.96759E38)
            java.lang.String r11 = B3.h.l(r14, r0)
            r0 = 2132018793(0x7f140669, float:1.9675903E38)
            java.lang.String r9 = B3.h.l(r14, r0)
            r0 = 2132018795(0x7f14066b, float:1.9675907E38)
            java.lang.String r10 = B3.h.l(r14, r0)
            w0.L2 r4 = new w0.L2
            oi.a<kotlin.Unit> r6 = r13.f78379f
            Nj.G r7 = r13.f78380g
            boolean r8 = r13.f78381h
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12)
            r0 = 2000500644(0x773d37a4, float:3.8377837E33)
            H0.h r0 = H0.i.c(r0, r2, r4, r14)
            r1 = 54
            p446w0.C6440k4.a(r0, r14, r1)
            r14.J()
            goto Lfb
        Lf2:
            r0 = 1356009965(0x50d311ed, float:2.8329339E10)
            r14.P(r0)
            r14.J()
        Lfb:
            r0 = 6
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            H0.h r13 = r13.f78378e
            r13.invoke(r15, r14, r0)
            r14.u()
            goto L111
        L109:
            Nj.K.g()
            r13 = 0
            throw r13
        L10e:
            r14.I()
        L111:
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
    }
}
