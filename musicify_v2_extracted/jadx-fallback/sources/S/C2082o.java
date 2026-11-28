package S;

/* JADX INFO: renamed from: S.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2082o implements p252m1.InterfaceC5434a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O0.c f18826a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f18827b;

    public C2082o(O0.c r1, boolean r2) {
            r0 = this;
            r0.<init>()
            r0.f18826a = r1
            r0.f18827b = r2
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L1d
        L3:
            boolean r0 = r3 instanceof S.C2082o
            if (r0 != 0) goto L8
            goto L1b
        L8:
            S.o r3 = (S.C2082o) r3
            O0.c r0 = r3.f18826a
            O0.c r1 = r2.f18826a
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 != 0) goto L15
            goto L1b
        L15:
            boolean r2 = r2.f18827b
            boolean r3 = r3.f18827b
            if (r2 == r3) goto L1d
        L1b:
            r2 = 0
            return r2
        L1d:
            r2 = 1
            return r2
    }

    @Override // p252m1.InterfaceC5434a0
    public final p252m1.InterfaceC5436b0 h(p252m1.InterfaceC5440d0 r18, java.util.List<? extends p252m1.Z> r19, long r20) {
            r17 = this;
            r3 = r18
            r2 = r19
            r0 = 1
            boolean r1 = r2.isEmpty()
            bi.y r7 = p042bi.y.f36259a
            if (r1 == 0) goto L1f
            int r1 = O1.a.j(r20)
            int r2 = O1.a.i(r20)
            Q9.k r4 = new Q9.k
            r4.<init>(r0)
            m1.b0 r0 = r3.G0(r1, r2, r7, r4)
            return r0
        L1f:
            r6 = r17
            boolean r1 = r6.f18827b
            if (r1 == 0) goto L28
            r4 = r20
            goto L2f
        L28:
            r4 = -8589934589(0xfffffffe00000003, double:NaN)
            long r4 = r20 & r4
        L2f:
            int r1 = r2.size()
            r9 = 0
            if (r1 != r0) goto La4
            java.lang.Object r1 = r2.get(r9)
            r2 = r1
            m1.Z r2 = (p252m1.Z) r2
            F.K<O0.c, m1.a0> r1 = S.C2076l.f18798a
            java.lang.Object r1 = r2.d()
            boolean r10 = r1 instanceof S.C2069i
            if (r10 == 0) goto L4b
            r8 = r1
            S.i r8 = (S.C2069i) r8
            goto L4c
        L4b:
            r8 = 0
        L4c:
            if (r8 == 0) goto L51
            boolean r1 = r8.f18781M
            goto L52
        L51:
            r1 = r9
        L52:
            if (r1 != 0) goto L70
            m1.y0 r0 = r2.z(r4)
            int r1 = O1.a.j(r20)
            int r4 = r0.f65019a
            int r1 = java.lang.Math.max(r1, r4)
            int r4 = O1.a.i(r20)
            int r5 = r0.f65020b
            int r4 = java.lang.Math.max(r4, r5)
        L6c:
            r5 = r4
            r4 = r1
            r1 = r0
            goto L9a
        L70:
            int r1 = O1.a.j(r20)
            int r4 = O1.a.i(r20)
            int r5 = O1.a.j(r20)
            int r8 = O1.a.i(r20)
            if (r5 < 0) goto L84
            r10 = r0
            goto L85
        L84:
            r10 = r9
        L85:
            if (r8 < 0) goto L88
            goto L89
        L88:
            r0 = r9
        L89:
            r0 = r0 & r10
            if (r0 != 0) goto L91
            java.lang.String r0 = "width and height must be >= 0"
            O1.i.a(r0)
        L91:
            long r8 = O1.b.h(r5, r5, r8, r8)
            m1.y0 r0 = r2.z(r8)
            goto L6c
        L9a:
            S.m r0 = new S.m
            r0.<init>(r1, r2, r3, r4, r5, r6)
            m1.b0 r0 = r3.G0(r4, r5, r7, r0)
            return r0
        La4:
            int r1 = r2.size()
            m1.y0[] r1 = new p252m1.y0[r1]
            kotlin.jvm.internal.D r6 = new kotlin.jvm.internal.D
            r6.<init>()
            int r10 = O1.a.j(r20)
            r6.f62967a = r10
            kotlin.jvm.internal.D r10 = new kotlin.jvm.internal.D
            r10.<init>()
            int r11 = O1.a.i(r20)
            r10.f62967a = r11
            r11 = r2
            java.util.Collection r11 = (java.util.Collection) r11
            int r12 = r11.size()
            r13 = r9
            r14 = r13
        Lc9:
            if (r13 >= r12) goto L10b
            java.lang.Object r15 = r2.get(r13)
            m1.Z r15 = (p252m1.Z) r15
            F.K<O0.c, m1.a0> r16 = S.C2076l.f18798a
            r16 = r0
            java.lang.Object r0 = r15.d()
            boolean r8 = r0 instanceof S.C2069i
            if (r8 == 0) goto Le0
            S.i r0 = (S.C2069i) r0
            goto Le1
        Le0:
            r0 = 0
        Le1:
            if (r0 == 0) goto Le6
            boolean r0 = r0.f18781M
            goto Le7
        Le6:
            r0 = r9
        Le7:
            if (r0 != 0) goto L104
            m1.y0 r0 = r15.z(r4)
            r1[r13] = r0
            int r8 = r6.f62967a
            int r15 = r0.f65019a
            int r8 = java.lang.Math.max(r8, r15)
            r6.f62967a = r8
            int r8 = r10.f62967a
            int r0 = r0.f65020b
            int r0 = java.lang.Math.max(r8, r0)
            r10.f62967a = r0
            goto L106
        L104:
            r14 = r16
        L106:
            int r13 = r13 + 1
            r0 = r16
            goto Lc9
        L10b:
            r16 = r0
            if (r14 == 0) goto L150
            int r0 = r6.f62967a
            r4 = 2147483647(0x7fffffff, float:NaN)
            if (r0 == r4) goto L118
            r5 = r0
            goto L119
        L118:
            r5 = r9
        L119:
            int r8 = r10.f62967a
            if (r8 == r4) goto L11f
            r4 = r8
            goto L120
        L11f:
            r4 = r9
        L120:
            long r4 = O1.b.a(r5, r0, r4, r8)
            int r0 = r11.size()
            r8 = r9
        L129:
            if (r8 >= r0) goto L150
            java.lang.Object r11 = r2.get(r8)
            m1.Z r11 = (p252m1.Z) r11
            F.K<O0.c, m1.a0> r12 = S.C2076l.f18798a
            java.lang.Object r12 = r11.d()
            boolean r13 = r12 instanceof S.C2069i
            if (r13 == 0) goto L13e
            S.i r12 = (S.C2069i) r12
            goto L13f
        L13e:
            r12 = 0
        L13f:
            if (r12 == 0) goto L144
            boolean r12 = r12.f18781M
            goto L145
        L144:
            r12 = r9
        L145:
            if (r12 == 0) goto L14d
            m1.y0 r11 = r11.z(r4)
            r1[r8] = r11
        L14d:
            int r8 = r8 + 1
            goto L129
        L150:
            int r8 = r6.f62967a
            int r9 = r10.f62967a
            S.n r0 = new S.n
            r4 = r6
            r5 = r10
            r6 = r17
            r0.<init>(r1, r2, r3, r4, r5, r6)
            m1.b0 r0 = r3.G0(r8, r9, r7, r0)
            return r0
    }

    public final int hashCode() {
            r1 = this;
            O0.c r0 = r1.f18826a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            boolean r1 = r1.f18827b
            int r1 = java.lang.Boolean.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "BoxMeasurePolicy(alignment="
            r0.<init>(r1)
            O0.c r1 = r2.f18826a
            r0.append(r1)
            java.lang.String r1 = ", propagateMinConstraints="
            r0.append(r1)
            boolean r2 = r2.f18827b
            r1 = 41
            java.lang.String r2 = I8.a.a(r0, r2, r1)
            return r2
    }
}
