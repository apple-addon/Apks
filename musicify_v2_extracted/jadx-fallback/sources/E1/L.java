package E1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class L {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final L0.u f3070d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p507z1.C7015c f3071a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f3072b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p507z1.W f3073c;

    static {
            E1.J r0 = new E1.J
            r0.<init>()
            E1.K r1 = new E1.K
            r2 = 0
            r1.<init>(r2)
            L0.u r2 = new L0.u
            r2.<init>(r0, r1)
            E1.L.f3070d = r2
            return
    }

    public L(int r2, long r3, java.lang.String r5) {
            r1 = this;
            r0 = r2 & 1
            if (r0 == 0) goto L6
            java.lang.String r5 = ""
        L6:
            r2 = r2 & 2
            if (r2 == 0) goto Lc
            long r3 = p507z1.W.f86327b
        Lc:
            z1.c r2 = new z1.c
            r2.<init>(r5)
            r5 = 0
            r1.<init>(r2, r3, r5)
            return
    }

    public L(p507z1.C7015c r2, long r3, p507z1.W r5) {
            r1 = this;
            r1.<init>()
            r1.f3071a = r2
            java.lang.String r0 = r2.f86347b
            int r0 = r0.length()
            long r3 = Nj.C1727u0.h(r0, r3)
            r1.f3072b = r3
            if (r5 == 0) goto L25
            java.lang.String r2 = r2.f86347b
            int r2 = r2.length()
            long r3 = r5.f86329a
            long r2 = Nj.C1727u0.h(r2, r3)
            z1.W r4 = new z1.W
            r4.<init>(r2)
            goto L26
        L25:
            r4 = 0
        L26:
            r1.f3073c = r4
            return
    }

    public static E1.L a(E1.L r1, p507z1.C7015c r2, long r3, int r5) {
            r0 = r5 & 1
            if (r0 == 0) goto L6
            z1.c r2 = r1.f3071a
        L6:
            r0 = r5 & 2
            if (r0 == 0) goto Lc
            long r3 = r1.f3072b
        Lc:
            r5 = r5 & 4
            if (r5 == 0) goto L13
            z1.W r5 = r1.f3073c
            goto L14
        L13:
            r5 = 0
        L14:
            r1.getClass()
            E1.L r1 = new E1.L
            r1.<init>(r2, r3, r5)
            return r1
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof E1.L
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            E1.L r8 = (E1.L) r8
            long r3 = r8.f3072b
            long r5 = r7.f3072b
            boolean r1 = p507z1.W.c(r5, r3)
            if (r1 == 0) goto L2b
            z1.W r1 = r7.f3073c
            z1.W r3 = r8.f3073c
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 == 0) goto L2b
            z1.c r7 = r7.f3071a
            z1.c r8 = r8.f3071a
            boolean r7 = kotlin.jvm.internal.l.c(r7, r8)
            if (r7 == 0) goto L2b
            return r0
        L2b:
            return r2
    }

    public final int hashCode() {
            r4 = this;
            z1.c r0 = r4.f3071a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            int r2 = p507z1.W.f86328c
            long r2 = r4.f3072b
            int r0 = F9.h.b(r0, r1, r2)
            z1.W r4 = r4.f3073c
            if (r4 == 0) goto L1c
            long r1 = r4.f86329a
            int r4 = java.lang.Long.hashCode(r1)
            goto L1d
        L1c:
            r4 = 0
        L1d:
            int r0 = r0 + r4
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TextFieldValue(text='"
            r0.<init>(r1)
            z1.c r1 = r3.f3071a
            r0.append(r1)
            java.lang.String r1 = "', selection="
            r0.append(r1)
            long r1 = r3.f3072b
            java.lang.String r1 = p507z1.W.i(r1)
            r0.append(r1)
            java.lang.String r1 = ", composition="
            r0.append(r1)
            z1.W r3 = r3.f3073c
            r0.append(r3)
            r3 = 41
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
