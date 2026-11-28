package H;

/* JADX INFO: renamed from: H.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1170j0 extends kotlin.jvm.internal.n implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ I.C0<java.lang.Object> f5813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ I.E<java.lang.Float> f5814b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5815c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ H0.h f5816d;

    public C1170j0(I.C0 r1, I.E r2, java.lang.Object r3, H0.h r4) {
            r0 = this;
            r0.f5813a = r1
            r0.f5814b = r2
            r0.f5815c = r3
            r0.f5816d = r4
            r1 = 2
            r0.<init>(r1)
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r14, java.lang.Integer r15) {
            r13 = this;
            r5 = r14
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Number r15 = (java.lang.Number) r15
            int r14 = r15.intValue()
            r15 = r14 & 3
            r7 = 0
            java.lang.Integer r8 = java.lang.Integer.valueOf(r7)
            r0 = 2
            r1 = 1
            if (r15 == r0) goto L16
            r15 = r1
            goto L17
        L16:
            r15 = r7
        L17:
            r14 = r14 & r1
            boolean r14 = r5.s(r14, r15)
            if (r14 == 0) goto L16b
            H.g0 r14 = new H.g0
            I.E<java.lang.Float> r15 = r13.f5814b
            r14.<init>(r15)
            I.T0 r4 = I.i1.f6768a
            I.C0<java.lang.Object> r0 = r13.f5813a
            boolean r15 = r0.f()
            z0.n$a$a r9 = p506z0.InterfaceC6988n.a.f86081a
            r10 = 0
            I.b0 r1 = r0.f6558a
            if (r15 != 0) goto L6d
            r15 = 1666573488(0x6355e4b0, float:3.9456352E21)
            r5.P(r15)
            boolean r15 = r5.O(r0)
            java.lang.Object r2 = r5.A()
            if (r15 != 0) goto L46
            if (r2 != r9) goto L63
        L46:
            M0.g r15 = M0.g.a.a()
            if (r15 == 0) goto L51
            oi.l r2 = r15.e()
            goto L52
        L51:
            r2 = r10
        L52:
            M0.g r3 = M0.g.a.b(r15)
            z0.C0 r1 = r1.f6712b     // Catch: java.lang.Throwable -> L67
            java.lang.Object r1 = r1.getValue()     // Catch: java.lang.Throwable -> L67
            M0.g.a.d(r15, r3, r2)
            r5.t(r1)
            r2 = r1
        L63:
            r5.J()
            goto L7c
        L67:
            r0 = move-exception
            r13 = r0
            M0.g.a.d(r15, r3, r2)
            throw r13
        L6d:
            r15 = 1666827533(0x6359c50d, float:4.0171425E21)
            r5.P(r15)
            r5.J()
            z0.C0 r15 = r1.f6712b
            java.lang.Object r2 = r15.getValue()
        L7c:
            r15 = 1378811975(0x522f0047, float:1.8790598E11)
            r5.P(r15)
            java.lang.Object r11 = r13.f5815c
            boolean r1 = kotlin.jvm.internal.l.c(r2, r11)
            r2 = 0
            r3 = 1065353216(0x3f800000, float:1.0)
            if (r1 == 0) goto L8f
            r1 = r3
            goto L90
        L8f:
            r1 = r2
        L90:
            r5.J()
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            boolean r6 = r5.O(r0)
            java.lang.Object r12 = r5.A()
            if (r6 != 0) goto La3
            if (r12 != r9) goto Lb0
        La3:
            H.h0 r6 = new H.h0
            r12 = 0
            r6.<init>(r0, r12)
            z0.M r12 = C4.f.f(r6)
            r5.t(r12)
        Lb0:
            z0.D1 r12 = (p506z0.D1) r12
            java.lang.Object r6 = r12.getValue()
            r5.P(r15)
            boolean r15 = kotlin.jvm.internal.l.c(r6, r11)
            if (r15 == 0) goto Lc0
            r2 = r3
        Lc0:
            r5.J()
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            boolean r15 = r5.O(r0)
            java.lang.Object r3 = r5.A()
            if (r15 != 0) goto Ld3
            if (r3 != r9) goto Ldf
        Ld3:
            H.i0 r15 = new H.i0
            r15.<init>(r0)
            z0.M r3 = C4.f.f(r15)
            r5.t(r3)
        Ldf:
            z0.D1 r3 = (p506z0.D1) r3
            java.lang.Object r15 = r3.getValue()
            java.lang.Object r14 = r14.invoke(r15, r5, r8)
            r3 = r14
            I.E r3 = (I.E) r3
            r6 = 0
            I.C0$d r14 = I.P0.c(r0, r1, r2, r3, r4, r5, r6)
            O0.i$a r15 = O0.i.a.f14365a
            boolean r0 = r5.O(r14)
            java.lang.Object r1 = r5.A()
            if (r0 != 0) goto Lff
            if (r1 != r9) goto L108
        Lff:
            H.f0 r1 = new H.f0
            r0 = 0
            r1.<init>(r14, r0)
            r5.t(r1)
        L108:
            oi.l r1 = (p308oi.l) r1
            O0.i r14 = V0.L.a(r15, r1)
            O0.e r15 = O0.c.a.f14339a
            m1.a0 r15 = S.C2076l.d(r15, r7)
            long r0 = r5.m()
            int r0 = java.lang.Long.hashCode(r0)
            z0.J0 r1 = r5.q()
            O0.i r14 = O0.h.c(r14, r5)
            o1.g$a r2 = p291o1.InterfaceC5563g.f66765I
            r2.getClass()
            o1.E$a r2 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r3 = r5.k()
            if (r3 == 0) goto L167
            r5.G()
            boolean r3 = r5.g()
            if (r3 == 0) goto L13e
            r5.H(r2)
            goto L141
        L13e:
            r5.r()
        L141:
            o1.g$a$c r2 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r15, r2, r5)
            o1.g$a$e r15 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r1, r15, r5)
            java.lang.Integer r15 = java.lang.Integer.valueOf(r0)
            o1.g$a$b r0 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r5, r15, r0)
            o1.g$a$a r15 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r5, r15)
            o1.g$a$d r15 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r14, r15, r5)
            H0.h r13 = r13.f5816d
            r13.invoke(r11, r5, r8)
            r5.u()
            goto L16e
        L167:
            Nj.K.g()
            throw r10
        L16b:
            r5.I()
        L16e:
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
    }
}
