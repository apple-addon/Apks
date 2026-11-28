package p233l0;

/* JADX INFO: renamed from: l0.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5294n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public B0.c<p233l0.C5294n.a> f63333a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public B0.c<p233l0.C5294n.a> f63334b;

    /* JADX INFO: renamed from: l0.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f63335a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f63336b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f63337c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f63338d;

        public a(int r1, int r2, int r3, int r4) {
                r0 = this;
                r0.<init>()
                r0.f63335a = r1
                r0.f63336b = r2
                r0.f63337c = r3
                r0.f63338d = r4
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof p233l0.C5294n.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                l0.n$a r5 = (p233l0.C5294n.a) r5
                int r1 = r4.f63335a
                int r3 = r5.f63335a
                if (r1 == r3) goto L13
                return r2
            L13:
                int r1 = r4.f63336b
                int r3 = r5.f63336b
                if (r1 == r3) goto L1a
                return r2
            L1a:
                int r1 = r4.f63337c
                int r3 = r5.f63337c
                if (r1 == r3) goto L21
                return r2
            L21:
                int r4 = r4.f63338d
                int r5 = r5.f63338d
                if (r4 == r5) goto L28
                return r2
            L28:
                return r0
        }

        public final int hashCode() {
                r3 = this;
                int r0 = r3.f63335a
                int r0 = java.lang.Integer.hashCode(r0)
                r1 = 31
                int r0 = r0 * r1
                int r2 = r3.f63336b
                int r0 = I.W.a(r2, r0, r1)
                int r2 = r3.f63337c
                int r0 = I.W.a(r2, r0, r1)
                int r3 = r3.f63338d
                int r3 = java.lang.Integer.hashCode(r3)
                int r3 = r3 + r0
                return r3
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Change(preStart="
                r0.<init>(r1)
                int r1 = r2.f63335a
                r0.append(r1)
                java.lang.String r1 = ", preEnd="
                r0.append(r1)
                int r1 = r2.f63336b
                r0.append(r1)
                java.lang.String r1 = ", originalStart="
                r0.append(r1)
                int r1 = r2.f63337c
                r0.append(r1)
                java.lang.String r1 = ", originalEnd="
                r0.append(r1)
                int r2 = r2.f63338d
                r1 = 41
                java.lang.String r2 = J3.C1366x.d(r0, r2, r1)
                return r2
        }
    }

    public C5294n(p233l0.C5294n r9) {
            r8 = this;
            r8.<init>()
            B0.c r0 = new B0.c
            r1 = 16
            l0.n$a[] r2 = new p233l0.C5294n.a[r1]
            r3 = 0
            r0.<init>(r3, r2)
            r8.f63333a = r0
            B0.c r0 = new B0.c
            l0.n$a[] r1 = new p233l0.C5294n.a[r1]
            r0.<init>(r3, r1)
            r8.f63334b = r0
            if (r9 == 0) goto L3d
            B0.c<l0.n$a> r9 = r9.f63333a
            if (r9 == 0) goto L3d
            T[] r0 = r9.f755a
            int r9 = r9.f757c
        L22:
            if (r3 >= r9) goto L3d
            r1 = r0[r3]
            l0.n$a r1 = (p233l0.C5294n.a) r1
            B0.c<l0.n$a> r2 = r8.f63333a
            l0.n$a r4 = new l0.n$a
            int r5 = r1.f63335a
            int r6 = r1.f63336b
            int r7 = r1.f63337c
            int r1 = r1.f63338d
            r4.<init>(r5, r6, r7, r1)
            r2.e(r4)
            int r3 = r3 + 1
            goto L22
        L3d:
            return
    }

    public final void a(p233l0.C5294n.a r3, int r4, int r5, int r6) {
            r2 = this;
            B0.c<l0.n$a> r2 = r2.f63334b
            int r0 = r2.f757c
            if (r0 != 0) goto L8
            r0 = 0
            goto L18
        L8:
            if (r0 == 0) goto L44
            int r0 = r0 + (-1)
            T[] r1 = r2.f755a
            r0 = r1[r0]
            l0.n$a r0 = (p233l0.C5294n.a) r0
            int r1 = r0.f63336b
            int r0 = r0.f63338d
            int r0 = r1 - r0
        L18:
            if (r3 != 0) goto L27
            int r3 = r4 - r0
            int r0 = r5 - r4
            int r0 = r0 + r3
            l0.n$a r1 = new l0.n$a
            int r5 = r5 + r6
            r1.<init>(r4, r5, r3, r0)
            r3 = r1
            goto L40
        L27:
            int r0 = r3.f63335a
            if (r0 <= r4) goto L2f
            r3.f63335a = r4
            r3.f63337c = r4
        L2f:
            int r4 = r3.f63336b
            if (r5 <= r4) goto L3b
            int r0 = r3.f63338d
            int r4 = r4 - r0
            r3.f63336b = r5
            int r5 = r5 - r4
            r3.f63338d = r5
        L3b:
            int r4 = r3.f63336b
            int r4 = r4 + r6
            r3.f63336b = r4
        L40:
            r2.e(r3)
            return
        L44:
            java.util.NoSuchElementException r2 = new java.util.NoSuchElementException
            java.lang.String r3 = "MutableVector is empty."
            r2.<init>(r3)
            throw r2
    }

    public final void b() {
            r0 = this;
            B0.c<l0.n$a> r0 = r0.f63333a
            r0.o()
            return
    }

    public final long c() {
            r2 = this;
            B0.c<l0.n$a> r2 = r2.f63333a
            T[] r2 = r2.f755a
            r0 = 0
            r2 = r2[r0]
            l0.n$a r2 = (p233l0.C5294n.a) r2
            int r0 = r2.f63335a
            int r2 = r2.f63336b
            long r0 = Nj.C1727u0.d(r0, r2)
            return r0
    }

    public final java.lang.String toString() {
            r8 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ChangeList(changes=["
            r0.<init>(r1)
            B0.c<l0.n$a> r1 = r8.f63333a
            T[] r2 = r1.f755a
            int r1 = r1.f757c
            r3 = 0
        Le:
            if (r3 >= r1) goto L58
            r4 = r2[r3]
            l0.n$a r4 = (p233l0.C5294n.a) r4
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "("
            r5.<init>(r6)
            int r6 = r4.f63337c
            r5.append(r6)
            r6 = 44
            r5.append(r6)
            int r7 = r4.f63338d
            r5.append(r7)
            java.lang.String r7 = ")->("
            r5.append(r7)
            int r7 = r4.f63335a
            r5.append(r7)
            r5.append(r6)
            int r4 = r4.f63336b
            r5.append(r4)
            r4 = 41
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            r0.append(r4)
            B0.c<l0.n$a> r4 = r8.f63333a
            int r4 = r4.f757c
            int r4 = r4 + (-1)
            if (r3 >= r4) goto L55
            java.lang.String r4 = ", "
            r0.append(r4)
        L55:
            int r3 = r3 + 1
            goto Le
        L58:
            java.lang.String r8 = "])"
            r0.append(r8)
            java.lang.String r8 = r0.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.l.f(r8, r0)
            return r8
    }
}
