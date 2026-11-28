package p447w1;

/* JADX INFO: renamed from: w1.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6562q implements p447w1.L, java.lang.Iterable<java.util.Map.Entry<? extends p447w1.K<?>, ? extends java.lang.Object>>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F.K<p447w1.K<?>, java.lang.Object> f80178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public F.C1116y f80179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f80180c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f80181d;

    public C6562q() {
            r1 = this;
            r1.<init>()
            F.K r0 = F.W.b()
            r1.f80178a = r0
            return
    }

    @Override // p447w1.L
    public final <T> void d(p447w1.K<T> r4, T r5) {
            r3 = this;
            boolean r0 = r5 instanceof p447w1.C6546a
            F.K<w1.K<?>, java.lang.Object> r3 = r3.f80178a
            if (r0 == 0) goto L2e
            boolean r0 = r3.b(r4)
            if (r0 == 0) goto L2e
            java.lang.Object r0 = r3.d(r4)
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>"
            kotlin.jvm.internal.l.e(r0, r1)
            w1.a r0 = (p447w1.C6546a) r0
            w1.a r1 = new w1.a
            w1.a r5 = (p447w1.C6546a) r5
            java.lang.String r2 = r5.f80127a
            if (r2 != 0) goto L21
            java.lang.String r2 = r0.f80127a
        L21:
            T extends ai.f<? extends java.lang.Boolean> r5 = r5.f80128b
            if (r5 != 0) goto L27
            T extends ai.f<? extends java.lang.Boolean> r5 = r0.f80128b
        L27:
            r1.<init>(r2, r5)
            r3.m(r4, r1)
            goto L31
        L2e:
            r3.m(r4, r5)
        L31:
            r4.getClass()
            return
    }

    public final <T> boolean e(p447w1.K<T> r1) {
            r0 = this;
            F.K<w1.K<?>, java.lang.Object> r0 = r0.f80178a
            boolean r0 = r0.b(r1)
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L24
        L3:
            boolean r0 = r3 instanceof p447w1.C6562q
            if (r0 != 0) goto L8
            goto L22
        L8:
            w1.q r3 = (p447w1.C6562q) r3
            F.K<w1.K<?>, java.lang.Object> r0 = r3.f80178a
            F.K<w1.K<?>, java.lang.Object> r1 = r2.f80178a
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 != 0) goto L15
            goto L22
        L15:
            boolean r0 = r2.f80180c
            boolean r1 = r3.f80180c
            if (r0 == r1) goto L1c
            goto L22
        L1c:
            boolean r2 = r2.f80181d
            boolean r3 = r3.f80181d
            if (r2 == r3) goto L24
        L22:
            r2 = 0
            return r2
        L24:
            r2 = 1
            return r2
    }

    public final p447w1.C6562q f() {
            r17 = this;
            r0 = r17
            w1.q r1 = new w1.q
            r1.<init>()
            boolean r2 = r0.f80180c
            r1.f80180c = r2
            boolean r2 = r0.f80181d
            r1.f80181d = r2
            F.K<w1.K<?>, java.lang.Object> r2 = r1.f80178a
            r2.getClass()
            java.lang.String r3 = "from"
            F.K<w1.K<?>, java.lang.Object> r0 = r0.f80178a
            kotlin.jvm.internal.l.g(r0, r3)
            java.lang.Object[] r3 = r0.f3548b
            java.lang.Object[] r4 = r0.f3549c
            long[] r0 = r0.f3547a
            int r5 = r0.length
            int r5 = r5 + (-2)
            if (r5 < 0) goto L62
            r6 = 0
            r7 = r6
        L28:
            r8 = r0[r7]
            long r10 = ~r8
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r8
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L5d
            int r10 = r7 - r5
            int r10 = ~r10
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r12 = r6
        L42:
            if (r12 >= r10) goto L5b
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r8
            r15 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 >= 0) goto L57
            int r13 = r7 << 3
            int r13 = r13 + r12
            r14 = r3[r13]
            r13 = r4[r13]
            r2.m(r14, r13)
        L57:
            long r8 = r8 >> r11
            int r12 = r12 + 1
            goto L42
        L5b:
            if (r10 != r11) goto L62
        L5d:
            if (r7 == r5) goto L62
            int r7 = r7 + 1
            goto L28
        L62:
            return r1
    }

    public final <T> T g(p447w1.K<T> r3) {
            r2 = this;
            F.K<w1.K<?>, java.lang.Object> r2 = r2.f80178a
            java.lang.Object r2 = r2.d(r3)
            if (r2 == 0) goto L9
            return r2
        L9:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Key not present: "
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r3 = " - consider getOrElse or getOrNull"
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r2.<init>(r3)
            throw r2
    }

    public final int hashCode() {
            r3 = this;
            F.K<w1.K<?>, java.lang.Object> r0 = r3.f80178a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            boolean r2 = r3.f80180c
            int r0 = F9.j.b(r0, r1, r2)
            boolean r3 = r3.f80181d
            int r3 = java.lang.Boolean.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }

    @Override // java.lang.Iterable
    public final java.util.Iterator<java.util.Map.Entry<? extends p447w1.K<?>, ? extends java.lang.Object>> iterator() {
            r2 = this;
            F.y r0 = r2.f80179b
            if (r0 != 0) goto L11
            F.K<w1.K<?>, java.lang.Object> r0 = r2.f80178a
            r0.getClass()
            F.y r1 = new F.y
            r1.<init>(r0)
            r2.f80179b = r1
            r0 = r1
        L11:
            java.util.Set r2 = r0.entrySet()
            F.d r2 = (F.C1096d) r2
            java.util.Iterator r2 = r2.iterator()
            return r2
    }

    public final <T> T q(p447w1.K<T> r1, p308oi.a<? extends T> r2) {
            r0 = this;
            F.K<w1.K<?>, java.lang.Object> r0 = r0.f80178a
            java.lang.Object r0 = r0.d(r1)
            if (r0 != 0) goto Lc
            java.lang.Object r0 = r2.invoke()
        Lc:
            return r0
    }

    public final void s(p447w1.C6562q r17) {
            r16 = this;
            r0 = r17
            F.K<w1.K<?>, java.lang.Object> r0 = r0.f80178a
            java.lang.Object[] r1 = r0.f3548b
            java.lang.Object[] r2 = r0.f3549c
            long[] r0 = r0.f3547a
            int r3 = r0.length
            int r3 = r3 + (-2)
            if (r3 < 0) goto L69
            r5 = 0
        L10:
            r6 = r0[r5]
            long r8 = ~r6
            r10 = 7
            long r8 = r8 << r10
            long r8 = r8 & r6
            r10 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r8 = r8 & r10
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 == 0) goto L62
            int r8 = r5 - r3
            int r8 = ~r8
            int r8 = r8 >>> 31
            r9 = 8
            int r8 = 8 - r8
            r10 = 0
        L2a:
            if (r10 >= r8) goto L5d
            r11 = 255(0xff, double:1.26E-321)
            long r11 = r11 & r6
            r13 = 128(0x80, double:6.3E-322)
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 >= 0) goto L57
            int r11 = r5 << 3
            int r11 = r11 + r10
            r12 = r1[r11]
            r11 = r2[r11]
            w1.K r12 = (p447w1.K) r12
            r13 = r16
            F.K<w1.K<?>, java.lang.Object> r14 = r13.f80178a
            java.lang.Object r15 = r14.d(r12)
            java.lang.String r4 = "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsPropertyKey<kotlin.Any?>"
            kotlin.jvm.internal.l.e(r12, r4)
            oi.p<T, T, T> r4 = r12.f80115b
            java.lang.Object r4 = r4.invoke(r15, r11)
            if (r4 == 0) goto L59
            r14.m(r12, r4)
            goto L59
        L57:
            r13 = r16
        L59:
            long r6 = r6 >> r9
            int r10 = r10 + 1
            goto L2a
        L5d:
            r13 = r16
            if (r8 != r9) goto L69
            goto L64
        L62:
            r13 = r16
        L64:
            if (r5 == r3) goto L69
            int r5 = r5 + 1
            goto L10
        L69:
            return
    }

    public final java.lang.String toString() {
            r19 = this;
            r0 = r19
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            boolean r2 = r0.f80180c
            java.lang.String r3 = ", "
            if (r2 == 0) goto L14
            java.lang.String r2 = "mergeDescendants=true"
            r1.append(r2)
            r2 = r3
            goto L16
        L14:
            java.lang.String r2 = ""
        L16:
            boolean r4 = r0.f80181d
            if (r4 == 0) goto L23
            r1.append(r2)
            java.lang.String r2 = "isClearingSemantics=true"
            r1.append(r2)
            r2 = r3
        L23:
            F.K<w1.K<?>, java.lang.Object> r4 = r0.f80178a
            java.lang.Object[] r5 = r4.f3548b
            java.lang.Object[] r6 = r4.f3549c
            long[] r4 = r4.f3547a
            int r7 = r4.length
            int r7 = r7 + (-2)
            if (r7 < 0) goto L7d
            r9 = 0
        L31:
            r10 = r4[r9]
            long r12 = ~r10
            r14 = 7
            long r12 = r12 << r14
            long r12 = r12 & r10
            r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r12 = r12 & r14
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 == 0) goto L78
            int r12 = r9 - r7
            int r12 = ~r12
            int r12 = r12 >>> 31
            r13 = 8
            int r12 = 8 - r12
            r14 = 0
        L4b:
            if (r14 >= r12) goto L76
            r15 = 255(0xff, double:1.26E-321)
            long r15 = r15 & r10
            r17 = 128(0x80, double:6.3E-322)
            int r15 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
            if (r15 >= 0) goto L72
            int r15 = r9 << 3
            int r15 = r15 + r14
            r16 = r5[r15]
            r15 = r6[r15]
            r8 = r16
            w1.K r8 = (p447w1.K) r8
            r1.append(r2)
            java.lang.String r2 = r8.f80114a
            r1.append(r2)
            java.lang.String r2 = " : "
            r1.append(r2)
            r1.append(r15)
            r2 = r3
        L72:
            long r10 = r10 >> r13
            int r14 = r14 + 1
            goto L4b
        L76:
            if (r12 != r13) goto L7d
        L78:
            if (r9 == r7) goto L7d
            int r9 = r9 + 1
            goto L31
        L7d:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r0 = p378s7.x.f(r0)
            r2.append(r0)
            java.lang.String r0 = "{ "
            r2.append(r0)
            r2.append(r1)
            java.lang.String r0 = " }"
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            return r0
    }
}
