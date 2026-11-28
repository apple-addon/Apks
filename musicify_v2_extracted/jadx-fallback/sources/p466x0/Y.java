package p466x0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Y implements S1.S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f82571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final O1.c f82572b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f82573c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p009a7.b f82574d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p466x0.C6732f f82575e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p466x0.C6732f f82576f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p466x0.I0 f82577g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p466x0.I0 f82578h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p466x0.C6734g f82579j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p466x0.C6734g f82580k;
    public final p466x0.C6734g l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final p466x0.J0 f82581x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final p466x0.J0 f82582y;

    public Y() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public Y(long r4, O1.c r6, p009a7.b r7) {
            r3 = this;
            float r0 = p446w0.C6431j2.f79280a
            int r0 = r6.x0(r0)
            r3.<init>()
            r3.f82571a = r4
            r3.f82572b = r6
            r3.f82573c = r0
            r3.f82574d = r7
            r7 = 32
            long r1 = r4 >> r7
            int r7 = (int) r1
            float r7 = java.lang.Float.intBitsToFloat(r7)
            int r7 = r6.x0(r7)
            x0.f r1 = new x0.f
            O0.e$a r2 = O0.c.a.f14350m
            r1.<init>(r2, r2, r7)
            r3.f82575e = r1
            x0.f r1 = new x0.f
            O0.e$a r2 = O0.c.a.f14352o
            r1.<init>(r2, r2, r7)
            r3.f82576f = r1
            x0.I0 r7 = new x0.I0
            O0.d$a r1 = O0.a.f14336c
            r7.<init>(r1)
            r3.f82577g = r7
            x0.I0 r7 = new x0.I0
            O0.d$a r1 = O0.a.f14337d
            r7.<init>(r1)
            r3.f82578h = r7
            r1 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r1
            int r4 = (int) r4
            float r4 = java.lang.Float.intBitsToFloat(r4)
            int r4 = r6.x0(r4)
            x0.g r5 = new x0.g
            O0.e$b r6 = O0.c.a.f14348j
            O0.e$b r7 = O0.c.a.l
            r5.<init>(r6, r7, r4)
            r3.f82579j = r5
            x0.g r5 = new x0.g
            r5.<init>(r7, r6, r4)
            r3.f82580k = r5
            x0.g r5 = new x0.g
            O0.e$b r1 = O0.c.a.f14349k
            r5.<init>(r1, r6, r4)
            r3.l = r5
            x0.J0 r4 = new x0.J0
            r4.<init>(r6, r0)
            r3.f82581x = r4
            x0.J0 r4 = new x0.J0
            r4.<init>(r7, r0)
            r3.f82582y = r4
            return
    }

    @Override // S1.S
    public final long a(O1.k r20, long r21, O1.n r23, long r24) {
            r19 = this;
            r0 = r19
            r7 = r24
            r9 = 3
            r10 = 0
            r11 = 1
            r12 = 2
            long r1 = r20.a()
            r13 = 32
            long r1 = r1 >> r13
            int r1 = (int) r1
            long r2 = r21 >> r13
            int r14 = (int) r2
            int r2 = r14 / 2
            if (r1 >= r2) goto L1a
            x0.I0 r1 = r0.f82577g
            goto L1c
        L1a:
            x0.I0 r1 = r0.f82578h
        L1c:
            x0.f r2 = r0.f82575e
            x0.f r3 = r0.f82576f
            x0.g0[] r4 = new p466x0.InterfaceC6735g0[r9]
            r4[r10] = r2
            r4[r11] = r3
            r4[r12] = r1
            java.util.List r15 = p042bi.o.t(r4)
            r1 = r15
            java.util.Collection r1 = (java.util.Collection) r1
            int r1 = r1.size()
            r2 = r10
        L34:
            if (r2 >= r1) goto L63
            java.lang.Object r3 = r15.get(r2)
            x0.g0 r3 = (p466x0.InterfaceC6735g0) r3
            long r4 = r7 >> r13
            int r5 = (int) r4
            r6 = r23
            r16 = r1
            r1 = r3
            r17 = r9
            r3 = r21
            r9 = r2
            r2 = r20
            int r1 = r1.a(r2, r3, r5, r6)
            int r6 = p042bi.o.s(r15)
            if (r9 == r6) goto L6a
            if (r1 < 0) goto L5b
            int r5 = r5 + r1
            if (r5 > r14) goto L5b
            goto L6a
        L5b:
            int r1 = r9 + 1
            r2 = r1
            r1 = r16
            r9 = r17
            goto L34
        L63:
            r2 = r20
            r3 = r21
            r17 = r9
            r1 = r10
        L6a:
            long r5 = r2.a()
            r14 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r5 = r5 & r14
            int r5 = (int) r5
            r6 = r10
            r9 = r11
            long r10 = r3 & r14
            int r10 = (int) r10
            int r11 = r10 / 2
            if (r5 >= r11) goto L81
            x0.J0 r5 = r0.f82581x
            goto L83
        L81:
            x0.J0 r5 = r0.f82582y
        L83:
            x0.g r11 = r0.f82579j
            r23 = r6
            x0.g r6 = r0.f82580k
            r16 = r9
            x0.g r9 = r0.l
            r18 = r12
            r12 = 4
            x0.h0[] r12 = new p466x0.InterfaceC6737h0[r12]
            r12[r23] = r11
            r12[r16] = r6
            r12[r18] = r9
            r12[r17] = r5
            java.util.List r5 = p042bi.o.t(r12)
            r6 = r5
            java.util.Collection r6 = (java.util.Collection) r6
            int r6 = r6.size()
            r9 = r23
        La7:
            if (r9 >= r6) goto Ld1
            java.lang.Object r11 = r5.get(r9)
            x0.h0 r11 = (p466x0.InterfaceC6737h0) r11
            r12 = r13
            r17 = r14
            long r13 = r7 & r17
            int r13 = (int) r13
            int r11 = r11.a(r2, r3, r13)
            int r14 = p042bi.o.s(r5)
            if (r9 == r14) goto Lcf
            int r14 = r0.f82573c
            if (r11 < r14) goto Lc9
            int r13 = r13 + r11
            int r14 = r10 - r14
            if (r13 > r14) goto Lc9
            goto Lcf
        Lc9:
            int r9 = r9 + 1
            r13 = r12
            r14 = r17
            goto La7
        Lcf:
            r10 = r11
            goto Ld6
        Ld1:
            r12 = r13
            r17 = r14
            r10 = r23
        Ld6:
            long r3 = (long) r1
            long r3 = r3 << r12
            long r5 = (long) r10
            long r5 = r5 & r17
            long r3 = r3 | r5
            O1.k r1 = C3.C0984b.b(r3, r7)
            a7.b r0 = r0.f82574d
            r0.invoke(r2, r1)
            return r3
    }

    public final boolean equals(java.lang.Object r7) {
            r6 = this;
            if (r6 != r7) goto L3
            goto L30
        L3:
            boolean r0 = r7 instanceof p466x0.Y
            r1 = 0
            if (r0 != 0) goto L9
            goto L2f
        L9:
            x0.Y r7 = (p466x0.Y) r7
            long r2 = r7.f82571a
            long r4 = r6.f82571a
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r0 != 0) goto L32
            O1.c r0 = r6.f82572b
            O1.c r2 = r7.f82572b
            boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
            if (r0 != 0) goto L1e
            goto L2f
        L1e:
            int r0 = r6.f82573c
            int r2 = r7.f82573c
            if (r0 == r2) goto L25
            goto L2f
        L25:
            a7.b r6 = r6.f82574d
            a7.b r7 = r7.f82574d
            boolean r6 = kotlin.jvm.internal.l.c(r6, r7)
            if (r6 != 0) goto L30
        L2f:
            return r1
        L30:
            r6 = 1
            return r6
        L32:
            return r1
    }

    public final int hashCode() {
            r3 = this;
            long r0 = r3.f82571a
            int r0 = java.lang.Long.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            O1.c r2 = r3.f82572b
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            int r0 = r3.f82573c
            int r0 = I.W.a(r0, r2, r1)
            a7.b r3 = r3.f82574d
            int r3 = r3.hashCode()
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "DropdownMenuPositionProvider(contentOffset="
            r0.<init>(r1)
            long r1 = r3.f82571a
            java.lang.String r1 = O1.g.a(r1)
            r0.append(r1)
            java.lang.String r1 = ", density="
            r0.append(r1)
            O1.c r1 = r3.f82572b
            r0.append(r1)
            java.lang.String r1 = ", verticalMargin="
            r0.append(r1)
            int r1 = r3.f82573c
            r0.append(r1)
            java.lang.String r1 = ", onPositionCalculated="
            r0.append(r1)
            a7.b r3 = r3.f82574d
            r0.append(r3)
            r3 = 41
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
