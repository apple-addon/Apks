package Sb;

/* JADX INFO: renamed from: Sb.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2201h implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f20181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H0.h f20182b;

    public C2201h(long r1, H0.h r3) {
            r0 = this;
            r0.<init>()
            r0.f20181a = r1
            r0.f20182b = r3
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r13, java.lang.Integer r14) {
            r12 = this;
            z0.n r13 = (p506z0.InterfaceC6988n) r13
            java.lang.Number r14 = (java.lang.Number) r14
            int r14 = r14.intValue()
            r14 = r14 & 3
            r0 = 2
            if (r14 != r0) goto L19
            boolean r14 = r13.j()
            if (r14 != 0) goto L14
            goto L19
        L14:
            r13.I()
            goto Led
        L19:
            O0.i$a r14 = O0.i.a.f14365a
            r0 = 1065353216(0x3f800000, float:1.0)
            O0.i r0 = S.C2062f1.d(r14, r0)
            a0.g r1 = p003a0.h.f28635a
            O0.i r0 = Kf.f.f(r0, r1)
            r1 = -559221072(0xffffffffdeaaf6b0, float:-6.1596137E18)
            r13.P(r1)
            long r1 = r12.f20181a
            boolean r3 = r13.f(r1)
            java.lang.Object r4 = r13.A()
            if (r3 != 0) goto L3d
            z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
            if (r4 != r3) goto L45
        L3d:
            Sb.g r4 = new Sb.g
            r4.<init>(r1)
            r13.t(r4)
        L45:
            oi.l r4 = (p308oi.l) r4
            r13.J()
            O0.i r0 = S0.l.c(r0, r4)
            O0.e r1 = O0.c.a.f14339a
            r2 = 0
            m1.a0 r1 = S.C2076l.d(r1, r2)
            long r3 = r13.m()
            int r3 = java.lang.Long.hashCode(r3)
            z0.J0 r4 = r13.q()
            O0.i r0 = O0.h.c(r0, r13)
            o1.g$a r5 = p291o1.InterfaceC5563g.f66765I
            r5.getClass()
            o1.E$a r5 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r6 = r13.k()
            r7 = 0
            if (r6 == 0) goto Lf4
            r13.G()
            boolean r6 = r13.g()
            if (r6 == 0) goto L80
            r13.H(r5)
            goto L83
        L80:
            r13.r()
        L83:
            o1.g$a$c r6 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r1, r6, r13)
            o1.g$a$e r1 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r4, r1, r13)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            o1.g$a$b r4 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r13, r3, r4)
            o1.g$a$a r3 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r13, r3)
            o1.g$a$d r8 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r0, r8, r13)
            S.q r0 = S.C2086q.f18836a
            O0.e r9 = O0.c.a.f14343e
            O0.i r14 = r0.a(r14, r9)
            m1.a0 r0 = S.C2076l.d(r9, r2)
            long r9 = r13.m()
            int r9 = java.lang.Long.hashCode(r9)
            z0.J0 r10 = r13.q()
            O0.i r14 = O0.h.c(r14, r13)
            z0.c r11 = r13.k()
            if (r11 == 0) goto Lf0
            r13.G()
            boolean r7 = r13.g()
            if (r7 == 0) goto Lcf
            r13.H(r5)
            goto Ld2
        Lcf:
            r13.r()
        Ld2:
            p506z0.H1.c(r0, r6, r13)
            p506z0.H1.c(r10, r1, r13)
            F9.k.e(r9, r13, r4, r13, r3)
            p506z0.H1.c(r14, r8, r13)
            java.lang.Integer r14 = java.lang.Integer.valueOf(r2)
            H0.h r12 = r12.f20182b
            r12.invoke(r13, r14)
            r13.u()
            r13.u()
        Led:
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        Lf0:
            Nj.K.g()
            throw r7
        Lf4:
            Nj.K.g()
            throw r7
    }
}
