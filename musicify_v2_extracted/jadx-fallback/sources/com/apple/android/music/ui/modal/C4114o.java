package com.apple.android.music.ui.modal;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4114o implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ H0.h f50984a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> f50985b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ H0.h f50986c;

    public C4114o(H0.h r1, p308oi.p r2, H0.h r3) {
            r0 = this;
            r0.<init>()
            r0.f50984a = r1
            r0.f50985b = r2
            r0.f50986c = r3
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r8, java.lang.Integer r9) {
            r7 = this;
            z0.n r8 = (p506z0.InterfaceC6988n) r8
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            r9 = r9 & 3
            r0 = 2
            if (r9 != r0) goto L19
            boolean r9 = r8.j()
            if (r9 != 0) goto L14
            goto L19
        L14:
            r8.I()
            goto Ldf
        L19:
            O0.i$a r9 = O0.i.a.f14365a
            z0.E1 r0 = Rb.n.f17009d
            java.lang.Object r0 = r8.y(r0)
            bc.a r0 = (p036bc.a) r0
            long r0 = r0.f35659q
            z0.E1 r2 = Rb.n.f17011f
            java.lang.Object r2 = r8.y(r2)
            bc.f r2 = (p036bc.f) r2
            a0.g r2 = r2.f35676a
            O0.i r0 = K.C1565w.b(r9, r0, r2)
            float r1 = p014ac.c.f28974a
            O0.i r0 = S.O0.f(r0, r1)
            S.e$l r1 = S.C2057e.f18733c
            O0.e$a r2 = O0.c.a.f14350m
            r3 = 0
            S.z r1 = S.C2099x.a(r1, r2, r8, r3)
            long r4 = r8.m()
            int r2 = java.lang.Long.hashCode(r4)
            z0.J0 r4 = r8.q()
            O0.i r0 = O0.h.c(r0, r8)
            o1.g$a r5 = p291o1.InterfaceC5563g.f66765I
            r5.getClass()
            o1.E$a r5 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r6 = r8.k()
            if (r6 == 0) goto Le2
            r8.G()
            boolean r6 = r8.g()
            if (r6 == 0) goto L6c
            r8.H(r5)
            goto L6f
        L6c:
            r8.r()
        L6f:
            o1.g$a$c r5 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r1, r5, r8)
            o1.g$a$e r1 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r4, r1, r8)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            o1.g$a$b r2 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r8, r1, r2)
            o1.g$a$a r1 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r8, r1)
            o1.g$a$d r1 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r0, r1, r8)
            S.B r0 = S.B.f18549a
            r1 = 593851646(0x236574fe, float:1.2438889E-17)
            r8.P(r1)
            r1 = 1065353216(0x3f800000, float:1.0)
            H0.h r2 = r7.f50984a
            if (r2 == 0) goto Lae
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
            r2.invoke(r8, r4)
            O0.i r2 = S.C2062f1.e(r9, r1)
            float r4 = p014ac.c.f28975b
            O0.i r2 = S.C2062f1.f(r2, r4)
            E1.M.c(r2, r8)
        Lae:
            r8.J()
            r2 = 593860379(0x2365971b, float:1.2446113E-17)
            r8.P(r2)
            oi.p<z0.n, java.lang.Integer, kotlin.Unit> r2 = r7.f50985b
            if (r2 == 0) goto Lcf
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r2.invoke(r8, r3)
            O0.i r9 = S.C2062f1.e(r9, r1)
            float r1 = p014ac.c.f28976c
            O0.i r9 = S.C2062f1.f(r9, r1)
            E1.M.c(r9, r8)
        Lcf:
            r8.J()
            r9 = 6
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            H0.h r7 = r7.f50986c
            r7.invoke(r0, r8, r9)
            r8.u()
        Ldf:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        Le2:
            Nj.K.g()
            r7 = 0
            throw r7
    }
}
