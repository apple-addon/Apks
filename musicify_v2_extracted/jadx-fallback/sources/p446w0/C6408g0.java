package p446w0;

/* JADX INFO: renamed from: w0.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6408g0 implements p308oi.q<H.U, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ H0.h f79153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f79154b;

    public C6408g0(long r1, H0.h r3) {
            r0 = this;
            r0.<init>()
            r0.f79153a = r3
            r0.f79154b = r1
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(H.U r7, p506z0.InterfaceC6988n r8, java.lang.Integer r9) {
            r6 = this;
            H.U r7 = (H.U) r7
            z0.n r8 = (p506z0.InterfaceC6988n) r8
            java.lang.Number r9 = (java.lang.Number) r9
            r9.intValue()
            float r7 = p446w0.C6443l0.f79342a
            r7 = 0
            H0.h r9 = r6.f79153a
            if (r9 == 0) goto L29
            r0 = 1575390813(0x5de68e5d, float:2.0766648E18)
            r8.P(r0)
            w0.k0 r0 = new w0.k0
            long r1 = r6.f79154b
            r0.<init>(r1, r9)
            r6 = -237350650(0xfffffffff1da5106, float:-2.1621019E30)
            r9 = 1
            H0.h r6 = H0.i.c(r6, r9, r0, r8)
            r8.J()
            goto L33
        L29:
            r6 = 1575618259(0x5dea06d3, float:2.1079247E18)
            r8.P(r6)
            r8.J()
            r6 = r7
        L33:
            java.lang.Object r9 = r8.A()
            z0.n$a$a r0 = p506z0.InterfaceC6988n.a.f86081a
            if (r9 != r0) goto L42
            z0.C0 r9 = C4.f.h(r6)
            r8.t(r9)
        L42:
            z0.t0 r9 = (p506z0.InterfaceC7000t0) r9
            if (r6 == 0) goto L49
            r9.setValue(r6)
        L49:
            O0.e r6 = O0.c.a.f14343e
            O0.i$a r0 = O0.i.a.f14365a
            r1 = 0
            m1.a0 r6 = S.C2076l.d(r6, r1)
            int r2 = r8.K()
            z0.J0 r3 = r8.q()
            O0.i r0 = O0.h.c(r0, r8)
            o1.g$a r4 = p291o1.InterfaceC5563g.f66765I
            r4.getClass()
            o1.E$a r4 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r5 = r8.k()
            if (r5 == 0) goto Lc9
            r8.G()
            boolean r7 = r8.g()
            if (r7 == 0) goto L78
            r8.H(r4)
            goto L7b
        L78:
            r8.r()
        L7b:
            o1.g$a$c r7 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r6, r7, r8)
            o1.g$a$e r6 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r3, r6, r8)
            o1.g$a$b r6 = p291o1.InterfaceC5563g.a.f66772g
            boolean r7 = r8.g()
            if (r7 != 0) goto L9b
            java.lang.Object r7 = r8.A()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            boolean r7 = kotlin.jvm.internal.l.c(r7, r3)
            if (r7 != 0) goto L9e
        L9b:
            F9.f.d(r2, r8, r2, r6)
        L9e:
            o1.g$a$d r6 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r0, r6, r8)
            java.lang.Object r6 = r9.getValue()
            oi.p r6 = (p308oi.p) r6
            if (r6 != 0) goto Lb5
            r6 = -1538103400(0xffffffffa4526798, float:-4.562424E-17)
            r8.P(r6)
        Lb1:
            r8.J()
            goto Lc3
        Lb5:
            r7 = -326710903(0xffffffffec86c989, float:-1.3035823E27)
            r8.P(r7)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r1)
            r6.invoke(r8, r7)
            goto Lb1
        Lc3:
            r8.u()
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        Lc9:
            Nj.K.g()
            throw r7
    }
}
