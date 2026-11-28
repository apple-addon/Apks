package T3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements T3.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Uf.C2496w f20814b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.ArrayList f20815a;

    static {
            Uf.h0 r0 = Uf.h0.f22792a
            J3.l r1 = new J3.l
            r1.<init>()
            r0.getClass()
            Uf.n r2 = new Uf.n
            r2.<init>(r1, r0)
            Uf.p0 r0 = Uf.p0.f22856a
            J3.m r1 = new J3.m
            r3 = 1
            r1.<init>(r3)
            r0.getClass()
            Uf.n r3 = new Uf.n
            r3.<init>(r1, r0)
            Uf.w r0 = new Uf.w
            r0.<init>(r2, r3)
            T3.c.f20814b = r0
            return
    }

    public c() {
            r1 = this;
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f20815a = r0
            return
    }

    @Override // T3.a
    public final Uf.E<B3.a> a(long r7) {
            r6 = this;
            java.util.ArrayList r6 = r6.f20815a
            boolean r0 = r6.isEmpty()
            if (r0 != 0) goto L63
            r0 = 0
            java.lang.Object r1 = r6.get(r0)
            w4.c r1 = (p450w4.c) r1
            long r1 = r1.f80211b
            int r1 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r1 >= 0) goto L16
            goto L63
        L16:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r2 = r0
        L1c:
            int r3 = r6.size()
            if (r2 >= r3) goto L41
            java.lang.Object r3 = r6.get(r2)
            w4.c r3 = (p450w4.c) r3
            long r4 = r3.f80211b
            int r4 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r4 < 0) goto L37
            long r4 = r3.f80213d
            int r4 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r4 >= 0) goto L37
            r1.add(r3)
        L37:
            long r3 = r3.f80211b
            int r3 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r3 >= 0) goto L3e
            goto L41
        L3e:
            int r2 = r2 + 1
            goto L1c
        L41:
            Uf.w r6 = T3.c.f20814b
            Uf.l0 r6 = Uf.E.I(r6, r1)
            Uf.E$a r7 = new Uf.E$a
            r7.<init>()
        L4c:
            int r8 = r6.f22822d
            if (r0 >= r8) goto L5e
            java.lang.Object r8 = r6.get(r0)
            w4.c r8 = (p450w4.c) r8
            Uf.E<B3.a> r8 = r8.f80210a
            r7.e(r8)
            int r0 = r0 + 1
            goto L4c
        L5e:
            Uf.l0 r6 = r7.g()
            return r6
        L63:
            Uf.E$b r6 = Uf.E.f22670b
            Uf.l0 r6 = Uf.l0.f22820e
            return r6
    }

    @Override // T3.a
    public final long b(long r9) {
            r8 = this;
            java.util.ArrayList r8 = r8.f20815a
            boolean r0 = r8.isEmpty()
            if (r0 != 0) goto L49
            r0 = 0
            java.lang.Object r1 = r8.get(r0)
            w4.c r1 = (p450w4.c) r1
            long r1 = r1.f80211b
            int r1 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r1 >= 0) goto L16
            goto L49
        L16:
            java.lang.Object r1 = r8.get(r0)
            w4.c r1 = (p450w4.c) r1
            long r1 = r1.f80211b
        L1e:
            int r3 = r8.size()
            if (r0 >= r3) goto L48
            java.lang.Object r3 = r8.get(r0)
            w4.c r3 = (p450w4.c) r3
            long r3 = r3.f80211b
            java.lang.Object r5 = r8.get(r0)
            w4.c r5 = (p450w4.c) r5
            long r5 = r5.f80213d
            int r7 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r7 > 0) goto L3d
            long r1 = java.lang.Math.max(r1, r5)
            goto L45
        L3d:
            int r5 = (r3 > r9 ? 1 : (r3 == r9 ? 0 : -1))
            if (r5 > 0) goto L48
            long r1 = java.lang.Math.max(r1, r3)
        L45:
            int r0 = r0 + 1
            goto L1e
        L48:
            return r1
        L49:
            r8 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            return r8
    }

    @Override // T3.a
    public final boolean c(p450w4.c r10, long r11) {
            r9 = this;
            long r0 = r10.f80211b
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r5 = 0
            r6 = 1
            if (r4 == 0) goto Lf
            r4 = r6
            goto L10
        Lf:
            r4 = r5
        L10:
            F3.m.n(r4)
            long r7 = r10.f80212c
            int r2 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r2 == 0) goto L1b
            r2 = r6
            goto L1c
        L1b:
            r2 = r5
        L1c:
            F3.m.n(r2)
            int r2 = (r0 > r11 ? 1 : (r0 == r11 ? 0 : -1))
            if (r2 > 0) goto L2b
            long r2 = r10.f80213d
            int r11 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r11 >= 0) goto L2b
            r11 = r6
            goto L2c
        L2b:
            r11 = r5
        L2c:
            java.util.ArrayList r9 = r9.f20815a
            int r12 = r9.size()
            int r12 = r12 - r6
        L33:
            if (r12 < 0) goto L49
            java.lang.Object r2 = r9.get(r12)
            w4.c r2 = (p450w4.c) r2
            long r2 = r2.f80211b
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 < 0) goto L46
            int r12 = r12 + r6
            r9.add(r12, r10)
            return r11
        L46:
            int r12 = r12 + (-1)
            goto L33
        L49:
            r9.add(r5, r10)
            return r11
    }

    @Override // T3.a
    public final void clear() {
            r0 = this;
            java.util.ArrayList r0 = r0.f20815a
            r0.clear()
            return
    }

    @Override // T3.a
    public final long d(long r11) {
            r10 = this;
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r2 = 0
            r3 = r0
        L7:
            java.util.ArrayList r5 = r10.f20815a
            int r6 = r5.size()
            if (r2 >= r6) goto L40
            java.lang.Object r6 = r5.get(r2)
            w4.c r6 = (p450w4.c) r6
            long r6 = r6.f80211b
            java.lang.Object r5 = r5.get(r2)
            w4.c r5 = (p450w4.c) r5
            long r8 = r5.f80213d
            int r5 = (r11 > r6 ? 1 : (r11 == r6 ? 0 : -1))
            if (r5 >= 0) goto L2f
            int r10 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r10 != 0) goto L29
            r3 = r6
            goto L40
        L29:
            long r10 = java.lang.Math.min(r3, r6)
            r3 = r10
            goto L40
        L2f:
            int r5 = (r11 > r8 ? 1 : (r11 == r8 ? 0 : -1))
            if (r5 >= 0) goto L3d
            int r5 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r5 != 0) goto L39
            r3 = r8
            goto L3d
        L39:
            long r3 = java.lang.Math.min(r3, r8)
        L3d:
            int r2 = r2 + 1
            goto L7
        L40:
            int r10 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r10 == 0) goto L45
            return r3
        L45:
            r10 = -9223372036854775808
            return r10
    }

    @Override // T3.a
    public final void e(long r6) {
            r5 = this;
            r0 = 0
        L1:
            java.util.ArrayList r1 = r5.f20815a
            int r2 = r1.size()
            if (r0 >= r2) goto L2d
            java.lang.Object r2 = r1.get(r0)
            w4.c r2 = (p450w4.c) r2
            long r2 = r2.f80211b
            int r2 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r2 <= 0) goto L27
            java.lang.Object r3 = r1.get(r0)
            w4.c r3 = (p450w4.c) r3
            long r3 = r3.f80213d
            int r3 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r3 <= 0) goto L27
            r1.remove(r0)
            int r0 = r0 + (-1)
            goto L2a
        L27:
            if (r2 >= 0) goto L2a
            goto L2d
        L2a:
            int r0 = r0 + 1
            goto L1
        L2d:
            return
    }
}
