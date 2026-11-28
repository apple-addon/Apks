package F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class b0<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f3588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Object[] f3589b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3590c;

    public b0() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            return
    }

    public b0(int r2) {
            r1 = this;
            r1.<init>()
            if (r2 != 0) goto L8
            int[] r0 = G.a.f4525a
            goto La
        L8:
            int[] r0 = new int[r2]
        La:
            r1.f3588a = r0
            if (r2 != 0) goto L11
            java.lang.Object[] r2 = G.a.f4527c
            goto L15
        L11:
            int r2 = r2 << 1
            java.lang.Object[] r2 = new java.lang.Object[r2]
        L15:
            r1.f3589b = r2
            return
    }

    public final int a(V r5) {
            r4 = this;
            int r0 = r4.f3590c
            int r0 = r0 * 2
            java.lang.Object[] r4 = r4.f3589b
            r1 = 1
            if (r5 != 0) goto L16
            r5 = r1
        La:
            if (r5 >= r0) goto L27
            r2 = r4[r5]
            if (r2 != 0) goto L13
            int r4 = r5 >> 1
            return r4
        L13:
            int r5 = r5 + 2
            goto La
        L16:
            r2 = r1
        L17:
            if (r2 >= r0) goto L27
            r3 = r4[r2]
            boolean r3 = r5.equals(r3)
            if (r3 == 0) goto L24
            int r4 = r2 >> 1
            return r4
        L24:
            int r2 = r2 + 2
            goto L17
        L27:
            r4 = -1
            return r4
    }

    public final void b(int r4) {
            r3 = this;
            int r0 = r3.f3590c
            int[] r1 = r3.f3588a
            int r2 = r1.length
            if (r2 >= r4) goto L1f
            int[] r1 = java.util.Arrays.copyOf(r1, r4)
            java.lang.String r2 = "copyOf(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            r3.f3588a = r1
            java.lang.Object[] r1 = r3.f3589b
            int r4 = r4 * 2
            java.lang.Object[] r4 = java.util.Arrays.copyOf(r1, r4)
            kotlin.jvm.internal.l.f(r4, r2)
            r3.f3589b = r4
        L1f:
            int r3 = r3.f3590c
            if (r3 != r0) goto L24
            return
        L24:
            java.util.ConcurrentModificationException r3 = new java.util.ConcurrentModificationException
            r3.<init>()
            throw r3
    }

    public final int c(int r6, java.lang.Object r7) {
            r5 = this;
            int r0 = r5.f3590c
            if (r0 != 0) goto L6
            r5 = -1
            return r5
        L6:
            int[] r1 = r5.f3588a
            int r1 = G.a.a(r0, r6, r1)
            if (r1 >= 0) goto Lf
            goto L1b
        Lf:
            java.lang.Object[] r2 = r5.f3589b
            int r3 = r1 << 1
            r2 = r2[r3]
            boolean r2 = kotlin.jvm.internal.l.c(r7, r2)
            if (r2 == 0) goto L1c
        L1b:
            return r1
        L1c:
            int r2 = r1 + 1
        L1e:
            if (r2 >= r0) goto L36
            int[] r3 = r5.f3588a
            r3 = r3[r2]
            if (r3 != r6) goto L36
            java.lang.Object[] r3 = r5.f3589b
            int r4 = r2 << 1
            r3 = r3[r4]
            boolean r3 = kotlin.jvm.internal.l.c(r7, r3)
            if (r3 == 0) goto L33
            return r2
        L33:
            int r2 = r2 + 1
            goto L1e
        L36:
            int r1 = r1 + (-1)
        L38:
            if (r1 < 0) goto L50
            int[] r0 = r5.f3588a
            r0 = r0[r1]
            if (r0 != r6) goto L50
            java.lang.Object[] r0 = r5.f3589b
            int r3 = r1 << 1
            r0 = r0[r3]
            boolean r0 = kotlin.jvm.internal.l.c(r7, r0)
            if (r0 == 0) goto L4d
            return r1
        L4d:
            int r1 = r1 + (-1)
            goto L38
        L50:
            int r5 = ~r2
            return r5
    }

    public void clear() {
            r1 = this;
            int r0 = r1.f3590c
            if (r0 <= 0) goto Lf
            int[] r0 = G.a.f4525a
            r1.f3588a = r0
            java.lang.Object[] r0 = G.a.f4527c
            r1.f3589b = r0
            r0 = 0
            r1.f3590c = r0
        Lf:
            int r1 = r1.f3590c
            if (r1 > 0) goto L14
            return
        L14:
            java.util.ConcurrentModificationException r1 = new java.util.ConcurrentModificationException
            r1.<init>()
            throw r1
    }

    public boolean containsKey(K r1) {
            r0 = this;
            int r0 = r0.d(r1)
            if (r0 < 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    public boolean containsValue(V r1) {
            r0 = this;
            int r0 = r0.a(r1)
            if (r0 < 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    public final int d(K r2) {
            r1 = this;
            if (r2 != 0) goto L7
            int r1 = r1.f()
            return r1
        L7:
            int r0 = r2.hashCode()
            int r1 = r1.c(r0, r2)
            return r1
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            r1 = 0
            boolean r2 = r8 instanceof F.b0     // Catch: java.lang.Throwable -> L77
            if (r2 == 0) goto L3a
            int r2 = r7.f3590c     // Catch: java.lang.Throwable -> L77
            r3 = r8
            F.b0 r3 = (F.b0) r3     // Catch: java.lang.Throwable -> L77
            int r3 = r3.f3590c     // Catch: java.lang.Throwable -> L77
            if (r2 == r3) goto L13
            return r1
        L13:
            F.b0 r8 = (F.b0) r8     // Catch: java.lang.Throwable -> L77
            r3 = r1
        L16:
            if (r3 >= r2) goto L39
            java.lang.Object r4 = r7.h(r3)     // Catch: java.lang.Throwable -> L77
            java.lang.Object r5 = r7.l(r3)     // Catch: java.lang.Throwable -> L77
            java.lang.Object r6 = r8.get(r4)     // Catch: java.lang.Throwable -> L77
            if (r5 != 0) goto L2f
            if (r6 != 0) goto L2e
            boolean r4 = r8.containsKey(r4)     // Catch: java.lang.Throwable -> L77
            if (r4 != 0) goto L36
        L2e:
            return r1
        L2f:
            boolean r4 = r5.equals(r6)     // Catch: java.lang.Throwable -> L77
            if (r4 != 0) goto L36
            return r1
        L36:
            int r3 = r3 + 1
            goto L16
        L39:
            return r0
        L3a:
            boolean r2 = r8 instanceof java.util.Map     // Catch: java.lang.Throwable -> L77
            if (r2 == 0) goto L77
            int r2 = r7.f3590c     // Catch: java.lang.Throwable -> L77
            r3 = r8
            java.util.Map r3 = (java.util.Map) r3     // Catch: java.lang.Throwable -> L77
            int r3 = r3.size()     // Catch: java.lang.Throwable -> L77
            if (r2 == r3) goto L4a
            return r1
        L4a:
            int r2 = r7.f3590c     // Catch: java.lang.Throwable -> L77
            r3 = r1
        L4d:
            if (r3 >= r2) goto L76
            java.lang.Object r4 = r7.h(r3)     // Catch: java.lang.Throwable -> L77
            java.lang.Object r5 = r7.l(r3)     // Catch: java.lang.Throwable -> L77
            r6 = r8
            java.util.Map r6 = (java.util.Map) r6     // Catch: java.lang.Throwable -> L77
            java.lang.Object r6 = r6.get(r4)     // Catch: java.lang.Throwable -> L77
            if (r5 != 0) goto L6c
            if (r6 != 0) goto L6b
            r5 = r8
            java.util.Map r5 = (java.util.Map) r5     // Catch: java.lang.Throwable -> L77
            boolean r4 = r5.containsKey(r4)     // Catch: java.lang.Throwable -> L77
            if (r4 != 0) goto L73
        L6b:
            return r1
        L6c:
            boolean r4 = r5.equals(r6)     // Catch: java.lang.Throwable -> L77
            if (r4 != 0) goto L73
            return r1
        L73:
            int r3 = r3 + 1
            goto L4d
        L76:
            return r0
        L77:
            return r1
    }

    public final int f() {
            r5 = this;
            int r0 = r5.f3590c
            if (r0 != 0) goto L6
            r5 = -1
            return r5
        L6:
            int[] r1 = r5.f3588a
            r2 = 0
            int r1 = G.a.a(r0, r2, r1)
            if (r1 >= 0) goto L10
            goto L18
        L10:
            java.lang.Object[] r2 = r5.f3589b
            int r3 = r1 << 1
            r2 = r2[r3]
            if (r2 != 0) goto L19
        L18:
            return r1
        L19:
            int r2 = r1 + 1
        L1b:
            if (r2 >= r0) goto L2f
            int[] r3 = r5.f3588a
            r3 = r3[r2]
            if (r3 != 0) goto L2f
            java.lang.Object[] r3 = r5.f3589b
            int r4 = r2 << 1
            r3 = r3[r4]
            if (r3 != 0) goto L2c
            return r2
        L2c:
            int r2 = r2 + 1
            goto L1b
        L2f:
            int r1 = r1 + (-1)
        L31:
            if (r1 < 0) goto L45
            int[] r0 = r5.f3588a
            r0 = r0[r1]
            if (r0 != 0) goto L45
            java.lang.Object[] r0 = r5.f3589b
            int r3 = r1 << 1
            r0 = r0[r3]
            if (r0 != 0) goto L42
            return r1
        L42:
            int r1 = r1 + (-1)
            goto L31
        L45:
            int r5 = ~r2
            return r5
    }

    public V get(K r1) {
            r0 = this;
            int r1 = r0.d(r1)
            if (r1 < 0) goto Lf
            java.lang.Object[] r0 = r0.f3589b
            int r1 = r1 << 1
            int r1 = r1 + 1
            r0 = r0[r1]
            return r0
        Lf:
            r0 = 0
            return r0
    }

    public final V getOrDefault(java.lang.Object r1, V r2) {
            r0 = this;
            int r1 = r0.d(r1)
            if (r1 < 0) goto Lf
            java.lang.Object[] r0 = r0.f3589b
            int r1 = r1 << 1
            int r1 = r1 + 1
            r0 = r0[r1]
            return r0
        Lf:
            return r2
    }

    public final K h(int r4) {
            r3 = this;
            r0 = 0
            r1 = 1
            if (r4 < 0) goto L9
            int r2 = r3.f3590c
            if (r4 >= r2) goto L9
            r0 = r1
        L9:
            if (r0 == 0) goto L11
            java.lang.Object[] r3 = r3.f3589b
            int r4 = r4 << r1
            r3 = r3[r4]
            return r3
        L11:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r0 = "Expected index to be within 0..size()-1, but was "
            r3.<init>(r0)
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            E.a.l(r3)
            r3 = 0
            throw r3
    }

    public int hashCode() {
            r8 = this;
            int[] r0 = r8.f3588a
            java.lang.Object[] r1 = r8.f3589b
            int r8 = r8.f3590c
            r2 = 0
            r3 = 1
            r4 = r2
            r5 = r4
        La:
            if (r4 >= r8) goto L1f
            r6 = r1[r3]
            r7 = r0[r4]
            if (r6 == 0) goto L17
            int r6 = r6.hashCode()
            goto L18
        L17:
            r6 = r2
        L18:
            r6 = r6 ^ r7
            int r5 = r5 + r6
            int r4 = r4 + 1
            int r3 = r3 + 2
            goto La
        L1f:
            return r5
    }

    public void i(F.C1093a r5) {
            r4 = this;
            java.lang.String r0 = "map"
            kotlin.jvm.internal.l.g(r5, r0)
            int r0 = r5.f3590c
            int r1 = r4.f3590c
            int r1 = r1 + r0
            r4.b(r1)
            int r1 = r4.f3590c
            r2 = 0
            if (r1 != 0) goto L27
            if (r0 <= 0) goto L37
            int[] r1 = r5.f3588a
            int[] r3 = r4.f3588a
            p242la.C5335f0.f(r2, r2, r0, r1, r3)
            java.lang.Object[] r5 = r5.f3589b
            java.lang.Object[] r1 = r4.f3589b
            int r3 = r0 << 1
            p242la.C5335f0.g(r2, r2, r3, r5, r1)
            r4.f3590c = r0
            return
        L27:
            if (r2 >= r0) goto L37
            java.lang.Object r1 = r5.h(r2)
            java.lang.Object r3 = r5.l(r2)
            r4.put(r1, r3)
            int r2 = r2 + 1
            goto L27
        L37:
            return
    }

    public final boolean isEmpty() {
            r0 = this;
            int r0 = r0.f3590c
            if (r0 > 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    public V j(int r12) {
            r11 = this;
            r0 = 0
            r1 = 1
            if (r12 < 0) goto La
            int r2 = r11.f3590c
            if (r12 >= r2) goto La
            r2 = r1
            goto Lb
        La:
            r2 = r0
        Lb:
            r3 = 0
            if (r2 == 0) goto L97
            java.lang.Object[] r2 = r11.f3589b
            int r4 = r12 << 1
            int r5 = r4 + 1
            r5 = r2[r5]
            int r6 = r11.f3590c
            if (r6 > r1) goto L1e
            r11.clear()
            return r5
        L1e:
            int r7 = r6 + (-1)
            int[] r8 = r11.f3588a
            int r9 = r8.length
            r10 = 8
            if (r9 <= r10) goto L72
            int r9 = r8.length
            int r9 = r9 / 3
            if (r6 >= r9) goto L72
            if (r6 <= r10) goto L32
            int r3 = r6 >> 1
            int r10 = r6 + r3
        L32:
            int[] r3 = java.util.Arrays.copyOf(r8, r10)
            java.lang.String r9 = "copyOf(...)"
            kotlin.jvm.internal.l.f(r3, r9)
            r11.f3588a = r3
            java.lang.Object[] r3 = r11.f3589b
            int r10 = r10 << r1
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r10)
            kotlin.jvm.internal.l.f(r3, r9)
            r11.f3589b = r3
            int r3 = r11.f3590c
            if (r6 != r3) goto L6c
            if (r12 <= 0) goto L59
            int[] r3 = r11.f3588a
            p242la.C5335f0.f(r0, r0, r12, r8, r3)
            java.lang.Object[] r3 = r11.f3589b
            p242la.C5335f0.g(r0, r0, r4, r2, r3)
        L59:
            if (r12 >= r7) goto L8a
            int[] r0 = r11.f3588a
            int r3 = r12 + 1
            p242la.C5335f0.f(r12, r3, r6, r8, r0)
            java.lang.Object[] r12 = r11.f3589b
            int r0 = r3 << 1
            int r1 = r6 << 1
            p242la.C5335f0.g(r4, r0, r1, r2, r12)
            goto L8a
        L6c:
            java.util.ConcurrentModificationException r11 = new java.util.ConcurrentModificationException
            r11.<init>()
            throw r11
        L72:
            if (r12 >= r7) goto L81
            int r0 = r12 + 1
            p242la.C5335f0.f(r12, r0, r6, r8, r8)
            java.lang.Object[] r12 = r11.f3589b
            int r0 = r0 << r1
            int r2 = r6 << 1
            p242la.C5335f0.g(r4, r0, r2, r12, r12)
        L81:
            java.lang.Object[] r12 = r11.f3589b
            int r0 = r7 << 1
            r12[r0] = r3
            int r0 = r0 + r1
            r12[r0] = r3
        L8a:
            int r12 = r11.f3590c
            if (r6 != r12) goto L91
            r11.f3590c = r7
            return r5
        L91:
            java.util.ConcurrentModificationException r11 = new java.util.ConcurrentModificationException
            r11.<init>()
            throw r11
        L97:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r0 = "Expected index to be within 0..size()-1, but was "
            r11.<init>(r0)
            r11.append(r12)
            java.lang.String r11 = r11.toString()
            E.a.l(r11)
            throw r3
    }

    public V k(int r4, V r5) {
            r3 = this;
            r0 = 0
            r1 = 1
            if (r4 < 0) goto L9
            int r2 = r3.f3590c
            if (r4 >= r2) goto L9
            r0 = r1
        L9:
            if (r0 == 0) goto L14
            int r4 = r4 << r1
            int r4 = r4 + r1
            java.lang.Object[] r3 = r3.f3589b
            r0 = r3[r4]
            r3[r4] = r5
            return r0
        L14:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r5 = "Expected index to be within 0..size()-1, but was "
            r3.<init>(r5)
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            E.a.l(r3)
            r3 = 0
            throw r3
    }

    public final V l(int r4) {
            r3 = this;
            r0 = 0
            r1 = 1
            if (r4 < 0) goto L9
            int r2 = r3.f3590c
            if (r4 >= r2) goto L9
            r0 = r1
        L9:
            if (r0 == 0) goto L12
            java.lang.Object[] r3 = r3.f3589b
            int r4 = r4 << r1
            int r4 = r4 + r1
            r3 = r3[r4]
            return r3
        L12:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r0 = "Expected index to be within 0..size()-1, but was "
            r3.<init>(r0)
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            E.a.l(r3)
            r3 = 0
            throw r3
    }

    public V put(K r8, V r9) {
            r7 = this;
            int r0 = r7.f3590c
            if (r8 == 0) goto L9
            int r1 = r8.hashCode()
            goto La
        L9:
            r1 = 0
        La:
            if (r8 == 0) goto L11
            int r2 = r7.c(r1, r8)
            goto L15
        L11:
            int r2 = r7.f()
        L15:
            if (r2 < 0) goto L22
            int r8 = r2 << 1
            int r8 = r8 + 1
            java.lang.Object[] r7 = r7.f3589b
            r0 = r7[r8]
            r7[r8] = r9
            return r0
        L22:
            int r2 = ~r2
            int[] r3 = r7.f3588a
            int r4 = r3.length
            if (r0 < r4) goto L58
            r4 = 8
            if (r0 < r4) goto L30
            int r4 = r0 >> 1
            int r4 = r4 + r0
            goto L35
        L30:
            r5 = 4
            if (r0 < r5) goto L34
            goto L35
        L34:
            r4 = r5
        L35:
            int[] r3 = java.util.Arrays.copyOf(r3, r4)
            java.lang.String r5 = "copyOf(...)"
            kotlin.jvm.internal.l.f(r3, r5)
            r7.f3588a = r3
            java.lang.Object[] r3 = r7.f3589b
            int r4 = r4 << 1
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r4)
            kotlin.jvm.internal.l.f(r3, r5)
            r7.f3589b = r3
            int r3 = r7.f3590c
            if (r0 != r3) goto L52
            goto L58
        L52:
            java.util.ConcurrentModificationException r7 = new java.util.ConcurrentModificationException
            r7.<init>()
            throw r7
        L58:
            if (r2 >= r0) goto L6e
            int[] r3 = r7.f3588a
            int r4 = r2 + 1
            p242la.C5335f0.f(r4, r2, r0, r3, r3)
            java.lang.Object[] r3 = r7.f3589b
            int r4 = r4 << 1
            int r5 = r2 << 1
            int r6 = r7.f3590c
            int r6 = r6 << 1
            p242la.C5335f0.g(r4, r5, r6, r3, r3)
        L6e:
            int r3 = r7.f3590c
            if (r0 != r3) goto L89
            int[] r0 = r7.f3588a
            int r4 = r0.length
            if (r2 >= r4) goto L89
            r0[r2] = r1
            java.lang.Object[] r0 = r7.f3589b
            int r1 = r2 << 1
            r0[r1] = r8
            int r1 = r1 + 1
            r0[r1] = r9
            int r3 = r3 + 1
            r7.f3590c = r3
            r7 = 0
            return r7
        L89:
            java.util.ConcurrentModificationException r7 = new java.util.ConcurrentModificationException
            r7.<init>()
            throw r7
    }

    public final V putIfAbsent(K r2, V r3) {
            r1 = this;
            java.lang.Object r0 = r1.get(r2)
            if (r0 != 0) goto Lb
            java.lang.Object r1 = r1.put(r2, r3)
            return r1
        Lb:
            return r0
    }

    public V remove(K r1) {
            r0 = this;
            int r1 = r0.d(r1)
            if (r1 < 0) goto Lb
            java.lang.Object r0 = r0.j(r1)
            return r0
        Lb:
            r0 = 0
            return r0
    }

    public final boolean remove(K r2, V r3) {
            r1 = this;
            int r2 = r1.d(r2)
            if (r2 < 0) goto L15
            java.lang.Object r0 = r1.l(r2)
            boolean r3 = kotlin.jvm.internal.l.c(r3, r0)
            if (r3 == 0) goto L15
            r1.j(r2)
            r1 = 1
            return r1
        L15:
            r1 = 0
            return r1
    }

    public final V replace(K r1, V r2) {
            r0 = this;
            int r1 = r0.d(r1)
            if (r1 < 0) goto Lb
            java.lang.Object r0 = r0.k(r1, r2)
            return r0
        Lb:
            r0 = 0
            return r0
    }

    public final boolean replace(K r2, V r3, V r4) {
            r1 = this;
            int r2 = r1.d(r2)
            if (r2 < 0) goto L15
            java.lang.Object r0 = r1.l(r2)
            boolean r3 = kotlin.jvm.internal.l.c(r3, r0)
            if (r3 == 0) goto L15
            r1.k(r2, r4)
            r1 = 1
            return r1
        L15:
            r1 = 0
            return r1
    }

    public final int size() {
            r0 = this;
            int r0 = r0.f3590c
            return r0
    }

    public final java.lang.String toString() {
            r5 = this;
            boolean r0 = r5.isEmpty()
            if (r0 == 0) goto L9
            java.lang.String r5 = "{}"
            return r5
        L9:
            int r0 = r5.f3590c
            int r0 = r0 * 28
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r0)
            r0 = 123(0x7b, float:1.72E-43)
            r1.append(r0)
            int r0 = r5.f3590c
            r2 = 0
        L1a:
            if (r2 >= r0) goto L47
            if (r2 <= 0) goto L23
            java.lang.String r3 = ", "
            r1.append(r3)
        L23:
            java.lang.Object r3 = r5.h(r2)
            java.lang.String r4 = "(this Map)"
            if (r3 == r1) goto L2f
            r1.append(r3)
            goto L32
        L2f:
            r1.append(r4)
        L32:
            r3 = 61
            r1.append(r3)
            java.lang.Object r3 = r5.l(r2)
            if (r3 == r1) goto L41
            r1.append(r3)
            goto L44
        L41:
            r1.append(r4)
        L44:
            int r2 = r2 + 1
            goto L1a
        L47:
            r5 = 125(0x7d, float:1.75E-43)
            r1.append(r5)
            java.lang.String r5 = r1.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.l.f(r5, r0)
            return r5
    }
}
