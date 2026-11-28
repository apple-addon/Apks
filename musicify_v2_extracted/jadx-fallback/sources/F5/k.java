package F5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k implements java.lang.Comparable<F5.k> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final F5.k f3902f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3903a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3904b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3905c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f3906d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p020ai.t f3907e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static F5.k a(java.lang.String r5) {
                if (r5 == 0) goto L52
                boolean r0 = Gj.A.Q(r5)
                if (r0 == 0) goto L9
                goto L52
            L9:
                java.lang.String r0 = "(\\d+)(?:\\.(\\d+))(?:\\.(\\d+))(?:-(.+))?"
                java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
                java.util.regex.Matcher r5 = r0.matcher(r5)
                boolean r0 = r5.matches()
                if (r0 != 0) goto L1a
                goto L52
            L1a:
                r0 = 1
                java.lang.String r0 = r5.group(r0)
                if (r0 == 0) goto L52
                int r0 = java.lang.Integer.parseInt(r0)
                r1 = 2
                java.lang.String r1 = r5.group(r1)
                if (r1 == 0) goto L52
                int r1 = java.lang.Integer.parseInt(r1)
                r2 = 3
                java.lang.String r2 = r5.group(r2)
                if (r2 == 0) goto L52
                int r2 = java.lang.Integer.parseInt(r2)
                r3 = 4
                java.lang.String r4 = r5.group(r3)
                if (r4 == 0) goto L47
                java.lang.String r5 = r5.group(r3)
                goto L49
            L47:
                java.lang.String r5 = ""
            L49:
                F5.k r3 = new F5.k
                kotlin.jvm.internal.l.d(r5)
                r3.<init>(r0, r1, r5, r2)
                return r3
            L52:
                r5 = 0
                return r5
        }
    }

    static {
            F5.k r0 = new F5.k
            r1 = 0
            java.lang.String r2 = ""
            r0.<init>(r1, r1, r2, r1)
            F5.k r0 = new F5.k
            r3 = 1
            r0.<init>(r1, r3, r2, r1)
            F5.k.f3902f = r0
            F5.k r0 = new F5.k
            r0.<init>(r3, r1, r2, r1)
            return
    }

    public k(int r1, int r2, java.lang.String r3, int r4) {
            r0 = this;
            r0.<init>()
            r0.f3903a = r1
            r0.f3904b = r2
            r0.f3905c = r4
            r0.f3906d = r3
            F5.j r1 = new F5.j
            r2 = 0
            r1.<init>(r0, r2)
            ai.t r1 = p020ai.l.b(r1)
            r0.f3907e = r1
            return
    }

    @Override // java.lang.Comparable
    public final int compareTo(F5.k r2) {
            r1 = this;
            F5.k r2 = (F5.k) r2
            java.lang.String r0 = "other"
            kotlin.jvm.internal.l.g(r2, r0)
            ai.t r1 = r1.f3907e
            java.lang.Object r1 = r1.getValue()
            java.lang.String r0 = "getValue(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            java.math.BigInteger r1 = (java.math.BigInteger) r1
            ai.t r2 = r2.f3907e
            java.lang.Object r2 = r2.getValue()
            kotlin.jvm.internal.l.f(r2, r0)
            java.math.BigInteger r2 = (java.math.BigInteger) r2
            int r1 = r1.compareTo(r2)
            return r1
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            boolean r0 = r4 instanceof F5.k
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            F5.k r4 = (F5.k) r4
            int r0 = r4.f3903a
            int r2 = r3.f3903a
            if (r2 != r0) goto L1c
            int r0 = r3.f3904b
            int r2 = r4.f3904b
            if (r0 != r2) goto L1c
            int r3 = r3.f3905c
            int r4 = r4.f3905c
            if (r3 != r4) goto L1c
            r3 = 1
            return r3
        L1c:
            return r1
    }

    public final int hashCode() {
            r2 = this;
            r0 = 527(0x20f, float:7.38E-43)
            int r1 = r2.f3903a
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.f3904b
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r2 = r2.f3905c
            int r0 = r0 + r2
            return r0
    }

    public final java.lang.String toString() {
            r4 = this;
            java.lang.String r0 = r4.f3906d
            boolean r1 = Gj.A.Q(r0)
            if (r1 != 0) goto Lf
            java.lang.String r1 = "-"
            java.lang.String r0 = A.b.e(r1, r0)
            goto L11
        Lf:
            java.lang.String r0 = ""
        L11:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            int r2 = r4.f3903a
            r1.append(r2)
            r2 = 46
            r1.append(r2)
            int r3 = r4.f3904b
            r1.append(r3)
            r1.append(r2)
            int r4 = r4.f3905c
            java.lang.String r4 = G8.m.b(r4, r0, r1)
            return r4
    }
}
