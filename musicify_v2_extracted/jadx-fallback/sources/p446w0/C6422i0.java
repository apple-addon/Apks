package p446w0;

/* JADX INFO: renamed from: w0.i0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6422i0 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f79220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ S.T0 f79221b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ H0.h f79222c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f79223d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ H0.h f79224e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f79225f;

    public C6422i0(float r1, S.T0 r2, H0.h r3, long r4, H0.h r6, long r7) {
            r0 = this;
            r0.<init>()
            r0.f79220a = r1
            r0.f79221b = r2
            r0.f79222c = r3
            r0.f79223d = r4
            r0.f79224e = r6
            r0.f79225f = r7
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r26, java.lang.Integer r27) {
            r25 = this;
            r0 = r25
            r6 = r26
            z0.n r6 = (p506z0.InterfaceC6988n) r6
            r1 = r27
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r2 = r1 & 3
            r11 = 1
            r12 = 2
            if (r2 == r12) goto L16
            r2 = r11
            goto L17
        L16:
            r2 = 0
        L17:
            r1 = r1 & r11
            boolean r1 = r6.s(r1, r2)
            if (r1 == 0) goto L1cd
            y0.A r1 = p486y0.A.SlowEffects
            I.E r13 = p446w0.U2.b(r1, r6)
            y0.A r1 = p486y0.A.FastEffects
            I.E r14 = p446w0.U2.b(r1, r6)
            y0.A r1 = p486y0.A.FastSpatial
            I.E r15 = p446w0.U2.b(r1, r6)
            y0.A r1 = p486y0.A.DefaultEffects
            I.E r1 = p446w0.U2.b(r1, r6)
            O0.i$a r2 = O0.i.a.f14365a
            float r3 = r0.f79220a
            r4 = 0
            O0.i r3 = S.C2062f1.b(r2, r4, r3, r11)
            S.T0 r5 = r0.f79221b
            O0.i r3 = S.O0.e(r3, r5)
            java.lang.Object r5 = r6.A()
            z0.n$a$a r7 = p506z0.InterfaceC6988n.a.f86081a
            if (r5 != r7) goto L55
            w0.n0 r5 = new w0.n0
            r5.<init>()
            r6.t(r5)
        L55:
            w0.n0 r5 = (p446w0.C6457n0) r5
            int r7 = r6.K()
            z0.J0 r8 = r6.q()
            O0.i r3 = O0.h.c(r3, r6)
            o1.g$a r9 = p291o1.InterfaceC5563g.f66765I
            r9.getClass()
            o1.E$a r9 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r16 = r6.k()
            r17 = 0
            if (r16 == 0) goto L1c9
            r6.G()
            boolean r16 = r6.g()
            if (r16 == 0) goto L81
            r6.H(r9)
        L7e:
            r26 = 0
            goto L85
        L81:
            r6.r()
            goto L7e
        L85:
            o1.g$a$c r10 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r5, r10, r6)
            o1.g$a$e r5 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r8, r5, r6)
            o1.g$a$b r8 = p291o1.InterfaceC5563g.a.f66772g
            boolean r16 = r6.g()
            if (r16 != 0) goto La5
            java.lang.Object r4 = r6.A()
            java.lang.Integer r11 = java.lang.Integer.valueOf(r7)
            boolean r4 = kotlin.jvm.internal.l.c(r4, r11)
            if (r4 != 0) goto La8
        La5:
            F9.f.d(r7, r6, r7, r8)
        La8:
            o1.g$a$d r11 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r3, r11, r6)
            java.lang.String r3 = "leadingIcon"
            O0.i r3 = p252m1.D.b(r2, r3)
            H0.h r4 = r0.f79222c
            if (r4 == 0) goto Lb9
            r7 = 1
            goto Lbb
        Lb9:
            r7 = r26
        Lbb:
            O0.e$a r12 = O0.c.a.f14350m
            r18 = r5
            r5 = 12
            r19 = r2
            H.N0 r2 = H.C1182p0.b(r15, r12, r5)
            r20 = r3
            r5 = 2
            H.N0 r3 = H.C1182p0.e(r13, r5)
            H.N0 r3 = r2.b(r3)
            r2 = 12
            H.P0 r12 = H.C1182p0.i(r1, r12, r2)
            H.P0 r2 = H.C1182p0.f(r14, r5)
            H.P0 r2 = r12.b(r2)
            w0.g0 r5 = new w0.g0
            r12 = r1
            r21 = r2
            long r1 = r0.f79223d
            r5.<init>(r1, r4)
            r1 = 687705959(0x28fd8f67, float:2.8150833E-14)
            r2 = 1
            H0.h r1 = H0.i.c(r1, r2, r5, r6)
            r5 = 0
            r2 = r8
            r8 = 196656(0x30030, float:2.75574E-40)
            r4 = r9
            r9 = 16
            r27 = r6
            r6 = r1
            r1 = r7
            r7 = r27
            r24 = r2
            r22 = r4
            r27 = r14
            r23 = r18
            r14 = r19
            r2 = r20
            r4 = r21
            r18 = r12
            r12 = 0
            H.S.d(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r6 = r7
            java.lang.String r1 = "label"
            O0.i r1 = p252m1.D.b(r14, r1)
            float r2 = p446w0.C6443l0.f79342a
            r5 = 2
            O0.i r1 = S.O0.h(r1, r2, r12, r5)
            S.e$k r2 = S.C2057e.f18731a
            O0.e$b r3 = O0.c.a.f14349k
            r4 = 54
            S.a1 r2 = S.Y0.a(r2, r3, r6, r4)
            int r3 = r6.K()
            z0.J0 r4 = r6.q()
            O0.i r1 = O0.h.c(r1, r6)
            z0.c r5 = r6.k()
            if (r5 == 0) goto L1c5
            r6.G()
            boolean r5 = r6.g()
            if (r5 == 0) goto L14d
            r5 = r22
            r6.H(r5)
            goto L150
        L14d:
            r6.r()
        L150:
            p506z0.H1.c(r2, r10, r6)
            r2 = r23
            p506z0.H1.c(r4, r2, r6)
            boolean r2 = r6.g()
            if (r2 != 0) goto L16c
            java.lang.Object r2 = r6.A()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
            boolean r2 = kotlin.jvm.internal.l.c(r2, r4)
            if (r2 != 0) goto L171
        L16c:
            r2 = r24
            F9.f.d(r3, r6, r3, r2)
        L171:
            p506z0.H1.c(r1, r11, r6)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r26)
            H0.h r0 = r0.f79224e
            r0.invoke(r6, r1)
            r6.u()
            java.lang.String r0 = "trailingIcon"
            O0.i r1 = p252m1.D.b(r14, r0)
            O0.e$a r0 = O0.c.a.f14352o
            r2 = 12
            H.N0 r3 = H.C1182p0.b(r15, r0, r2)
            r5 = 2
            H.N0 r4 = H.C1182p0.e(r13, r5)
            H.N0 r3 = r3.b(r4)
            r12 = r18
            H.P0 r0 = H.C1182p0.i(r12, r0, r2)
            r2 = r27
            H.P0 r2 = H.C1182p0.f(r2, r5)
            H.P0 r0 = r0.b(r2)
            w0.h0 r2 = new w0.h0
            r2.<init>()
            r4 = 1905252304(0x718fd7d0, float:1.4245522E30)
            r5 = 1
            H0.h r5 = H0.i.c(r4, r5, r2, r6)
            r4 = 0
            r7 = 196656(0x30030, float:2.75574E-40)
            r8 = 16
            r2 = r3
            r3 = r0
            r0 = r26
            H.S.d(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            r6.u()
            goto L1d0
        L1c5:
            Nj.K.g()
            throw r17
        L1c9:
            Nj.K.g()
            throw r17
        L1cd:
            r6.I()
        L1d0:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
