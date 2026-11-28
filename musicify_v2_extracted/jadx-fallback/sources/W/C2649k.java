package W;

/* JADX INFO: renamed from: W.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2649k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final B0.c<W.C2649k.a> f24520a;

    /* JADX INFO: renamed from: W.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f24521a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f24522b;

        public a(int r3, int r4) {
                r2 = this;
                r2.<init>()
                r2.f24521a = r3
                r2.f24522b = r4
                r2 = 0
                r0 = 1
                if (r3 < 0) goto Ld
                r1 = r0
                goto Le
            Ld:
                r1 = r2
            Le:
                if (r1 != 0) goto L15
                java.lang.String r1 = "negative start index"
                R.d.a(r1)
            L15:
                if (r4 < r3) goto L18
                r2 = r0
            L18:
                if (r2 != 0) goto L1f
                java.lang.String r2 = "end index greater than start"
                R.d.a(r2)
            L1f:
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof W.C2649k.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                W.k$a r5 = (W.C2649k.a) r5
                int r1 = r5.f24521a
                int r3 = r4.f24521a
                if (r3 == r1) goto L13
                return r2
            L13:
                int r4 = r4.f24522b
                int r5 = r5.f24522b
                if (r4 == r5) goto L1a
                return r2
            L1a:
                return r0
        }

        public final int hashCode() {
                r1 = this;
                int r0 = r1.f24521a
                int r0 = java.lang.Integer.hashCode(r0)
                int r0 = r0 * 31
                int r1 = r1.f24522b
                int r1 = java.lang.Integer.hashCode(r1)
                int r1 = r1 + r0
                return r1
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Interval(start="
                r0.<init>(r1)
                int r1 = r2.f24521a
                r0.append(r1)
                java.lang.String r1 = ", end="
                r0.append(r1)
                int r2 = r2.f24522b
                r1 = 41
                java.lang.String r2 = J3.C1366x.d(r0, r2, r1)
                return r2
        }
    }

    public C2649k() {
            r3 = this;
            r3.<init>()
            B0.c r0 = new B0.c
            r1 = 16
            W.k$a[] r1 = new W.C2649k.a[r1]
            r2 = 0
            r0.<init>(r2, r1)
            r3.f24520a = r0
            return
    }
}
