package p274n4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k extends p274n4.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f65713b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f65714c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f65715d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f65716e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f65717f;

    public k(int r2, int r3, int r4, int[] r5, int[] r6) {
            r1 = this;
            java.lang.String r0 = "MLLT"
            r1.<init>(r0)
            r1.f65713b = r2
            r1.f65714c = r3
            r1.f65715d = r4
            r1.f65716e = r5
            r1.f65717f = r6
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 == 0) goto L39
            java.lang.Class r2 = r5.getClass()
            java.lang.Class<n4.k> r3 = p274n4.k.class
            if (r3 == r2) goto L10
            goto L39
        L10:
            n4.k r5 = (p274n4.k) r5
            int r2 = r4.f65713b
            int r3 = r5.f65713b
            if (r2 != r3) goto L39
            int r2 = r4.f65714c
            int r3 = r5.f65714c
            if (r2 != r3) goto L39
            int r2 = r4.f65715d
            int r3 = r5.f65715d
            if (r2 != r3) goto L39
            int[] r2 = r4.f65716e
            int[] r3 = r5.f65716e
            boolean r2 = java.util.Arrays.equals(r2, r3)
            if (r2 == 0) goto L39
            int[] r4 = r4.f65717f
            int[] r5 = r5.f65717f
            boolean r4 = java.util.Arrays.equals(r4, r5)
            if (r4 == 0) goto L39
            return r0
        L39:
            return r1
    }

    public final int hashCode() {
            r2 = this;
            r0 = 527(0x20f, float:7.38E-43)
            int r1 = r2.f65713b
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.f65714c
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.f65715d
            int r0 = r0 + r1
            int r0 = r0 * 31
            int[] r1 = r2.f65716e
            int r1 = java.util.Arrays.hashCode(r1)
            int r1 = r1 + r0
            int r1 = r1 * 31
            int[] r2 = r2.f65717f
            int r2 = java.util.Arrays.hashCode(r2)
            int r2 = r2 + r1
            return r2
    }
}
