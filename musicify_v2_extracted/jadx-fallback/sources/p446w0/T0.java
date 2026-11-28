package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class T0 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f78581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p446w0.F0 f78582b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f78583c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f78584d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f78585e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f78586f;

    public T0(java.lang.String r1, p446w0.F0 r2, boolean r3, boolean r4, boolean r5, boolean r6) {
            r0 = this;
            r0.<init>()
            r0.f78581a = r1
            r0.f78582b = r2
            r0.f78583c = r3
            r0.f78584d = r4
            r0.f78585e = r5
            r0.f78586f = r6
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r26, java.lang.Integer r27) {
            r25 = this;
            r0 = r25
            r1 = r26
            z0.n r1 = (p506z0.InterfaceC6988n) r1
            r2 = r27
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r3 = r2 & 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r3 == r4) goto L17
            r3 = r5
            goto L18
        L17:
            r3 = r6
        L18:
            r2 = r2 & r5
            boolean r2 = r1.s(r2, r3)
            if (r2 == 0) goto L12d
            O0.i$a r2 = O0.i.a.f14365a
            float r3 = p486y0.C6894n.f84647e
            float r4 = p486y0.C6894n.f84645c
            O0.i r3 = S.C2062f1.l(r2, r3, r4)
            O0.e r4 = O0.c.a.f14343e
            m1.a0 r4 = S.C2076l.d(r4, r6)
            int r5 = r1.K()
            z0.J0 r6 = r1.q()
            O0.i r3 = O0.h.c(r3, r1)
            o1.g$a r7 = p291o1.InterfaceC5563g.f66765I
            r7.getClass()
            o1.E$a r7 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r8 = r1.k()
            if (r8 == 0) goto L128
            r1.G()
            boolean r8 = r1.g()
            if (r8 == 0) goto L55
            r1.H(r7)
            goto L58
        L55:
            r1.r()
        L58:
            o1.g$a$c r7 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r4, r7, r1)
            o1.g$a$e r4 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r6, r4, r1)
            o1.g$a$b r4 = p291o1.InterfaceC5563g.a.f66772g
            boolean r6 = r1.g()
            if (r6 != 0) goto L78
            java.lang.Object r6 = r1.A()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r5)
            boolean r6 = kotlin.jvm.internal.l.c(r6, r7)
            if (r6 != 0) goto L7b
        L78:
            F9.f.d(r5, r1, r5, r4)
        L7b:
            o1.g$a$d r4 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r3, r4, r1)
            java.lang.Object r3 = r1.A()
            z0.n$a$a r4 = p506z0.InterfaceC6988n.a.f86081a
            if (r3 != r4) goto L91
            Sa.T r3 = new Sa.T
            r4 = 7
            r3.<init>(r4)
            r1.t(r3)
        L91:
            oi.l r3 = (p308oi.l) r3
            O0.i r2 = p447w1.v.a(r2, r3)
            w0.F0 r3 = r0.f78582b
            boolean r4 = r0.f78584d
            boolean r5 = r0.f78585e
            boolean r6 = r0.f78586f
            if (r4 == 0) goto La6
            if (r6 == 0) goto La6
            long r3 = r3.f78148p
            goto Lc9
        La6:
            if (r4 == 0) goto Lad
            if (r6 != 0) goto Lad
            long r3 = r3.f78149q
            goto Lc9
        Lad:
            if (r5 == 0) goto Lb4
            if (r6 == 0) goto Lb4
            long r3 = r3.w
            goto Lc9
        Lb4:
            long r7 = r3.f78147o
            if (r5 == 0) goto Lbc
            if (r6 != 0) goto Lbc
        Lba:
            r3 = r7
            goto Lc9
        Lbc:
            boolean r4 = r0.f78583c
            if (r4 == 0) goto Lc5
            if (r6 == 0) goto Lc5
            long r3 = r3.f78152t
            goto Lc9
        Lc5:
            if (r6 == 0) goto Lba
            long r3 = r3.f78146n
        Lc9:
            if (r5 == 0) goto Lde
            r5 = -969483020(0xffffffffc636dcf4, float:-11703.238)
            r1.P(r5)
            V0.y r5 = new V0.y
            r5.<init>(r3)
            z0.t0 r3 = C4.f.j(r5, r1)
            r1.J()
            goto Lf1
        Lde:
            r5 = -969417610(0xffffffffc637dc76, float:-11767.115)
            r1.P(r5)
            y0.A r5 = p486y0.A.DefaultEffects
            I.E r5 = p446w0.U2.b(r5, r1)
            z0.D1 r3 = H.W0.a(r3, r5, r1)
            r1.J()
        Lf1:
            java.lang.Object r3 = r3.getValue()
            V0.y r3 = (V0.C2558y) r3
            long r3 = r3.f23313a
            K1.h r12 = new K1.h
            r5 = 3
            r12.<init>(r5)
            r23 = 0
            r24 = 261112(0x3fbf8, float:3.65896E-40)
            java.lang.String r0 = r0.f78581a
            r21 = r1
            r1 = r2
            r2 = r3
            r4 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r11 = 0
            r13 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r22 = 0
            p446w0.S5.b(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            r21.u()
            goto L132
        L128:
            Nj.K.g()
            r0 = 0
            throw r0
        L12d:
            r21 = r1
            r21.I()
        L132:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
