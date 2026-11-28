package p128fh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements java.lang.Cloneable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f58157c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f58158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f58159b;

    static {
            r0 = 0
            int[] r0 = new int[r0]
            p128fh.a.f58157c = r0
            return
    }

    public a() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f58159b = r0
            int[] r0 = p128fh.a.f58157c
            r1.f58158a = r0
            return
    }

    public final void a(boolean r5) {
            r4 = this;
            int r0 = r4.f58159b
            r1 = 1
            int r0 = r0 + r1
            r4.c(r0)
            if (r5 == 0) goto L18
            int[] r5 = r4.f58158a
            int r0 = r4.f58159b
            int r2 = r0 / 32
            r3 = r5[r2]
            r0 = r0 & 31
            int r0 = r1 << r0
            r0 = r0 | r3
            r5[r2] = r0
        L18:
            int r5 = r4.f58159b
            int r5 = r5 + r1
            r4.f58159b = r5
            return
    }

    public final void b(int r7, int r8) {
            r6 = this;
            if (r8 < 0) goto L2b
            r0 = 32
            if (r8 > r0) goto L2b
            int r0 = r6.f58159b
            int r1 = r0 + r8
            r6.c(r1)
            r1 = 1
            int r8 = r8 - r1
        Lf:
            if (r8 < 0) goto L28
            int r2 = r1 << r8
            r2 = r2 & r7
            if (r2 == 0) goto L23
            int[] r2 = r6.f58158a
            int r3 = r0 / 32
            r4 = r2[r3]
            r5 = r0 & 31
            int r5 = r1 << r5
            r4 = r4 | r5
            r2[r3] = r4
        L23:
            int r0 = r0 + 1
            int r8 = r8 + (-1)
            goto Lf
        L28:
            r6.f58159b = r0
            return
        L2b:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r7 = "Num bits must be between 0 and 32"
            r6.<init>(r7)
            throw r6
    }

    public final void c(int r4) {
            r3 = this;
            int[] r0 = r3.f58158a
            int r0 = r0.length
            int r0 = r0 * 32
            if (r4 <= r0) goto L20
            float r4 = (float) r4
            r0 = 1061158912(0x3f400000, float:0.75)
            float r4 = r4 / r0
            double r0 = (double) r4
            double r0 = java.lang.Math.ceil(r0)
            int r4 = (int) r0
            int r4 = r4 + 31
            int r4 = r4 / 32
            int[] r4 = new int[r4]
            int[] r0 = r3.f58158a
            int r1 = r0.length
            r2 = 0
            java.lang.System.arraycopy(r0, r2, r4, r2, r1)
            r3.f58158a = r4
        L20:
            return
    }

    public final java.lang.Object clone() throws java.lang.CloneNotSupportedException {
            r2 = this;
            fh.a r0 = new fh.a
            int[] r1 = r2.f58158a
            java.lang.Object r1 = r1.clone()
            int[] r1 = (int[]) r1
            int r2 = r2.f58159b
            r0.<init>()
            r0.f58158a = r1
            r0.f58159b = r2
            return r0
    }

    public final boolean e(int r2) {
            r1 = this;
            int[] r1 = r1.f58158a
            int r0 = r2 / 32
            r1 = r1[r0]
            r2 = r2 & 31
            r0 = 1
            int r2 = r0 << r2
            r1 = r1 & r2
            if (r1 == 0) goto Lf
            return r0
        Lf:
            r1 = 0
            return r1
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            boolean r0 = r4 instanceof p128fh.a
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            fh.a r4 = (p128fh.a) r4
            int r0 = r3.f58159b
            int r2 = r4.f58159b
            if (r0 != r2) goto L1a
            int[] r3 = r3.f58158a
            int[] r4 = r4.f58158a
            boolean r3 = java.util.Arrays.equals(r3, r4)
            if (r3 == 0) goto L1a
            r3 = 1
            return r3
        L1a:
            return r1
    }

    public final int f() {
            r0 = this;
            int r0 = r0.f58159b
            int r0 = r0 + 7
            int r0 = r0 / 8
            return r0
    }

    public final int hashCode() {
            r1 = this;
            int r0 = r1.f58159b
            int r0 = r0 * 31
            int[] r1 = r1.f58158a
            int r1 = java.util.Arrays.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            int r1 = r3.f58159b
            int r2 = r1 / 8
            int r2 = r2 + r1
            int r2 = r2 + 1
            r0.<init>(r2)
            r1 = 0
        Ld:
            int r2 = r3.f58159b
            if (r1 >= r2) goto L2b
            r2 = r1 & 7
            if (r2 != 0) goto L1a
            r2 = 32
            r0.append(r2)
        L1a:
            boolean r2 = r3.e(r1)
            if (r2 == 0) goto L23
            r2 = 88
            goto L25
        L23:
            r2 = 46
        L25:
            r0.append(r2)
            int r1 = r1 + 1
            goto Ld
        L2b:
            java.lang.String r3 = r0.toString()
            return r3
    }
}
