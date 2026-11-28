package com.apple.android.music.profiles;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class K implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.profiles.W.d f47649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p507z1.C7015c f47650b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.profiles.D f47651c;

    public K(com.apple.android.music.profiles.W.d r1, p507z1.C7015c r2, com.apple.android.music.profiles.D r3) {
            r0 = this;
            r0.<init>()
            r0.f47649a = r1
            r0.f47650b = r2
            r0.f47651c = r3
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(U.InterfaceC2404d r7, p506z0.InterfaceC6988n r8, java.lang.Integer r9) {
            r6 = this;
            U.d r7 = (U.InterfaceC2404d) r7
            r4 = r8
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Number r9 = (java.lang.Number) r9
            int r8 = r9.intValue()
            java.lang.String r9 = "$this$item"
            kotlin.jvm.internal.l.g(r7, r9)
            r7 = r8 & 17
            r8 = 16
            if (r7 != r8) goto L22
            boolean r7 = r4.j()
            if (r7 != 0) goto L1d
            goto L22
        L1d:
            r4.I()
            goto Lc1
        L22:
            O0.i$a r7 = O0.i.a.f14365a
            S.e$l r8 = S.C2057e.f18733c
            O0.e$a r9 = O0.c.a.f14350m
            r0 = 0
            S.z r8 = S.C2099x.a(r8, r9, r4, r0)
            long r1 = r4.m()
            int r9 = java.lang.Long.hashCode(r1)
            z0.J0 r1 = r4.q()
            O0.i r7 = O0.h.c(r7, r4)
            o1.g$a r2 = p291o1.InterfaceC5563g.f66765I
            r2.getClass()
            o1.E$a r2 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r3 = r4.k()
            if (r3 == 0) goto Lc4
            r4.G()
            boolean r3 = r4.g()
            if (r3 == 0) goto L57
            r4.H(r2)
            goto L5a
        L57:
            r4.r()
        L5a:
            o1.g$a$c r2 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r8, r2, r4)
            o1.g$a$e r8 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r1, r8, r4)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r9)
            o1.g$a$b r9 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r4, r8, r9)
            o1.g$a$a r8 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r4, r8)
            o1.g$a$d r8 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r7, r8, r4)
            r7 = 1494372540(0x591250bc, float:2.5740072E15)
            r4.P(r7)
            com.apple.android.music.profiles.W$d r7 = r6.f47649a
            com.apple.android.music.profiles.d0 r8 = r7.f47682c
            boolean r9 = r8.f47717f
            if (r9 == 0) goto L88
            com.apple.android.music.profiles.e0.b(r8, r4, r0)
        L88:
            r4.J()
            r8 = 1494381681(0x59127471, float:2.576461E15)
            r4.P(r8)
            boolean r8 = r4.C(r7)
            com.apple.android.music.profiles.D r9 = r6.f47651c
            boolean r0 = r4.O(r9)
            r8 = r8 | r0
            java.lang.Object r0 = r4.A()
            if (r8 != 0) goto La6
            z0.n$a$a r8 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != r8) goto Laf
        La6:
            com.apple.android.music.profiles.J r0 = new com.apple.android.music.profiles.J
            r8 = 0
            r0.<init>(r7, r8, r9)
            r4.t(r0)
        Laf:
            r3 = r0
            oi.a r3 = (p308oi.a) r3
            r4.J()
            r0 = 0
            r5 = 0
            com.apple.android.music.profiles.d0 r1 = r7.f47682c
            z1.c r2 = r6.f47650b
            com.apple.android.music.profiles.e0.a(r0, r1, r2, r3, r4, r5)
            r4.u()
        Lc1:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        Lc4:
            Nj.K.g()
            r6 = 0
            throw r6
    }
}
