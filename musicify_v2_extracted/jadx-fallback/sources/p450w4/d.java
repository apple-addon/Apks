package p450w4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d implements p450w4.h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Uf.C2488n f80214c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uf.E<Uf.E<B3.a>> f80215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f80216b;

    static {
            Uf.h0 r0 = Uf.h0.f22792a
            F9.h r1 = new F9.h
            r2 = 5
            r1.<init>(r2)
            r0.getClass()
            Uf.n r2 = new Uf.n
            r2.<init>(r1, r0)
            p450w4.d.f80214c = r2
            return
    }

    public d(Uf.l0 r21) {
            r20 = this;
            r0 = r20
            r1 = r21
            r2 = 2
            r3 = 0
            r4 = 1
            r0.<init>()
            int r5 = r1.f22822d
            r8 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r5 != r4) goto L91
            Uf.E$b r1 = r1.B(r3)
            java.lang.Object r5 = r1.next()
            boolean r10 = r1.hasNext()
            if (r10 != 0) goto L56
            w4.c r5 = (p450w4.c) r5
            long r10 = r5.f80211b
            int r1 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            if (r1 != 0) goto L2c
            r6 = 0
            goto L2d
        L2c:
            r6 = r10
        L2d:
            long r10 = r5.f80212c
            int r1 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            Uf.E<B3.a> r5 = r5.f80210a
            if (r1 != 0) goto L42
            Uf.l0 r1 = Uf.E.E(r5)
            r0.f80215a = r1
            long[] r1 = new long[r4]
            r1[r3] = r6
            r0.f80216b = r1
            return
        L42:
            Uf.E$b r1 = Uf.E.f22670b
            Uf.l0 r1 = Uf.l0.f22820e
            Uf.l0 r1 = Uf.E.F(r5, r1)
            r0.f80215a = r1
            long r10 = r10 + r6
            long[] r1 = new long[r2]
            r1[r3] = r6
            r1[r4] = r10
            r0.f80216b = r1
            return
        L56:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "expected one element but was: <"
            r0.<init>(r2)
            r0.append(r5)
        L60:
            r2 = 4
            if (r3 >= r2) goto L77
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L77
            java.lang.String r2 = ", "
            r0.append(r2)
            java.lang.Object r2 = r1.next()
            r0.append(r2)
            int r3 = r3 + r4
            goto L60
        L77:
            boolean r1 = r1.hasNext()
            if (r1 == 0) goto L82
            java.lang.String r1 = ", ..."
            r0.append(r1)
        L82:
            r1 = 62
            r0.append(r1)
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        L91:
            int r5 = r5 * r2
            long[] r2 = new long[r5]
            r0.f80216b = r2
            r10 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            java.util.Arrays.fill(r2, r10)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            Uf.n r5 = p450w4.d.f80214c
            Uf.l0 r1 = Uf.E.I(r5, r1)
            r5 = r3
        Laa:
            int r10 = r1.f22822d
            if (r3 >= r10) goto L10f
            java.lang.Object r10 = r1.get(r3)
            w4.c r10 = (p450w4.c) r10
            long r11 = r10.f80211b
            int r13 = (r11 > r8 ? 1 : (r11 == r8 ? 0 : -1))
            if (r13 != 0) goto Lbc
            r11 = 0
        Lbc:
            long r13 = r10.f80212c
            long r15 = r11 + r13
            Uf.E<B3.a> r10 = r10.f80210a
            r17 = r4
            if (r5 == 0) goto Lf0
            long[] r4 = r0.f80216b
            int r6 = r5 + (-1)
            r18 = r4[r6]
            int r4 = (r18 > r11 ? 1 : (r18 == r11 ? 0 : -1))
            if (r4 >= 0) goto Ld1
            goto Lf0
        Ld1:
            if (r4 != 0) goto Le3
            java.lang.Object r4 = r2.get(r6)
            Uf.E r4 = (Uf.E) r4
            boolean r4 = r4.isEmpty()
            if (r4 == 0) goto Le3
            r2.set(r6, r10)
            goto Lfa
        Le3:
            java.lang.String r4 = "Truncating unsupported overlapping cues."
            C3.C1005x.g(r4)
            long[] r4 = r0.f80216b
            r4[r6] = r11
            r2.set(r6, r10)
            goto Lfa
        Lf0:
            long[] r4 = r0.f80216b
            int r6 = r5 + 1
            r4[r5] = r11
            r2.add(r10)
            r5 = r6
        Lfa:
            int r4 = (r13 > r8 ? 1 : (r13 == r8 ? 0 : -1))
            if (r4 == 0) goto L10a
            long[] r4 = r0.f80216b
            int r6 = r5 + 1
            r4[r5] = r15
            Uf.l0 r4 = Uf.l0.f22820e
            r2.add(r4)
            r5 = r6
        L10a:
            int r3 = r3 + 1
            r4 = r17
            goto Laa
        L10f:
            Uf.E r1 = Uf.E.y(r2)
            r0.f80215a = r1
            return
    }

    @Override // p450w4.h
    public final java.util.List getCues(long r3) {
            r2 = this;
            r0 = 0
            long[] r1 = r2.f80216b
            int r3 = C3.d0.f(r1, r3, r0)
            r4 = -1
            if (r3 != r4) goto Lf
            Uf.E$b r2 = Uf.E.f22670b
            Uf.l0 r2 = Uf.l0.f22820e
            return r2
        Lf:
            Uf.E<Uf.E<B3.a>> r2 = r2.f80215a
            java.lang.Object r2 = r2.get(r3)
            Uf.E r2 = (Uf.E) r2
            return r2
    }

    @Override // p450w4.h
    public final long getEventTime(int r2) {
            r1 = this;
            Uf.E<Uf.E<B3.a>> r0 = r1.f80215a
            int r0 = r0.size()
            if (r2 >= r0) goto La
            r0 = 1
            goto Lb
        La:
            r0 = 0
        Lb:
            F3.m.n(r0)
            long[] r1 = r1.f80216b
            r1 = r1[r2]
            return r1
    }

    @Override // p450w4.h
    public final int getEventTimeCount() {
            r0 = this;
            Uf.E<Uf.E<B3.a>> r0 = r0.f80215a
            int r0 = r0.size()
            return r0
    }

    @Override // p450w4.h
    public final int getNextEventTimeIndex(long r3) {
            r2 = this;
            long[] r0 = r2.f80216b
            r1 = 0
            int r3 = C3.d0.b(r0, r3, r1)
            Uf.E<Uf.E<B3.a>> r2 = r2.f80215a
            int r2 = r2.size()
            if (r3 >= r2) goto L10
            return r3
        L10:
            r2 = -1
            return r2
    }
}
