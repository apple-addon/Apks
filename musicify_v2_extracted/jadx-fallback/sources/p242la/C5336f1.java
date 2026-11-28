package p242la;

/* JADX INFO: renamed from: la.f1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5336f1 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f63943a;

    public C5336f1(java.lang.String r1) {
            r0 = this;
            r0.<init>()
            r0.f63943a = r1
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r26, java.lang.Integer r27) {
            r25 = this;
            r0 = r26
            z0.n r0 = (p506z0.InterfaceC6988n) r0
            r1 = r27
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r1 = r1 & 3
            r2 = 2
            if (r1 != r2) goto L1d
            boolean r1 = r0.j()
            if (r1 != 0) goto L18
            goto L1d
        L18:
            r0.I()
            goto Lac
        L1d:
            O0.e$b r1 = O0.c.a.f14349k
            O0.i$a r2 = O0.i.a.f14365a
            S.e$k r3 = S.C2057e.f18731a
            r4 = 48
            S.a1 r1 = S.Y0.a(r3, r1, r0, r4)
            long r3 = r0.m()
            int r3 = java.lang.Long.hashCode(r3)
            z0.J0 r4 = r0.q()
            O0.i r2 = O0.h.c(r2, r0)
            o1.g$a r5 = p291o1.InterfaceC5563g.f66765I
            r5.getClass()
            o1.E$a r5 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r6 = r0.k()
            if (r6 == 0) goto Laf
            r0.G()
            boolean r6 = r0.g()
            if (r6 == 0) goto L53
            r0.H(r5)
            goto L56
        L53:
            r0.r()
        L56:
            o1.g$a$c r5 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r1, r5, r0)
            o1.g$a$e r1 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r4, r1, r0)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            o1.g$a$b r3 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r0, r1, r3)
            o1.g$a$a r1 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r0, r1)
            o1.g$a$d r1 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r2, r1, r0)
            z0.E1 r1 = Rb.n.f17010e
            java.lang.Object r1 = r0.y(r1)
            bc.g r1 = (p036bc.g) r1
            g8.a r1 = r1.f35697J
            z1.X r20 = r1.d(r0)
            long r2 = p242la.G1.f63551a
            r23 = 0
            r24 = 131066(0x1fffa, float:1.83663E-40)
            r1 = r25
            java.lang.String r1 = r1.f63943a
            r21 = r0
            r0 = r1
            r1 = 0
            r4 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r22 = 384(0x180, float:5.38E-43)
            p446w0.S5.b(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            r21.u()
        Lac:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        Laf:
            Nj.K.g()
            r0 = 0
            throw r0
    }
}
