package Aa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class k implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f399b;

    public /* synthetic */ k(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f398a = r2
            r0.f399b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r22, java.lang.Object r23) {
            r21 = this;
            r0 = r21
            java.lang.String r1 = "entities"
            java.lang.Object r2 = r0.f399b
            r3 = 0
            int r0 = r0.f398a
            switch(r0) {
                case 0: goto L1d9;
                case 1: goto L25;
                default: goto Lc;
            }
        Lc:
            r0 = r22
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r4 = r23
            java.util.List r4 = (java.util.List) r4
            kotlin.jvm.internal.l.g(r4, r1)
            int r1 = com.apple.android.music.social.fragments.SocialProfileRoomFragment.f50080c
            com.apple.android.music.social.fragments.SocialProfileRoomFragment r2 = (com.apple.android.music.social.fragments.SocialProfileRoomFragment) r2
            r2.onLockupLongClicked(r0, r4, r3)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L25:
            r0 = r22
            i1.x r0 = (p173i1.x) r0
            r1 = r23
            U0.c r1 = (U0.c) r1
            java.lang.String r5 = "change"
            kotlin.jvm.internal.l.g(r0, r5)
            r0.a()
            Ck.t r2 = (Ck.C1034t) r2
            Ck.K<?> r5 = r2.f2402a
            long r0 = r1.f21743a
            z0.C0 r2 = r5.f2229m
            java.lang.Object r2 = r2.getValue()
            U0.c r2 = (U0.c) r2
            long r6 = r2.f21743a
            long r0 = U0.c.f(r6, r0)
            U0.c r2 = new U0.c
            r2.<init>(r0)
            z0.C0 r0 = r5.f2229m
            r0.setValue(r2)
            Ck.l r0 = r5.d()
            if (r0 != 0) goto L5b
            goto L1d0
        L5b:
            long r1 = r5.e()
            long r1 = r5.h(r1)
            r5.i(r1)
            long r6 = r0.d()
            r8 = 32
            long r9 = r6 >> r8
            int r9 = (int) r9
            float r9 = (float) r9
            r10 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r6 = r6 & r10
            int r6 = (int) r6
            float r6 = (float) r6
            int r7 = java.lang.Float.floatToRawIntBits(r9)
            long r12 = (long) r7
            int r6 = java.lang.Float.floatToRawIntBits(r6)
            long r6 = (long) r6
            long r12 = r12 << r8
            long r6 = r6 & r10
            long r6 = r6 | r12
            long r1 = U0.c.f(r6, r1)
            long r6 = r0.a()
            long r6 = O1.m.c(r6)
            long r6 = Ck.A0.c(r1, r6)
            Ck.n<T> r9 = r5.f2218a
            Ck.m r12 = r9.n0()
            Ck.a r13 = r5.f2222e
            Ck.s0 r12 = r12.l(r13)
            float r13 = r12.f2400a
            Ck.m r14 = r9.n0()
            boolean r14 = r14.b()
            r15 = 1
            if (r14 != 0) goto Lc1
            O1.n r14 = r5.f2225h
            r21 = r8
            O1.n r8 = O1.n.Rtl
            if (r14 != r8) goto Lbf
            O.D0 r8 = r5.f()
            O.D0 r14 = O.D0.Horizontal
            if (r8 != r14) goto Lbf
            goto Lc3
        Lbf:
            r8 = 0
            goto Lc4
        Lc1:
            r21 = r8
        Lc3:
            r8 = r15
        Lc4:
            if (r8 != r15) goto Lcf
            r22 = r10
            long r10 = r5.f2233q
            long r10 = U0.c.e(r6, r10)
            goto Ld9
        Lcf:
            r22 = r10
            if (r8 != 0) goto L1d3
            long r10 = r5.f2233q
            long r10 = U0.c.f(r1, r10)
        Ld9:
            O.D0 r8 = r5.f()
            Ck.m r14 = r9.n0()
            int r14 = r14.d()
            long r16 = Ck.A0.a(r8, r14)
            long r3 = r16 >> r21
            int r3 = (int) r3
            float r3 = (float) r3
            r4 = r9
            long r8 = r16 & r22
            int r8 = (int) r8
            float r8 = (float) r8
            int r3 = java.lang.Float.floatToRawIntBits(r3)
            long r14 = (long) r3
            int r3 = java.lang.Float.floatToRawIntBits(r8)
            r19 = r10
            long r9 = (long) r3
            long r14 = r14 << r21
            long r9 = r9 & r22
            long r9 = r9 | r14
            r14 = r19
            long r9 = U0.c.f(r14, r9)
            O.D0 r3 = r5.f()
            float r3 = Ck.A0.b(r9, r3)
            float r3 = r3 - r13
            r11 = 0
            int r13 = (r3 > r11 ? 1 : (r3 == r11 ? 0 : -1))
            if (r13 >= 0) goto L118
            r3 = r11
        L118:
            O.D0 r13 = r5.f()
            float r9 = Ck.A0.b(r9, r13)
            float r10 = r12.f2401b
            float r10 = r10 - r9
            int r9 = (r10 > r11 ? 1 : (r10 == r11 ? 0 : -1))
            if (r9 >= 0) goto L128
            r10 = r11
        L128:
            float r12 = r5.f2221d
            int r9 = (r3 > r12 ? 1 : (r3 == r12 ? 0 : -1))
            r14 = 1065353216(0x3f800000, float:1.0)
            r8 = 2
            Ck.u0 r13 = r5.f2223f
            if (r9 >= 0) goto L157
            Ck.u0$a r10 = Ck.u0.a.BACKWARD
            r9 = 1
            float r15 = (float) r9
            float r3 = r3 + r12
            float r8 = (float) r8
            float r12 = r12 * r8
            float r3 = r3 / r12
            float r3 = p425ui.j.g(r3, r11, r14)
            float r15 = r15 - r3
            r3 = 10
            float r3 = (float) r3
            float r15 = r15 * r3
            Ck.F r3 = new Ck.F
            r8 = 0
            r3.<init>(r5, r8)
            Ck.Q r8 = new Ck.Q
            r14 = 0
            r8.<init>(r5, r14)
            boolean r8 = r13.c(r10, r15, r3, r8)
            r18 = r8
            goto L18f
        L157:
            r3 = r14
            int r15 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r15 >= 0) goto L17e
            Ck.u0$a r15 = Ck.u0.a.FORWARD
            r9 = 1
            float r14 = (float) r9
            float r10 = r10 + r12
            float r8 = (float) r8
            float r12 = r12 * r8
            float r10 = r10 / r12
            float r3 = p425ui.j.g(r10, r11, r3)
            float r14 = r14 - r3
            r3 = 10
            float r3 = (float) r3
            float r14 = r14 * r3
            Ck.G r3 = new Ck.G
            r8 = 0
            r3.<init>(r5, r8)
            Ck.S r10 = new Ck.S
            r11 = 0
            r10.<init>(r5, r11)
            boolean r18 = r13.c(r15, r14, r3, r10)
            goto L18f
        L17e:
            r11 = 0
            r13.getClass()
            Ck.y0 r3 = new Ck.y0
            r3.<init>(r13, r11)
            Nj.G r10 = r13.f2413b
            r12 = 3
            Nj.C1699g.c(r10, r11, r11, r3, r12)
            r18 = 0
        L18f:
            Zj.c r3 = r5.f2227j
            boolean r10 = r3.f()
            if (r10 != 0) goto L198
            goto L1d0
        L198:
            Nj.J0 r10 = r13.f2415d
            if (r10 == 0) goto L1a5
            boolean r10 = r10.isActive()
            r9 = 1
            if (r10 != r9) goto L1a5
        L1a3:
            r14 = 0
            goto L1cd
        L1a5:
            if (r18 != 0) goto L1a3
            U0.d r6 = L0.a.d(r1, r6)
            Ck.m r1 = r4.n0()
            java.util.ArrayList r7 = r1.h()
            Ck.H r9 = new Ck.H
            r8 = 0
            r9.<init>(r0, r8)
            r10 = 4
            r8 = 0
            Ck.l r1 = Ck.K.c(r5, r6, r7, r8, r9, r10)
            if (r1 == 0) goto L1a3
            Ck.P r2 = new Ck.P
            r14 = 0
            r2.<init>(r5, r0, r1, r14)
            Nj.G r0 = r5.f2219b
            r12 = 3
            Nj.C1699g.c(r0, r14, r14, r2, r12)
        L1cd:
            r3.b(r14)
        L1d0:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L1d3:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L1d9:
            r0 = r22
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r3 = r23
            java.util.List r3 = (java.util.List) r3
            kotlin.jvm.internal.l.g(r3, r1)
            com.apple.android.music.room2.PathRoomFragment r2 = (com.apple.android.music.room2.PathRoomFragment) r2
            r14 = 0
            com.apple.android.music.room2.PathRoomFragment.access$onLockupLongClicked(r2, r0, r3, r14)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
