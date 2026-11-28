package Ij;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements java.lang.Comparable<Ij.a>, java.io.Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Ij.a f7829c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f7830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f7831b;

    static {
            Ij.a r0 = new Ij.a
            r1 = 0
            r0.<init>(r1, r1)
            Ij.a.f7829c = r0
            return
    }

    public a(long r1, long r3) {
            r0 = this;
            r0.<init>()
            r0.f7830a = r1
            r0.f7831b = r3
            return
    }

    private final java.lang.Object writeReplace() {
            r5 = this;
            Ij.c r0 = new Ij.c
            long r1 = r5.f7830a
            long r3 = r5.f7831b
            r0.<init>(r1, r3)
            return r0
    }

    @Override // java.lang.Comparable
    public final int compareTo(Ij.a r6) {
            r5 = this;
            Ij.a r6 = (Ij.a) r6
            java.lang.String r0 = "other"
            kotlin.jvm.internal.l.g(r6, r0)
            long r0 = r5.f7830a
            long r2 = r6.f7830a
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto L14
            int r5 = java.lang.Long.compareUnsigned(r0, r2)
            return r5
        L14:
            long r0 = r5.f7831b
            long r5 = r6.f7831b
            int r5 = java.lang.Long.compareUnsigned(r0, r5)
            return r5
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof Ij.a
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            Ij.a r8 = (Ij.a) r8
            long r3 = r8.f7830a
            long r5 = r7.f7830a
            int r1 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r1 != 0) goto L1d
            long r3 = r7.f7831b
            long r7 = r8.f7831b
            int r7 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r7 != 0) goto L1d
            return r0
        L1d:
            return r2
    }

    public final int hashCode() {
            r4 = this;
            long r0 = r4.f7830a
            long r2 = r4.f7831b
            long r0 = r0 ^ r2
            int r4 = java.lang.Long.hashCode(r0)
            return r4
    }

    public final java.lang.String toString() {
            r8 = this;
            r0 = 36
            byte[] r3 = new byte[r0]
            long r1 = r8.f7830a
            r4 = 0
            r5 = 0
            r6 = 4
            Ij.b.f(r1, r3, r4, r5, r6)
            r0 = 8
            r7 = 45
            r3[r0] = r7
            long r1 = r8.f7830a
            r4 = 9
            r5 = 4
            r6 = 6
            Ij.b.f(r1, r3, r4, r5, r6)
            r0 = 13
            r3[r0] = r7
            long r1 = r8.f7830a
            r4 = 14
            r5 = 6
            r6 = 8
            Ij.b.f(r1, r3, r4, r5, r6)
            r0 = 18
            r3[r0] = r7
            long r1 = r8.f7831b
            r4 = 19
            r5 = 0
            r6 = 2
            Ij.b.f(r1, r3, r4, r5, r6)
            r0 = 23
            r3[r0] = r7
            long r1 = r8.f7831b
            r4 = 24
            r5 = 2
            r6 = 8
            Ij.b.f(r1, r3, r4, r5, r6)
            java.lang.String r8 = Gj.w.w(r3)
            return r8
    }
}
