package p445vi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p445vi.r f77887c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p445vi.s f77888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p503yi.e0 f77889b;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f77890a = null;

        static {
                vi.s[] r0 = p445vi.s.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                vi.s r1 = p445vi.s.INVARIANT     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                vi.s r1 = p445vi.s.IN     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                vi.s r1 = p445vi.s.OUT     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                vi.r.a.f77890a = r0
                return
        }
    }

    static {
            vi.r r0 = new vi.r
            r1 = 0
            r0.<init>(r1, r1)
            p445vi.r.f77887c = r0
            return
    }

    public r(p445vi.s r3, p503yi.e0 r4) {
            r2 = this;
            r2.<init>()
            r2.f77888a = r3
            r2.f77889b = r4
            r2 = 0
            r0 = 1
            if (r3 != 0) goto Ld
            r1 = r0
            goto Le
        Ld:
            r1 = r2
        Le:
            if (r4 != 0) goto L11
            r2 = r0
        L11:
            if (r1 != r2) goto L14
            return
        L14:
            if (r3 != 0) goto L19
            java.lang.String r2 = "Star projection must have no type specified."
            goto L2c
        L19:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "The projection variance "
            r2.<init>(r4)
            r2.append(r3)
            java.lang.String r3 = " requires type to be specified."
            r2.append(r3)
            java.lang.String r2 = r2.toString()
        L2c:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r2 = r2.toString()
            r3.<init>(r2)
            throw r3
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L1d
        L3:
            boolean r0 = r3 instanceof p445vi.r
            if (r0 != 0) goto L8
            goto L1b
        L8:
            vi.r r3 = (p445vi.r) r3
            vi.s r0 = r3.f77888a
            vi.s r1 = r2.f77888a
            if (r1 == r0) goto L11
            goto L1b
        L11:
            yi.e0 r2 = r2.f77889b
            yi.e0 r3 = r3.f77889b
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto L1d
        L1b:
            r2 = 0
            return r2
        L1d:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r2 = this;
            r0 = 0
            vi.s r1 = r2.f77888a
            if (r1 != 0) goto L7
            r1 = r0
            goto Lb
        L7:
            int r1 = r1.hashCode()
        Lb:
            int r1 = r1 * 31
            yi.e0 r2 = r2.f77889b
            if (r2 != 0) goto L12
            goto L16
        L12:
            int r0 = r2.hashCode()
        L16:
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r3 = this;
            r0 = -1
            vi.s r1 = r3.f77888a
            if (r1 != 0) goto L7
            r1 = r0
            goto Lf
        L7:
            int[] r2 = vi.r.a.f77890a
            int r1 = r1.ordinal()
            r1 = r2[r1]
        Lf:
            if (r1 == r0) goto L45
            r0 = 1
            yi.e0 r3 = r3.f77889b
            if (r1 == r0) goto L40
            r0 = 2
            if (r1 == r0) goto L31
            r0 = 3
            if (r1 != r0) goto L2b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "out "
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
        L2b:
            ai.n r3 = new ai.n
            r3.<init>()
            throw r3
        L31:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "in "
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
        L40:
            java.lang.String r3 = java.lang.String.valueOf(r3)
            return r3
        L45:
            java.lang.String r3 = "*"
            return r3
    }
}
