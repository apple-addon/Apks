package p213k0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements java.lang.CharSequence {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.List<p507z1.C7015c.d<p507z1.C7015c.a>> f61736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.List<p507z1.C7015c.d<p507z1.C7015c.a>> f61737b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.CharSequence f61738c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f61739d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p507z1.W f61740e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final kotlin.Pair<p213k0.g, p507z1.W> f61741f;

    public b() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public b(java.lang.CharSequence r3, long r4, p507z1.W r6, kotlin.Pair r7, java.util.List r8, java.util.List r9, int r10) {
            r2 = this;
            r0 = r10 & 4
            r1 = 0
            if (r0 == 0) goto L6
            r6 = r1
        L6:
            r0 = r10 & 8
            if (r0 == 0) goto Lb
            r7 = r1
        Lb:
            r0 = r10 & 16
            if (r0 == 0) goto L10
            r8 = r1
        L10:
            r10 = r10 & 32
            if (r10 == 0) goto L15
            r9 = r1
        L15:
            r2.<init>()
            r2.f61736a = r8
            r2.f61737b = r9
            boolean r8 = r3 instanceof p213k0.b
            if (r8 == 0) goto L26
            r8 = r3
            k0.b r8 = (p213k0.b) r8
            java.lang.CharSequence r8 = r8.f61738c
            goto L27
        L26:
            r8 = r3
        L27:
            r2.f61738c = r8
            int r8 = r3.length()
            long r4 = Nj.C1727u0.h(r8, r4)
            r2.f61739d = r4
            if (r6 == 0) goto L45
            int r4 = r3.length()
            long r5 = r6.f86329a
            long r4 = Nj.C1727u0.h(r4, r5)
            z1.W r6 = new z1.W
            r6.<init>(r4)
            goto L46
        L45:
            r6 = r1
        L46:
            r2.f61740e = r6
            if (r7 == 0) goto L64
            java.lang.Object r4 = r7.getSecond()
            z1.W r4 = (p507z1.W) r4
            long r4 = r4.f86329a
            int r3 = r3.length()
            long r3 = Nj.C1727u0.h(r3, r4)
            z1.W r5 = new z1.W
            r5.<init>(r3)
            r3 = 1
            kotlin.Pair r1 = kotlin.Pair.copy$default(r7, r1, r5, r3, r1)
        L64:
            r2.f61741f = r1
            return
    }

    @Override // java.lang.CharSequence
    public final char charAt(int r1) {
            r0 = this;
            java.lang.CharSequence r0 = r0.f61738c
            char r0 = r0.charAt(r1)
            return r0
    }

    public final boolean equals(java.lang.Object r7) {
            r6 = this;
            r0 = 1
            if (r6 != r7) goto L4
            return r0
        L4:
            r1 = 0
            if (r7 != 0) goto L8
            return r1
        L8:
            java.lang.Class r2 = r7.getClass()
            java.lang.Class<k0.b> r3 = p213k0.b.class
            if (r3 == r2) goto L11
            return r1
        L11:
            k0.b r7 = (p213k0.b) r7
            long r2 = r6.f61739d
            long r4 = r7.f61739d
            boolean r2 = p507z1.W.c(r2, r4)
            if (r2 != 0) goto L1e
            return r1
        L1e:
            z1.W r2 = r6.f61740e
            z1.W r3 = r7.f61740e
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto L29
            return r1
        L29:
            kotlin.Pair<k0.g, z1.W> r2 = r6.f61741f
            kotlin.Pair<k0.g, z1.W> r3 = r7.f61741f
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto L34
            return r1
        L34:
            java.util.List<z1.c$d<z1.c$a>> r2 = r6.f61736a
            java.util.List<z1.c$d<z1.c$a>> r3 = r7.f61736a
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto L3f
            return r1
        L3f:
            java.lang.CharSequence r6 = r6.f61738c
            java.lang.CharSequence r7 = r7.f61738c
            boolean r6 = Gj.w.v(r6, r7)
            if (r6 != 0) goto L4a
            return r1
        L4a:
            return r0
    }

    public final int hashCode() {
            r5 = this;
            java.lang.CharSequence r0 = r5.f61738c
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            int r2 = p507z1.W.f86328c
            long r2 = r5.f61739d
            int r0 = F9.h.b(r0, r1, r2)
            r2 = 0
            z1.W r3 = r5.f61740e
            if (r3 == 0) goto L1d
            long r3 = r3.f86329a
            int r3 = java.lang.Long.hashCode(r3)
            goto L1e
        L1d:
            r3 = r2
        L1e:
            int r0 = r0 + r3
            int r0 = r0 * r1
            kotlin.Pair<k0.g, z1.W> r3 = r5.f61741f
            if (r3 == 0) goto L29
            int r3 = r3.hashCode()
            goto L2a
        L29:
            r3 = r2
        L2a:
            int r0 = r0 + r3
            int r0 = r0 * r1
            java.util.List<z1.c$d<z1.c$a>> r5 = r5.f61736a
            if (r5 == 0) goto L34
            int r2 = r5.hashCode()
        L34:
            int r0 = r0 + r2
            return r0
    }

    @Override // java.lang.CharSequence
    public final int length() {
            r0 = this;
            java.lang.CharSequence r0 = r0.f61738c
            int r0 = r0.length()
            return r0
    }

    @Override // java.lang.CharSequence
    public final java.lang.CharSequence subSequence(int r1, int r2) {
            r0 = this;
            java.lang.CharSequence r0 = r0.f61738c
            java.lang.CharSequence r0 = r0.subSequence(r1, r2)
            return r0
    }

    @Override // java.lang.CharSequence
    public final java.lang.String toString() {
            r0 = this;
            java.lang.CharSequence r0 = r0.f61738c
            java.lang.String r0 = r0.toString()
            return r0
    }
}
