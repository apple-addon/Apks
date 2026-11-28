package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class R0 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ H0.h f78538a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H0.h f78539b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ H0.h f78540c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p446w0.F0 f78541d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p507z1.X f78542e;

    public R0(H0.h r1, H0.h r2, H0.h r3, p446w0.F0 r4, p507z1.X r5) {
            r0 = this;
            r0.<init>()
            r0.f78538a = r1
            r0.f78539b = r2
            r0.f78540c = r3
            r0.f78541d = r4
            r0.f78542e = r5
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r18, java.lang.Integer r19) {
            r17 = this;
            r0 = r17
            r4 = r18
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            r1 = r19
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r2 = r1 & 3
            r3 = 2
            r5 = 0
            r6 = 1
            if (r2 == r3) goto L17
            r2 = r6
            goto L18
        L17:
            r2 = r5
        L18:
            r1 = r1 & r6
            boolean r1 = r4.s(r1, r2)
            if (r1 == 0) goto L15c
            O0.i$a r1 = O0.i.a.f14365a
            r2 = 1065353216(0x3f800000, float:1.0)
            O0.i r3 = S.C2062f1.e(r1, r2)
            S.e$l r7 = S.C2057e.f18733c
            O0.e$a r8 = O0.c.a.f14350m
            S.z r7 = S.C2099x.a(r7, r8, r4, r5)
            int r8 = r4.K()
            z0.J0 r9 = r4.q()
            O0.i r3 = O0.h.c(r3, r4)
            o1.g$a r10 = p291o1.InterfaceC5563g.f66765I
            r10.getClass()
            o1.E$a r10 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r11 = r4.k()
            r12 = 0
            if (r11 == 0) goto L158
            r4.G()
            boolean r11 = r4.g()
            if (r11 == 0) goto L56
            r4.H(r10)
            goto L59
        L56:
            r4.r()
        L59:
            o1.g$a$c r11 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r7, r11, r4)
            o1.g$a$e r7 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r9, r7, r4)
            o1.g$a$b r9 = p291o1.InterfaceC5563g.a.f66772g
            boolean r13 = r4.g()
            if (r13 != 0) goto L79
            java.lang.Object r13 = r4.A()
            java.lang.Integer r14 = java.lang.Integer.valueOf(r8)
            boolean r13 = kotlin.jvm.internal.l.c(r13, r14)
            if (r13 != 0) goto L7c
        L79:
            F9.f.d(r8, r4, r8, r9)
        L7c:
            o1.g$a$d r8 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r3, r8, r4)
            H0.h r3 = r0.f78538a
            H0.h r13 = r0.f78539b
            if (r3 == 0) goto L8c
            if (r13 == 0) goto L8c
            S.e$h r14 = S.C2057e.f18737g
            goto L93
        L8c:
            if (r3 == 0) goto L91
            S.e$k r14 = S.C2057e.f18731a
            goto L93
        L91:
            S.e$d r14 = S.C2057e.f18732b
        L93:
            O0.i r1 = S.C2062f1.e(r1, r2)
            O0.e$b r2 = O0.c.a.f14349k
            r15 = 48
            S.a1 r2 = S.Y0.a(r14, r2, r4, r15)
            int r14 = r4.K()
            r18 = r5
            z0.J0 r5 = r4.q()
            O0.i r1 = O0.h.c(r1, r4)
            z0.c r16 = r4.k()
            if (r16 == 0) goto L154
            r4.G()
            boolean r12 = r4.g()
            if (r12 == 0) goto Lc0
            r4.H(r10)
            goto Lc3
        Lc0:
            r4.r()
        Lc3:
            p506z0.H1.c(r2, r11, r4)
            p506z0.H1.c(r5, r7, r4)
            boolean r2 = r4.g()
            if (r2 != 0) goto Ldd
            java.lang.Object r2 = r4.A()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r14)
            boolean r2 = kotlin.jvm.internal.l.c(r2, r5)
            if (r2 != 0) goto Le0
        Ldd:
            F9.f.d(r14, r4, r14, r9)
        Le0:
            p506z0.H1.c(r1, r8, r4)
            if (r3 == 0) goto L100
            r1 = -516028300(0xffffffffe13e0874, float:-2.1909316E20)
            r4.P(r1)
            w0.Q0 r1 = new w0.Q0
            r1.<init>(r3)
            r2 = -738208900(0xffffffffd3ffd37c, float:-2.1975296E12)
            H0.h r1 = H0.i.c(r2, r6, r1, r4)
            z1.X r2 = r0.f78542e
            p446w0.S5.a(r2, r1, r4, r15)
            r4.J()
            goto L109
        L100:
            r1 = -515838022(0xffffffffe140efba, float:-2.2244056E20)
            r4.P(r1)
            r4.J()
        L109:
            if (r13 != 0) goto L115
            r1 = -515799087(0xffffffffe14187d1, float:-2.2312551E20)
            r4.P(r1)
        L111:
            r4.J()
            goto L123
        L115:
            r1 = 260455984(0xf863e30, float:1.3237374E-29)
            r4.P(r1)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r18)
            r13.invoke(r4, r1)
            goto L111
        L123:
            r4.u()
            H0.h r1 = r0.f78540c
            if (r1 != 0) goto L139
            if (r3 != 0) goto L139
            if (r13 == 0) goto L12f
            goto L139
        L12f:
            r0 = -250277930(0xfffffffff1150fd6, float:-7.381186E29)
            r4.P(r0)
            r4.J()
            goto L150
        L139:
            r1 = -250360576(0xfffffffff113cd00, float:-7.31874E29)
            r4.P(r1)
            w0.F0 r0 = r0.f78541d
            r5 = 0
            r6 = 3
            r1 = 0
            r2 = r1
            r1 = 0
            long r7 = r0.f78155x
            r0 = r2
            r2 = r7
            p446w0.C1.a(r0, r1, r2, r4, r5, r6)
            r4.J()
        L150:
            r4.u()
            goto L15f
        L154:
            Nj.K.g()
            throw r12
        L158:
            Nj.K.g()
            throw r12
        L15c:
            r4.I()
        L15f:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
