package p021aj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f29131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f29132b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f29133c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f29134d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.List<java.lang.Integer> f29135e;

    public a(int... r4) {
            r3 = this;
            java.lang.String r0 = "numbers"
            kotlin.jvm.internal.l.g(r4, r0)
            r3.<init>()
            r3.f29131a = r4
            r0 = 0
            java.lang.Integer r0 = p042bi.n.V(r0, r4)
            r1 = -1
            if (r0 == 0) goto L17
            int r0 = r0.intValue()
            goto L18
        L17:
            r0 = r1
        L18:
            r3.f29132b = r0
            r0 = 1
            java.lang.Integer r0 = p042bi.n.V(r0, r4)
            if (r0 == 0) goto L26
            int r0 = r0.intValue()
            goto L27
        L26:
            r0 = r1
        L27:
            r3.f29133c = r0
            r0 = 2
            java.lang.Integer r0 = p042bi.n.V(r0, r4)
            if (r0 == 0) goto L34
            int r1 = r0.intValue()
        L34:
            r3.f29134d = r1
            int r0 = r4.length
            r1 = 3
            if (r0 <= r1) goto L63
            int r0 = r4.length
            r2 = 1024(0x400, float:1.435E-42)
            if (r0 > r2) goto L4f
            bi.m r0 = new bi.m
            r0.<init>(r4)
            int r4 = r4.length
            bi.c$d r2 = new bi.c$d
            r2.<init>(r0, r1, r4)
            java.util.List r4 = p042bi.v.M0(r2)
            goto L65
        L4f:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "BinaryVersion with length more than 1024 are not supported. Provided length "
            r0.<init>(r1)
            int r4 = r4.length
            r1 = 46
            java.lang.String r4 = J3.C1366x.d(r0, r4, r1)
            r3.<init>(r4)
            throw r3
        L63:
            bi.x r4 = p042bi.x.f36258a
        L65:
            r3.f29135e = r4
            return
    }

    public final boolean a(int r4, int r5, int r6) {
            r3 = this;
            r0 = 1
            int r1 = r3.f29132b
            if (r1 <= r4) goto L6
            return r0
        L6:
            r2 = 0
            if (r1 >= r4) goto La
            return r2
        La:
            int r4 = r3.f29133c
            if (r4 <= r5) goto Lf
            return r0
        Lf:
            if (r4 >= r5) goto L12
            return r2
        L12:
            int r3 = r3.f29134d
            if (r3 < r6) goto L17
            return r0
        L17:
            return r2
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r3 == 0) goto L30
            java.lang.Class r0 = r2.getClass()
            java.lang.Class r1 = r3.getClass()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L30
            aj.a r3 = (p021aj.a) r3
            int r0 = r3.f29132b
            int r1 = r2.f29132b
            if (r1 != r0) goto L30
            int r0 = r2.f29133c
            int r1 = r3.f29133c
            if (r0 != r1) goto L30
            int r0 = r2.f29134d
            int r1 = r3.f29134d
            if (r0 != r1) goto L30
            java.util.List<java.lang.Integer> r2 = r2.f29135e
            java.util.List<java.lang.Integer> r3 = r3.f29135e
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 == 0) goto L30
            r2 = 1
            return r2
        L30:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r3 = this;
            int r0 = r3.f29132b
            int r1 = r0 * 31
            int r2 = r3.f29133c
            int r1 = r1 + r2
            int r1 = r1 + r0
            int r0 = r1 * 31
            int r2 = r3.f29134d
            int r0 = r0 + r2
            int r0 = r0 + r1
            int r1 = r0 * 31
            java.util.List<java.lang.Integer> r3 = r3.f29135e
            int r3 = r3.hashCode()
            int r3 = r3 + r1
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r6 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            int[] r6 = r6.f29131a
            int r1 = r6.length
            r2 = 0
        L9:
            if (r2 >= r1) goto L1a
            r3 = r6[r2]
            r4 = -1
            if (r3 == r4) goto L1a
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r0.add(r3)
            int r2 = r2 + 1
            goto L9
        L1a:
            boolean r6 = r0.isEmpty()
            if (r6 == 0) goto L23
            java.lang.String r6 = "unknown"
            return r6
        L23:
            r3 = 0
            r4 = 0
            java.lang.String r1 = "."
            r2 = 0
            r5 = 62
            java.lang.String r6 = p042bi.v.j0(r0, r1, r2, r3, r4, r5)
            return r6
    }
}
