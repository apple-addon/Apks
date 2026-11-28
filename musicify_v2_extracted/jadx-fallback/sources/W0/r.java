package W0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r extends W0.c {
    @Override // W0.c
    public final float[] a(float[] r5) {
            r4 = this;
            r4 = 0
            r0 = r5[r4]
            r1 = -1073741824(0xffffffffc0000000, float:-2.0)
            int r2 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r2 >= 0) goto La
            r0 = r1
        La:
            r2 = 1073741824(0x40000000, float:2.0)
            int r3 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r3 <= 0) goto L11
            r0 = r2
        L11:
            r5[r4] = r0
            r4 = 1
            r0 = r5[r4]
            int r3 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r3 >= 0) goto L1b
            r0 = r1
        L1b:
            int r3 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r3 <= 0) goto L20
            r0 = r2
        L20:
            r5[r4] = r0
            r4 = 2
            r0 = r5[r4]
            int r3 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r3 >= 0) goto L2a
            goto L2b
        L2a:
            r1 = r0
        L2b:
            int r0 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r0 <= 0) goto L30
            goto L31
        L30:
            r2 = r1
        L31:
            r5[r4] = r2
            return r5
    }

    @Override // W0.c
    public final float b(int r1) {
            r0 = this;
            r0 = 1073741824(0x40000000, float:2.0)
            return r0
    }

    @Override // W0.c
    public final float c(int r1) {
            r0 = this;
            r0 = -1073741824(0xffffffffc0000000, float:-2.0)
            return r0
    }

    @Override // W0.c
    public final long e(float r3, float r4, float r5) {
            r2 = this;
            r2 = -1073741824(0xffffffffc0000000, float:-2.0)
            int r5 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r5 >= 0) goto L7
            r3 = r2
        L7:
            r5 = 1073741824(0x40000000, float:2.0)
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 <= 0) goto Le
            r3 = r5
        Le:
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r0 >= 0) goto L13
            r4 = r2
        L13:
            int r2 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r2 <= 0) goto L18
            goto L19
        L18:
            r5 = r4
        L19:
            int r2 = java.lang.Float.floatToRawIntBits(r3)
            long r2 = (long) r2
            int r4 = java.lang.Float.floatToRawIntBits(r5)
            long r4 = (long) r4
            r0 = 32
            long r2 = r2 << r0
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r0
            long r2 = r2 | r4
            return r2
    }

    @Override // W0.c
    public final float[] f(float[] r5) {
            r4 = this;
            r4 = 0
            r0 = r5[r4]
            r1 = -1073741824(0xffffffffc0000000, float:-2.0)
            int r2 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r2 >= 0) goto La
            r0 = r1
        La:
            r2 = 1073741824(0x40000000, float:2.0)
            int r3 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r3 <= 0) goto L11
            r0 = r2
        L11:
            r5[r4] = r0
            r4 = 1
            r0 = r5[r4]
            int r3 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r3 >= 0) goto L1b
            r0 = r1
        L1b:
            int r3 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r3 <= 0) goto L20
            r0 = r2
        L20:
            r5[r4] = r0
            r4 = 2
            r0 = r5[r4]
            int r3 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r3 >= 0) goto L2a
            goto L2b
        L2a:
            r1 = r0
        L2b:
            int r0 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r0 <= 0) goto L30
            goto L31
        L30:
            r2 = r1
        L31:
            r5[r4] = r2
            return r5
    }

    @Override // W0.c
    public final float g(float r1, float r2, float r3) {
            r0 = this;
            r0 = -1073741824(0xffffffffc0000000, float:-2.0)
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 >= 0) goto L7
            r3 = r0
        L7:
            r0 = 1073741824(0x40000000, float:2.0)
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 <= 0) goto Le
            return r0
        Le:
            return r3
    }

    @Override // W0.c
    public final long h(float r3, float r4, float r5, float r6, W0.c r7) {
            r2 = this;
            r2 = -1073741824(0xffffffffc0000000, float:-2.0)
            int r0 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r0 >= 0) goto L7
            r3 = r2
        L7:
            r0 = 1073741824(0x40000000, float:2.0)
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 <= 0) goto Le
            r3 = r0
        Le:
            int r1 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r1 >= 0) goto L13
            r4 = r2
        L13:
            int r1 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r1 <= 0) goto L18
            r4 = r0
        L18:
            int r1 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r1 >= 0) goto L1d
            r5 = r2
        L1d:
            int r2 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r2 <= 0) goto L22
            goto L23
        L22:
            r0 = r5
        L23:
            long r2 = F3.m.b(r3, r4, r0, r6, r7)
            return r2
    }
}
