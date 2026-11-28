package com.apple.android.music.ui.modal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class W0 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ O0.i f50807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f50808b;

    public W0(O0.i r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.f50807a = r1
            r0.f50808b = r2
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r7, java.lang.Integer r8) {
            r6 = this;
            r0 = 6
            z0.n r7 = (p506z0.InterfaceC6988n) r7
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            r8 = r8 & 3
            r1 = 2
            if (r8 != r1) goto L1a
            boolean r8 = r7.j()
            if (r8 != 0) goto L15
            goto L1a
        L15:
            r7.I()
            goto Lef
        L1a:
            r8 = -1721538361(0xffffffff996368c7, float:-1.17567846E-23)
            r7.P(r8)
            java.lang.Object r8 = r7.A()
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r8 != r1) goto L30
            Q7.b r8 = new Q7.b
            r8.<init>(r0)
            r7.t(r8)
        L30:
            oi.l r8 = (p308oi.l) r8
            r7.J()
            O0.i r1 = r6.f50807a
            r2 = 0
            O0.i r8 = p447w1.v.b(r1, r2, r8)
            S.e$k r1 = S.C2057e.f18731a
            float r1 = com.apple.android.music.ui.modal.X0.f50824c
            S.e$j r1 = S.C2057e.g(r1)
            O0.e$b r3 = O0.c.a.f14348j
            S.a1 r0 = S.Y0.a(r1, r3, r7, r0)
            long r3 = r7.m()
            int r1 = java.lang.Long.hashCode(r3)
            z0.J0 r3 = r7.q()
            O0.i r8 = O0.h.c(r8, r7)
            o1.g$a r4 = p291o1.InterfaceC5563g.f66765I
            r4.getClass()
            o1.E$a r4 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r5 = r7.k()
            if (r5 == 0) goto Lf2
            r7.G()
            boolean r5 = r7.g()
            if (r5 == 0) goto L74
            r7.H(r4)
            goto L77
        L74:
            r7.r()
        L77:
            o1.g$a$c r4 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r0, r4, r7)
            o1.g$a$e r0 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r3, r0, r7)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            o1.g$a$b r1 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r7, r0, r1)
            o1.g$a$a r0 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r7, r0)
            o1.g$a$d r0 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r8, r0, r7)
            r8 = -1186088207(0xffffffffb94dbaf1, float:-1.9619965E-4)
            r7.P(r8)
            r8 = r2
        L9b:
            r0 = 4
            if (r8 >= r0) goto Le9
            int r0 = r6.f50808b
            O0.i$a r1 = O0.i.a.f14365a
            if (r8 >= r0) goto Lbe
            r0 = -1924484106(0xffffffff8d4ab3f6, float:-6.2462676E-31)
            r7.P(r0)
            z0.E1 r0 = Rb.n.f17009d
            java.lang.Object r0 = r7.y(r0)
            bc.a r0 = (p036bc.a) r0
            long r3 = r0.f35667z
            a0.g r0 = p003a0.h.f28635a
            O0.i r0 = K.C1565w.b(r1, r3, r0)
            r7.J()
            goto Ld9
        Lbe:
            r0 = -1924284156(0xffffffff8d4dc104, float:-6.3402836E-31)
            r7.P(r0)
            float r0 = com.apple.android.music.ui.modal.X0.f50825d
            z0.E1 r3 = Rb.n.f17009d
            java.lang.Object r3 = r7.y(r3)
            bc.a r3 = (p036bc.a) r3
            long r3 = r3.f35620G
            a0.g r5 = p003a0.h.f28635a
            O0.i r0 = K.E.a(r0, r3, r1, r5)
            r7.J()
        Ld9:
            float r3 = com.apple.android.music.ui.modal.X0.f50823b
            O0.i r1 = S.C2062f1.n(r1, r3)
            O0.i r0 = r1.d1(r0)
            S.C2076l.a(r0, r7, r2)
            int r8 = r8 + 1
            goto L9b
        Le9:
            r7.J()
            r7.u()
        Lef:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        Lf2:
            Nj.K.g()
            r6 = 0
            throw r6
    }
}
