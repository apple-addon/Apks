package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.x0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3333x0 implements p308oi.q<S.R0, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment f39323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.String> f39324b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> f39325c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> f39326d;

    public C3333x0(com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment r1, p506z0.InterfaceC7000t0<java.lang.String> r2, p506z0.InterfaceC7000t0<java.lang.Boolean> r3, p506z0.InterfaceC7000t0<java.lang.Boolean> r4) {
            r0 = this;
            r0.<init>()
            r0.f39323a = r1
            r0.f39324b = r2
            r0.f39325c = r3
            r0.f39326d = r4
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(S.R0 r15, p506z0.InterfaceC6988n r16, java.lang.Integer r17) {
            r14 = this;
            r0 = 1
            r1 = 4
            r2 = r15
            S.R0 r2 = (S.R0) r2
            r7 = r16
            z0.n r7 = (p506z0.InterfaceC6988n) r7
            r3 = r17
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            java.lang.String r4 = "values"
            kotlin.jvm.internal.l.g(r2, r4)
            r4 = r3 & 6
            if (r4 != 0) goto L24
            boolean r4 = r7.O(r2)
            if (r4 == 0) goto L22
            r4 = r1
            goto L23
        L22:
            r4 = 2
        L23:
            r3 = r3 | r4
        L24:
            r3 = r3 & 19
            r4 = 18
            if (r3 != r4) goto L36
            boolean r3 = r7.j()
            if (r3 != 0) goto L31
            goto L36
        L31:
            r7.I()
            goto L133
        L36:
            float r10 = r2.d()
            K.p1 r3 = K.i1.b(r7)
            O0.i$a r8 = O0.i.a.f14365a
            r9 = 0
            r13 = 13
            r11 = 0
            r12 = 0
            O0.i r4 = S.O0.j(r8, r9, r10, r11, r12, r13)
            O0.i r9 = K.i1.c(r4, r3, r0, r0)
            r3 = 38
            float r4 = (float) r3
            r3 = 0
            r8 = 13
            r5 = 0
            r6 = 0
            S.T0 r2 = com.apple.android.music.utils.ExtensionsKt.e(r2, r3, r4, r5, r6, r7, r8)
            O0.i r2 = S.O0.e(r9, r2)
            long r3 = V0.C2558y.f23310h
            V0.a0$a r5 = V0.a0.f23213a
            O0.i r2 = K.C1565w.b(r2, r3, r5)
            S.e$l r3 = S.C2057e.f18733c
            O0.e$a r4 = O0.c.a.f14350m
            r5 = 0
            S.z r3 = S.C2099x.a(r3, r4, r7, r5)
            long r4 = r7.m()
            int r4 = java.lang.Long.hashCode(r4)
            z0.J0 r5 = r7.q()
            O0.i r2 = O0.h.c(r2, r7)
            o1.g$a r6 = p291o1.InterfaceC5563g.f66765I
            r6.getClass()
            o1.E$a r6 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r8 = r7.k()
            if (r8 == 0) goto L136
            r7.G()
            boolean r8 = r7.g()
            if (r8 == 0) goto L98
            r7.H(r6)
            goto L9b
        L98:
            r7.r()
        L9b:
            o1.g$a$c r6 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r3, r6, r7)
            o1.g$a$e r3 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r5, r3, r7)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r4)
            o1.g$a$b r4 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r7, r3, r4)
            o1.g$a$a r3 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r7, r3)
            o1.g$a$d r3 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r2, r3, r7)
            java.util.HashMap<java.lang.String, java.lang.String> r2 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment.f38841g
            z0.t0<java.lang.String> r2 = r14.f39324b
            java.lang.Object r3 = r2.getValue()
            r4 = r3
            java.lang.String r4 = (java.lang.String) r4
            z0.t0<java.lang.Boolean> r3 = r14.f39325c
            java.lang.Object r3 = r3.getValue()
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r8 = r3.booleanValue()
            r3 = -1541357678(0xffffffffa420bf92, float:-3.4856736E-17)
            r7.P(r3)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment r3 = r14.f39323a
            boolean r5 = r7.C(r3)
            java.lang.Object r6 = r7.A()
            z0.n$a$a r9 = p506z0.InterfaceC6988n.a.f86081a
            if (r5 != 0) goto Le5
            if (r6 != r9) goto Led
        Le5:
            Ba.a0 r6 = new Ba.a0
            r6.<init>(r3, r1)
            r7.t(r6)
        Led:
            r5 = r6
            oi.l r5 = (p308oi.l) r5
            r7.J()
            r6 = -1541374067(0xffffffffa4207f8d, float:-3.480251E-17)
            r7.P(r6)
            boolean r6 = r7.C(r3)
            java.lang.Object r10 = r7.A()
            if (r6 != 0) goto L105
            if (r10 != r9) goto L10f
        L105:
            a3.b r10 = new a3.b
            z0.t0<java.lang.Boolean> r14 = r14.f39326d
            r10.<init>(r3, r14, r2, r0)
            r7.t(r10)
        L10f:
            r6 = r10
            oi.l r6 = (p308oi.l) r6
            r14 = -1541359864(0xffffffffa420b708, float:-3.4849503E-17)
            java.lang.Object r14 = A.b.c(r7, r14)
            if (r14 != r9) goto L123
            Ba.c0 r14 = new Ba.c0
            r14.<init>(r2, r1)
            r7.t(r14)
        L123:
            oi.l r14 = (p308oi.l) r14
            r7.J()
            r10 = 24582(0x6006, float:3.4447E-41)
            r9 = r7
            r7 = r14
            r3.t1(r4, r5, r6, r7, r8, r9, r10)
            r7 = r9
            r7.u()
        L133:
            kotlin.Unit r14 = kotlin.Unit.f62964a
            return r14
        L136:
            Nj.K.g()
            r14 = 0
            throw r14
    }
}
