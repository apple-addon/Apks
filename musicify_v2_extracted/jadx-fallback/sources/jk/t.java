package jk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class t implements java.lang.Iterable<kotlin.Pair<? extends java.lang.String, ? extends java.lang.String>>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String[] f61449a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.ArrayList f61450a;

        public a() {
                r2 = this;
                r2.<init>()
                java.util.ArrayList r0 = new java.util.ArrayList
                r1 = 20
                r0.<init>(r1)
                r2.f61450a = r0
                return
        }

        public final void a(java.lang.String r2, java.lang.String r3) {
                r1 = this;
                java.lang.String r0 = "name"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r3, r0)
                jk.t.b.a(r2)
                jk.t.b.b(r3, r2)
                r1.c(r2, r3)
                return
        }

        public final void b(java.lang.String r7) {
                r6 = this;
                r0 = 58
                r1 = 1
                r2 = 4
                int r2 = Gj.A.N(r7, r0, r1, r2)
                r3 = -1
                java.lang.String r4 = "this as java.lang.String).substring(startIndex)"
                r5 = 0
                if (r2 == r3) goto L23
                java.lang.String r0 = r7.substring(r5, r2)
                java.lang.String r3 = "this as java.lang.String…ing(startIndex, endIndex)"
                kotlin.jvm.internal.l.f(r0, r3)
                int r2 = r2 + r1
                java.lang.String r7 = r7.substring(r2)
                kotlin.jvm.internal.l.f(r7, r4)
                r6.c(r0, r7)
                return
            L23:
                char r2 = r7.charAt(r5)
                java.lang.String r3 = ""
                if (r2 != r0) goto L36
                java.lang.String r7 = r7.substring(r1)
                kotlin.jvm.internal.l.f(r7, r4)
                r6.c(r3, r7)
                return
            L36:
                r6.c(r3, r7)
                return
        }

        public final void c(java.lang.String r2, java.lang.String r3) {
                r1 = this;
                java.lang.String r0 = "name"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r3, r0)
                java.util.ArrayList r1 = r1.f61450a
                r1.add(r2)
                java.lang.CharSequence r2 = Gj.A.k0(r3)
                java.lang.String r2 = r2.toString()
                r1.add(r2)
                return
        }

        public final void d(java.lang.String r5, java.lang.String r6) {
                r4 = this;
                java.lang.String r0 = "name"
                kotlin.jvm.internal.l.g(r5, r0)
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r6, r0)
                int r0 = r5.length()
                if (r0 <= 0) goto L46
                int r0 = r5.length()
                r1 = 0
            L15:
                if (r1 >= r0) goto L42
                char r2 = r5.charAt(r1)
                r3 = 33
                if (r3 > r2) goto L26
                r3 = 127(0x7f, float:1.78E-43)
                if (r2 >= r3) goto L26
                int r1 = r1 + 1
                goto L15
            L26:
                java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
                java.lang.Integer r6 = java.lang.Integer.valueOf(r1)
                java.lang.Object[] r4 = new java.lang.Object[]{r4, r6, r5}
                java.lang.String r5 = "Unexpected char %#04x at %d in header name: %s"
                java.lang.String r4 = kk.b.i(r5, r4)
                java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
                java.lang.String r4 = r4.toString()
                r5.<init>(r4)
                throw r5
            L42:
                r4.c(r5, r6)
                return
            L46:
                java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
                java.lang.String r5 = "name is empty"
                r4.<init>(r5)
                throw r4
        }

        public final jk.t e() {
                r2 = this;
                jk.t r0 = new jk.t
                java.util.ArrayList r2 = r2.f61450a
                r1 = 0
                java.lang.String[] r1 = new java.lang.String[r1]
                java.lang.Object[] r2 = r2.toArray(r1)
                java.lang.String[] r2 = (java.lang.String[]) r2
                r0.<init>(r2)
                return r0
        }

        public final java.lang.String f(java.lang.String r4) {
                r3 = this;
                java.lang.String r0 = "name"
                kotlin.jvm.internal.l.g(r4, r0)
                java.util.ArrayList r3 = r3.f61450a
                int r0 = r3.size()
                int r0 = r0 + (-2)
                r1 = 0
                r2 = -2
                int r1 = P0.o.k(r0, r1, r2)
                if (r1 > r0) goto L2f
            L15:
                java.lang.Object r2 = r3.get(r0)
                java.lang.String r2 = (java.lang.String) r2
                boolean r2 = r4.equalsIgnoreCase(r2)
                if (r2 == 0) goto L2a
                int r0 = r0 + 1
                java.lang.Object r3 = r3.get(r0)
                java.lang.String r3 = (java.lang.String) r3
                return r3
            L2a:
                if (r0 == r1) goto L2f
                int r0 = r0 + (-2)
                goto L15
            L2f:
                r3 = 0
                return r3
        }

        public final void g(java.lang.String r4) {
                r3 = this;
                java.lang.String r0 = "name"
                kotlin.jvm.internal.l.g(r4, r0)
                r0 = 0
            L6:
                java.util.ArrayList r1 = r3.f61450a
                int r2 = r1.size()
                if (r0 >= r2) goto L25
                java.lang.Object r2 = r1.get(r0)
                java.lang.String r2 = (java.lang.String) r2
                boolean r2 = r4.equalsIgnoreCase(r2)
                if (r2 == 0) goto L22
                r1.remove(r0)
                r1.remove(r0)
                int r0 = r0 + (-2)
            L22:
                int r0 = r0 + 2
                goto L6
            L25:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        public static void a(java.lang.String r4) {
                int r0 = r4.length()
                if (r0 <= 0) goto L39
                int r0 = r4.length()
                r1 = 0
            Lb:
                if (r1 >= r0) goto L38
                char r2 = r4.charAt(r1)
                r3 = 33
                if (r3 > r2) goto L1c
                r3 = 127(0x7f, float:1.78E-43)
                if (r2 >= r3) goto L1c
                int r1 = r1 + 1
                goto Lb
            L1c:
                java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                java.lang.Object[] r4 = new java.lang.Object[]{r0, r1, r4}
                java.lang.String r0 = "Unexpected char %#04x at %d in header name: %s"
                java.lang.String r4 = kk.b.i(r0, r4)
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.String r4 = r4.toString()
                r0.<init>(r4)
                throw r0
            L38:
                return
            L39:
                java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "name is empty"
                r4.<init>(r0)
                throw r4
        }

        public static void b(java.lang.String r4, java.lang.String r5) {
                int r0 = r4.length()
                r1 = 0
            L5:
                if (r1 >= r0) goto L55
                char r2 = r4.charAt(r1)
                r3 = 9
                if (r2 == r3) goto L52
                r3 = 32
                if (r3 > r2) goto L18
                r3 = 127(0x7f, float:1.78E-43)
                if (r2 >= r3) goto L18
                goto L52
            L18:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                java.lang.Object[] r1 = new java.lang.Object[]{r2, r1, r5}
                java.lang.String r2 = "Unexpected char %#04x at %d in %s value"
                java.lang.String r1 = kk.b.i(r2, r1)
                r0.append(r1)
                boolean r5 = kk.b.q(r5)
                if (r5 == 0) goto L3b
                java.lang.String r4 = ""
                goto L41
            L3b:
                java.lang.String r5 = ": "
                java.lang.String r4 = r5.concat(r4)
            L41:
                r0.append(r4)
                java.lang.String r4 = r0.toString()
                java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
                java.lang.String r4 = r4.toString()
                r5.<init>(r4)
                throw r5
            L52:
                int r1 = r1 + 1
                goto L5
            L55:
                return
        }

        public static jk.t c(java.lang.String... r5) {
                int r0 = r5.length
                r1 = 2
                int r0 = r0 % r1
                if (r0 != 0) goto L49
                java.lang.Object r5 = r5.clone()
                java.lang.String[] r5 = (java.lang.String[]) r5
                int r0 = r5.length
                r2 = 0
                r3 = r2
            Le:
                if (r3 >= r0) goto L29
                r4 = r5[r3]
                if (r4 == 0) goto L21
                java.lang.CharSequence r4 = Gj.A.k0(r4)
                java.lang.String r4 = r4.toString()
                r5[r3] = r4
                int r3 = r3 + 1
                goto Le
            L21:
                java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "Headers cannot be null"
                r5.<init>(r0)
                throw r5
            L29:
                int r0 = r5.length
                int r0 = r0 + (-1)
                int r0 = P0.o.k(r2, r0, r1)
                if (r0 < 0) goto L43
            L32:
                r1 = r5[r2]
                int r3 = r2 + 1
                r3 = r5[r3]
                a(r1)
                b(r3, r1)
                if (r2 == r0) goto L43
                int r2 = r2 + 2
                goto L32
            L43:
                jk.t r0 = new jk.t
                r0.<init>(r5)
                return r0
            L49:
                java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "Expected alternating header names and values"
                r5.<init>(r0)
                throw r5
        }
    }

    public t(java.lang.String[] r1) {
            r0 = this;
            r0.<init>()
            r0.f61449a = r1
            return
    }

    public final java.lang.String d(java.lang.String r5) {
            r4 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String[] r4 = r4.f61449a
            int r0 = r4.length
            int r0 = r0 + (-2)
            r1 = 0
            r2 = -2
            int r1 = P0.o.k(r0, r1, r2)
            if (r1 > r0) goto L24
        L12:
            r2 = r4[r0]
            r3 = 1
            boolean r2 = Gj.w.y(r5, r2, r3)
            if (r2 == 0) goto L1f
            int r0 = r0 + r3
            r4 = r4[r0]
            return r4
        L1f:
            if (r0 == r1) goto L24
            int r0 = r0 + (-2)
            goto L12
        L24:
            r4 = 0
            return r4
    }

    public final java.lang.String e(int r1) {
            r0 = this;
            int r1 = r1 * 2
            java.lang.String[] r0 = r0.f61449a
            r0 = r0[r1]
            return r0
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof jk.t
            if (r0 == 0) goto L12
            jk.t r2 = (jk.t) r2
            java.lang.String[] r2 = r2.f61449a
            java.lang.String[] r1 = r1.f61449a
            boolean r1 = java.util.Arrays.equals(r1, r2)
            if (r1 == 0) goto L12
            r1 = 1
            return r1
        L12:
            r1 = 0
            return r1
    }

    public final jk.t.a f() {
            r2 = this;
            jk.t$a r0 = new jk.t$a
            r0.<init>()
            java.util.ArrayList r1 = r0.f61450a
            java.lang.String[] r2 = r2.f61449a
            p042bi.s.E(r1, r2)
            return r0
    }

    public final java.util.TreeMap g() {
            r6 = this;
            java.util.TreeMap r0 = new java.util.TreeMap
            java.util.Comparator r1 = java.lang.String.CASE_INSENSITIVE_ORDER
            java.lang.String r2 = "CASE_INSENSITIVE_ORDER"
            kotlin.jvm.internal.l.f(r1, r2)
            r0.<init>(r1)
            int r1 = r6.size()
            r2 = 0
        L11:
            if (r2 >= r1) goto L42
            java.lang.String r3 = r6.e(r2)
            java.util.Locale r4 = java.util.Locale.US
            java.lang.String r5 = "US"
            kotlin.jvm.internal.l.f(r4, r5)
            java.lang.String r3 = r3.toLowerCase(r4)
            java.lang.String r4 = "this as java.lang.String).toLowerCase(locale)"
            kotlin.jvm.internal.l.f(r3, r4)
            java.lang.Object r4 = r0.get(r3)
            java.util.List r4 = (java.util.List) r4
            if (r4 != 0) goto L38
            java.util.ArrayList r4 = new java.util.ArrayList
            r5 = 2
            r4.<init>(r5)
            r0.put(r3, r4)
        L38:
            java.lang.String r3 = r6.q(r2)
            r4.add(r3)
            int r2 = r2 + 1
            goto L11
        L42:
            return r0
    }

    public final int hashCode() {
            r0 = this;
            java.lang.String[] r0 = r0.f61449a
            int r0 = java.util.Arrays.hashCode(r0)
            return r0
    }

    @Override // java.lang.Iterable
    public final java.util.Iterator<kotlin.Pair<? extends java.lang.String, ? extends java.lang.String>> iterator() {
            r6 = this;
            int r0 = r6.size()
            kotlin.Pair[] r1 = new kotlin.Pair[r0]
            r2 = 0
        L7:
            if (r2 >= r0) goto L1b
            java.lang.String r3 = r6.e(r2)
            java.lang.String r4 = r6.q(r2)
            kotlin.Pair r5 = new kotlin.Pair
            r5.<init>(r3, r4)
            r1[r2] = r5
            int r2 = r2 + 1
            goto L7
        L1b:
            kotlin.jvm.internal.b r6 = D1.c.s(r1)
            return r6
    }

    public final java.lang.String q(int r1) {
            r0 = this;
            int r1 = r1 * 2
            int r1 = r1 + 1
            java.lang.String[] r0 = r0.f61449a
            r0 = r0[r1]
            return r0
    }

    public final java.util.List<java.lang.String> s(java.lang.String r5) {
            r4 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r5, r0)
            int r0 = r4.size()
            r1 = 0
            r2 = 0
        Lb:
            if (r2 >= r0) goto L29
            java.lang.String r3 = r4.e(r2)
            boolean r3 = r5.equalsIgnoreCase(r3)
            if (r3 == 0) goto L26
            if (r1 != 0) goto L1f
            java.util.ArrayList r1 = new java.util.ArrayList
            r3 = 2
            r1.<init>(r3)
        L1f:
            java.lang.String r3 = r4.q(r2)
            r1.add(r3)
        L26:
            int r2 = r2 + 1
            goto Lb
        L29:
            if (r1 == 0) goto L35
            java.util.List r4 = java.util.Collections.unmodifiableList(r1)
            java.lang.String r5 = "{\n      Collections.unmodifiableList(result)\n    }"
            kotlin.jvm.internal.l.f(r4, r5)
            return r4
        L35:
            bi.x r4 = p042bi.x.f36258a
            return r4
    }

    public final int size() {
            r0 = this;
            java.lang.String[] r0 = r0.f61449a
            int r0 = r0.length
            int r0 = r0 / 2
            return r0
    }

    public final java.lang.String toString() {
            r6 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            int r1 = r6.size()
            r2 = 0
        La:
            if (r2 >= r1) goto L2f
            java.lang.String r3 = r6.e(r2)
            java.lang.String r4 = r6.q(r2)
            r0.append(r3)
            java.lang.String r5 = ": "
            r0.append(r5)
            boolean r3 = kk.b.q(r3)
            if (r3 == 0) goto L24
            java.lang.String r4 = "██"
        L24:
            r0.append(r4)
            java.lang.String r3 = "\n"
            r0.append(r3)
            int r2 = r2 + 1
            goto La
        L2f:
            java.lang.String r6 = r0.toString()
            java.lang.String r0 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.l.f(r6, r0)
            return r6
    }
}
