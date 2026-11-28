package p242la;

/* JADX INFO: renamed from: la.u0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5379u0 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f64185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f64186b;

    public C5379u0(long r1, java.lang.String r3) {
            r0 = this;
            r0.<init>()
            r0.f64185a = r1
            r0.f64186b = r3
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r26, java.lang.Integer r27) {
            r25 = this;
            r0 = r25
            r8 = r26
            z0.n r8 = (p506z0.InterfaceC6988n) r8
            r1 = r27
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r1 = r1 & 3
            r2 = 2
            if (r1 != r2) goto L1f
            boolean r1 = r8.j()
            if (r1 != 0) goto L1a
            goto L1f
        L1a:
            r8.I()
            goto Ld0
        L1f:
            O0.e$b r1 = O0.c.a.f14349k
            O0.i$a r11 = O0.i.a.f14365a
            S.e$k r2 = S.C2057e.f18731a
            r3 = 48
            S.a1 r1 = S.Y0.a(r2, r1, r8, r3)
            long r2 = r8.m()
            int r2 = java.lang.Long.hashCode(r2)
            z0.J0 r3 = r8.q()
            O0.i r4 = O0.h.c(r11, r8)
            o1.g$a r5 = p291o1.InterfaceC5563g.f66765I
            r5.getClass()
            o1.E$a r5 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r6 = r8.k()
            if (r6 == 0) goto Ld3
            r8.G()
            boolean r6 = r8.g()
            if (r6 == 0) goto L55
            r8.H(r5)
            goto L58
        L55:
            r8.r()
        L58:
            o1.g$a$c r5 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r1, r5, r8)
            o1.g$a$e r1 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r3, r1, r8)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            o1.g$a$b r2 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r8, r1, r2)
            o1.g$a$a r1 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r8, r1)
            o1.g$a$d r1 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r4, r1, r8)
            r1 = 2131231772(0x7f08041c, float:1.8079634E38)
            r2 = 6
            Z0.c r1 = p411u1.c.a(r1, r8, r2)
            m1.k$a$e r5 = p252m1.InterfaceC5453k.a.f64980b
            V0.r r7 = new V0.r
            r2 = 5
            long r12 = r0.f64185a
            r7.<init>(r12, r2)
            r9 = 24632(0x6038, float:3.4517E-41)
            r10 = 44
            r2 = 0
            r3 = 0
            r4 = 0
            r6 = 0
            K.A0.a(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            float r1 = p242la.F1.f63545d
            O0.i r1 = S.C2062f1.s(r11, r1)
            E1.M.c(r1, r8)
            z0.E1 r1 = Rb.n.f17010e
            java.lang.Object r1 = r8.y(r1)
            bc.g r1 = (p036bc.g) r1
            g8.a r1 = r1.f35697J
            z1.X r20 = r1.d(r8)
            r23 = 0
            r24 = 131066(0x1fffa, float:1.83663E-40)
            java.lang.String r0 = r0.f64186b
            r1 = 0
            r4 = 0
            r6 = 0
            r7 = 0
            r21 = r8
            r8 = 0
            r9 = 0
            r11 = 0
            r2 = r12
            r12 = 0
            r13 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r22 = 0
            p446w0.S5.b(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            r21.u()
        Ld0:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        Ld3:
            Nj.K.g()
            r0 = 0
            throw r0
    }
}
