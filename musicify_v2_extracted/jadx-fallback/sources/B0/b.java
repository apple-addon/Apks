package B0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p287ni.b
public final class b<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F.K<java.lang.Object, java.lang.Object> f754a;

    public /* synthetic */ b(F.K r1) {
            r0 = this;
            r0.<init>()
            r0.f754a = r1
            return
    }

    public static final void a(F.K<java.lang.Object, java.lang.Object> r5, K r6, V r7) {
            int r0 = r5.i(r6)
            if (r0 >= 0) goto L8
            r1 = 1
            goto L9
        L8:
            r1 = 0
        L9:
            if (r1 == 0) goto Ld
            r2 = 0
            goto L11
        Ld:
            java.lang.Object[] r2 = r5.f3549c
            r2 = r2[r0]
        L11:
            kotlin.jvm.internal.J.f(r2)
            if (r2 != 0) goto L17
            goto L31
        L17:
            boolean r3 = r2 instanceof F.H
            if (r3 == 0) goto L22
            F.H r2 = (F.H) r2
            r2.g(r7)
            r7 = r2
            goto L31
        L22:
            java.lang.Object[] r3 = F.Q.f3529a
            F.H r3 = new F.H
            r4 = 2
            r3.<init>(r4)
            r3.g(r2)
            r3.g(r7)
            r7 = r3
        L31:
            if (r1 == 0) goto L3d
            int r0 = ~r0
            java.lang.Object[] r1 = r5.f3548b
            r1[r0] = r6
            java.lang.Object[] r5 = r5.f3549c
            r5[r0] = r7
            return
        L3d:
            java.lang.Object[] r5 = r5.f3549c
            r5[r0] = r7
            return
    }

    public static F.K b() {
            F.K r0 = new F.K
            r1 = 0
            r0.<init>(r1)
            return r0
    }

    public static final java.lang.Object c(F.K r4, p506z0.C6989n0 r5) {
            java.lang.Object r0 = r4.d(r5)
            if (r0 != 0) goto L8
            r4 = 0
            return r4
        L8:
            boolean r1 = r0 instanceof F.H
            if (r1 == 0) goto L41
            F.H r0 = (F.H) r0
            boolean r1 = r0.d()
            if (r1 != 0) goto L39
            int r1 = r0.f3527b
            r2 = 1
            int r1 = r1 - r2
            java.lang.Object r3 = r0.b(r1)
            r0.l(r1)
            java.lang.String r1 = "null cannot be cast to non-null type V of androidx.compose.runtime.collection.MultiValueMap"
            kotlin.jvm.internal.l.e(r3, r1)
            boolean r1 = r0.d()
            if (r1 == 0) goto L2d
            r4.k(r5)
        L2d:
            int r1 = r0.f3527b
            if (r1 != r2) goto L38
            java.lang.Object r0 = r0.a()
            r4.m(r5, r0)
        L38:
            return r3
        L39:
            java.util.NoSuchElementException r4 = new java.util.NoSuchElementException
            java.lang.String r5 = "List is empty."
            r4.<init>(r5)
            throw r4
        L41:
            r4.k(r5)
            return r0
    }

    public static final void d(F.K r8, p506z0.C6989n0 r9, p308oi.l r10) {
            java.lang.Object r0 = r8.d(r9)
            if (r0 == 0) goto L65
            boolean r1 = r0 instanceof F.H
            if (r1 == 0) goto L56
            F.H r0 = (F.H) r0
            int r1 = r0.f3527b
            java.lang.Object[] r2 = r0.f3526a
            r3 = 0
            ui.f r4 = p425ui.j.n(r3, r1)
            int r5 = r4.f76976a
            int r4 = r4.f76977b
            if (r5 > r4) goto L36
        L1b:
            int r6 = r5 - r3
            r7 = r2[r5]
            r2[r6] = r7
            r6 = r2[r5]
            java.lang.Object r6 = r10.invoke(r6)
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto L31
            int r3 = r3 + 1
        L31:
            if (r5 == r4) goto L36
            int r5 = r5 + 1
            goto L1b
        L36:
            r10 = 0
            int r4 = r1 - r3
            p242la.C5335f0.v(r2, r10, r4, r1)
            int r10 = r0.f3527b
            int r10 = r10 - r3
            r0.f3527b = r10
            boolean r10 = r0.d()
            if (r10 == 0) goto L4a
            r8.k(r9)
        L4a:
            int r10 = r0.f3527b
            if (r10 != 0) goto L65
            java.lang.Object r10 = r0.a()
            r8.m(r9, r10)
            return
        L56:
            java.lang.Object r10 = r10.invoke(r0)
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto L65
            r8.k(r9)
        L65:
            return
    }

    public static final F.H e(F.K r14) {
            boolean r0 = r14.e()
            if (r0 == 0) goto Le
            F.H r14 = F.Q.f3530b
            java.lang.String r0 = "null cannot be cast to non-null type androidx.collection.ObjectList<E of androidx.collection.ObjectListKt.emptyObjectList>"
            kotlin.jvm.internal.l.e(r14, r0)
            return r14
        Le:
            F.H r0 = new F.H
            r1 = 0
            r0.<init>(r1)
            java.lang.Object[] r1 = r14.f3549c
            long[] r14 = r14.f3547a
            int r2 = r14.length
            int r2 = r2 + (-2)
            if (r2 < 0) goto L6b
            r3 = 0
            r4 = r3
        L1f:
            r5 = r14[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L66
            int r7 = r4 - r2
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r3
        L39:
            if (r9 >= r7) goto L64
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L60
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r1[r10]
            boolean r11 = r10 instanceof F.H
            if (r11 == 0) goto L58
            java.lang.String r11 = "null cannot be cast to non-null type androidx.collection.MutableObjectList<V of androidx.compose.runtime.collection.MultiValueMap>"
            kotlin.jvm.internal.l.e(r10, r11)
            F.H r10 = (F.H) r10
            r0.h(r10)
            goto L60
        L58:
            java.lang.String r11 = "null cannot be cast to non-null type V of androidx.compose.runtime.collection.MultiValueMap"
            kotlin.jvm.internal.l.e(r10, r11)
            r0.g(r10)
        L60:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L39
        L64:
            if (r7 != r8) goto L6b
        L66:
            if (r4 == r2) goto L6b
            int r4 = r4 + 1
            goto L1f
        L6b:
            return r0
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof B0.b
            if (r0 != 0) goto L5
            goto L11
        L5:
            B0.b r2 = (B0.b) r2
            F.K<java.lang.Object, java.lang.Object> r2 = r2.f754a
            F.K<java.lang.Object, java.lang.Object> r1 = r1.f754a
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 != 0) goto L13
        L11:
            r1 = 0
            return r1
        L13:
            r1 = 1
            return r1
    }

    public final int hashCode() {
            r0 = this;
            F.K<java.lang.Object, java.lang.Object> r0 = r0.f754a
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "MultiValueMap(map="
            r0.<init>(r1)
            F.K<java.lang.Object, java.lang.Object> r2 = r2.f754a
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
