package com.apple.android.music.ui.modal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class E implements p308oi.r<U.InterfaceC2404d, java.lang.Integer, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.List<com.apple.android.music.ui.modal.Z> f50666a;

    public E(java.util.List<com.apple.android.music.ui.modal.Z> r1) {
            r0 = this;
            r0.<init>()
            r0.f50666a = r1
            return
    }

    @Override // p308oi.r
    public final kotlin.Unit invoke(U.InterfaceC2404d r7, java.lang.Integer r8, p506z0.InterfaceC6988n r9, java.lang.Integer r10) {
            r6 = this;
            U.d r7 = (U.InterfaceC2404d) r7
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            z0.n r9 = (p506z0.InterfaceC6988n) r9
            java.lang.Number r10 = (java.lang.Number) r10
            int r10 = r10.intValue()
            java.lang.String r0 = "$this$items"
            kotlin.jvm.internal.l.g(r7, r0)
            r7 = r10 & 48
            if (r7 != 0) goto L25
            boolean r7 = r9.e(r8)
            if (r7 == 0) goto L22
            r7 = 32
            goto L24
        L22:
            r7 = 16
        L24:
            r10 = r10 | r7
        L25:
            r7 = r10 & 145(0x91, float:2.03E-43)
            r10 = 144(0x90, float:2.02E-43)
            if (r7 != r10) goto L37
            boolean r7 = r9.j()
            if (r7 != 0) goto L32
            goto L37
        L32:
            r9.I()
            goto L108
        L37:
            java.util.List<com.apple.android.music.ui.modal.Z> r6 = r6.f50666a
            java.lang.Object r6 = r6.get(r8)
            com.apple.android.music.ui.modal.Z r6 = (com.apple.android.music.ui.modal.Z) r6
            O0.i$a r7 = O0.i.a.f14365a
            r8 = 1065353216(0x3f800000, float:1.0)
            O0.i r7 = S.C2062f1.e(r7, r8)
            float r8 = com.apple.android.music.ui.modal.H.f50681b
            O0.i r0 = S.C2062f1.f(r7, r8)
            r7 = 2032463681(0x7924ef41, float:5.3524333E34)
            r9.P(r7)
            boolean r7 = r9.C(r6)
            java.lang.Object r8 = r9.A()
            if (r7 != 0) goto L61
            z0.n$a$a r7 = p506z0.InterfaceC6988n.a.f86081a
            if (r8 != r7) goto L6b
        L61:
            Fj.m r8 = new Fj.m
            r7 = 11
            r8.<init>(r6, r7)
            r9.t(r8)
        L6b:
            r4 = r8
            oi.a r4 = (p308oi.a) r4
            r9.J()
            r2 = 0
            r5 = 15
            r1 = 0
            r3 = 0
            O0.i r7 = K.U.c(r0, r1, r2, r3, r4, r5)
            z0.E1 r8 = Rb.n.f17008c
            java.lang.Object r8 = r9.y(r8)
            bc.l r8 = (p036bc.l) r8
            float r8 = r8.f35817b
            r10 = 2
            r0 = 0
            O0.i r7 = S.O0.h(r7, r8, r0, r10)
            O0.e$b r8 = O0.c.a.f14349k
            S.e$k r10 = S.C2057e.f18731a
            float r10 = com.apple.android.music.ui.modal.H.f50685f
            S.e$j r10 = S.C2057e.g(r10)
            r0 = 54
            S.a1 r8 = S.Y0.a(r10, r8, r9, r0)
            long r0 = r9.m()
            int r10 = java.lang.Long.hashCode(r0)
            z0.J0 r0 = r9.q()
            O0.i r7 = O0.h.c(r7, r9)
            o1.g$a r1 = p291o1.InterfaceC5563g.f66765I
            r1.getClass()
            o1.E$a r1 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r2 = r9.k()
            if (r2 == 0) goto L10b
            r9.G()
            boolean r2 = r9.g()
            if (r2 == 0) goto Lc4
            r9.H(r1)
            goto Lc7
        Lc4:
            r9.r()
        Lc7:
            o1.g$a$c r1 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r8, r1, r9)
            o1.g$a$e r8 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r0, r8, r9)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r10)
            o1.g$a$b r10 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r9, r8, r10)
            o1.g$a$a r8 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r9, r8)
            o1.g$a$d r8 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r7, r8, r9)
            r7 = 1749611824(0x6848f530, float:3.7959848E24)
            r9.P(r7)
            com.apple.android.music.ui.modal.X r7 = r6.f50832b
            r8 = 0
            if (r7 == 0) goto Lf2
            com.apple.android.music.ui.modal.ContextMenuImageKt.a(r7, r9, r8)
        Lf2:
            r9.J()
            r7 = 1749615886(0x6849050e, float:3.7971556E24)
            r9.P(r7)
            com.apple.android.music.ui.modal.c0 r6 = r6.f50833c
            if (r6 == 0) goto L102
            com.apple.android.music.ui.modal.C4089b0.a(r6, r9, r8)
        L102:
            r9.J()
            r9.u()
        L108:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L10b:
            Nj.K.g()
            r6 = 0
            throw r6
    }
}
