package W0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f24659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f24660b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f24661c;

    public c(int r1, long r2, java.lang.String r4) {
            r0 = this;
            r0.<init>()
            r0.f24659a = r4
            r0.f24660b = r2
            r0.f24661c = r1
            int r0 = r4.length()
            if (r0 == 0) goto L1f
            r0 = -1
            if (r1 < r0) goto L17
            r0 = 63
            if (r1 > r0) goto L17
            return
        L17:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "The id must be between -1 and 63"
            r0.<init>(r1)
            throw r0
        L1f:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "The name of a color space cannot be null and must contain at least 1 character"
            r0.<init>(r1)
            throw r0
    }

    public abstract float[] a(float[] r1);

    public abstract float b(int r1);

    public abstract float c(int r1);

    public boolean d() {
            r0 = this;
            r0 = 0
            return r0
    }

    public long e(float r4, float r5, float r6) {
            r3 = this;
            r0 = 1
            r1 = 0
            r2 = 3
            float[] r2 = new float[r2]
            r2[r1] = r4
            r2[r0] = r5
            r4 = 2
            r2[r4] = r6
            float[] r3 = r3.f(r2)
            r4 = r3[r1]
            r3 = r3[r0]
            int r4 = java.lang.Float.floatToRawIntBits(r4)
            long r4 = (long) r4
            int r3 = java.lang.Float.floatToRawIntBits(r3)
            long r0 = (long) r3
            r3 = 32
            long r3 = r4 << r3
            r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r5 = r5 & r0
            long r3 = r3 | r5
            return r3
    }

    public boolean equals(java.lang.Object r4) {
            r3 = this;
            if (r3 != r4) goto L4
            r3 = 1
            return r3
        L4:
            r0 = 0
            if (r4 == 0) goto L2f
            java.lang.Class r1 = r3.getClass()
            java.lang.Class r2 = r4.getClass()
            if (r1 == r2) goto L12
            goto L2f
        L12:
            W0.c r4 = (W0.c) r4
            int r1 = r3.f24661c
            int r2 = r4.f24661c
            if (r1 == r2) goto L1b
            return r0
        L1b:
            java.lang.String r1 = r3.f24659a
            java.lang.String r2 = r4.f24659a
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 != 0) goto L26
            return r0
        L26:
            long r0 = r3.f24660b
            long r3 = r4.f24660b
            boolean r3 = W0.b.a(r0, r3)
            return r3
        L2f:
            return r0
    }

    public abstract float[] f(float[] r1);

    public float g(float r4, float r5, float r6) {
            r3 = this;
            r0 = 2
            r1 = 3
            float[] r1 = new float[r1]
            r2 = 0
            r1[r2] = r4
            r4 = 1
            r1[r4] = r5
            r1[r0] = r6
            float[] r3 = r3.f(r1)
            r3 = r3[r0]
            return r3
    }

    public long h(float r4, float r5, float r6, float r7, W0.c r8) {
            r3 = this;
            int r0 = W0.b.f24658e
            r0 = 32
            long r1 = r3.f24660b
            long r0 = r1 >> r0
            int r0 = (int) r0
            float[] r0 = new float[r0]
            r1 = 0
            r0[r1] = r4
            r4 = 1
            r0[r4] = r5
            r5 = 2
            r0[r5] = r6
            float[] r3 = r3.a(r0)
            r6 = r3[r1]
            r4 = r3[r4]
            r3 = r3[r5]
            long r3 = F3.m.b(r6, r4, r3, r7, r8)
            return r3
    }

    public int hashCode() {
            r4 = this;
            java.lang.String r0 = r4.f24659a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            int r2 = W0.b.f24658e
            long r2 = r4.f24660b
            int r0 = F9.h.b(r0, r1, r2)
            int r4 = r4.f24661c
            int r0 = r0 + r4
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r3.f24659a
            r0.append(r1)
            java.lang.String r1 = " (id="
            r0.append(r1)
            int r1 = r3.f24661c
            r0.append(r1)
            java.lang.String r1 = ", model="
            r0.append(r1)
            long r1 = r3.f24660b
            java.lang.String r3 = W0.b.b(r1)
            r0.append(r3)
            r3 = 41
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
