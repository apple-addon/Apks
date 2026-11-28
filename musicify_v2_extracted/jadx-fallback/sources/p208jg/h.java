package p208jg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class h implements p208jg.n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f61219c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f61220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f61221b;

    static {
            r0 = 16
            byte[] r0 = new byte[r0]
            r0 = {x000e: FILL_ARRAY_DATA , data: [101, 120, 112, 97, 110, 100, 32, 51, 50, 45, 98, 121, 116, 101, 32, 107} // fill-array
            int[] r0 = k(r0)
            p208jg.h.f61219c = r0
            return
    }

    public h(byte[] r3, int r4) throws java.security.InvalidKeyException {
            r2 = this;
            r2.<init>()
            int r0 = r3.length
            r1 = 32
            if (r0 != r1) goto L11
            int[] r3 = k(r3)
            r2.f61220a = r3
            r2.f61221b = r4
            return
        L11:
            java.security.InvalidKeyException r2 = new java.security.InvalidKeyException
            java.lang.String r3 = "The key length in bytes must be 32."
            r2.<init>(r3)
            throw r2
    }

    public static void i(int r2, int r3, int r4, int r5, int[] r6) {
            r0 = r6[r2]
            r1 = r6[r3]
            int r0 = r0 + r1
            r6[r2] = r0
            r1 = r6[r5]
            r0 = r0 ^ r1
            int r1 = r0 << 16
            int r0 = r0 >>> (-16)
            r0 = r0 | r1
            r6[r5] = r0
            r1 = r6[r4]
            int r1 = r1 + r0
            r6[r4] = r1
            r0 = r6[r3]
            r0 = r0 ^ r1
            int r1 = r0 << 12
            int r0 = r0 >>> (-12)
            r0 = r0 | r1
            r6[r3] = r0
            r1 = r6[r2]
            int r1 = r1 + r0
            r6[r2] = r1
            r2 = r6[r5]
            r2 = r2 ^ r1
            int r0 = r2 << 8
            int r2 = r2 >>> (-8)
            r2 = r2 | r0
            r6[r5] = r2
            r5 = r6[r4]
            int r5 = r5 + r2
            r6[r4] = r5
            r2 = r6[r3]
            r2 = r2 ^ r5
            int r4 = r2 << 7
            int r2 = r2 >>> (-7)
            r2 = r2 | r4
            r6[r3] = r2
            return
    }

    public static void j(int[] r16) {
            r0 = r16
            r1 = 0
            r2 = r1
        L4:
            r3 = 10
            if (r2 >= r3) goto L3b
            r4 = 4
            r5 = 8
            r6 = 12
            i(r1, r4, r5, r6, r0)
            r7 = 1
            r8 = 5
            r9 = 9
            r10 = 13
            i(r7, r8, r9, r10, r0)
            r11 = 2
            r12 = 6
            r13 = 14
            i(r11, r12, r3, r13, r0)
            r14 = 3
            r15 = 7
            r4 = 11
            r9 = 15
            i(r14, r15, r4, r9, r0)
            i(r1, r8, r3, r9, r0)
            i(r7, r12, r4, r6, r0)
            i(r11, r15, r5, r10, r0)
            r3 = 4
            r4 = 9
            i(r14, r3, r4, r13, r0)
            int r2 = r2 + 1
            goto L4
        L3b:
            return
    }

    public static int[] k(byte[] r1) {
            java.nio.ByteBuffer r1 = java.nio.ByteBuffer.wrap(r1)
            java.nio.ByteOrder r0 = java.nio.ByteOrder.LITTLE_ENDIAN
            java.nio.ByteBuffer r1 = r1.order(r0)
            java.nio.IntBuffer r1 = r1.asIntBuffer()
            int r0 = r1.remaining()
            int[] r0 = new int[r0]
            r1.get(r0)
            return r0
    }

    @Override // p208jg.n
    public final byte[] a(byte[] r4) throws java.security.GeneralSecurityException {
            r3 = this;
            int r0 = r4.length
            r1 = 2147483647(0x7fffffff, float:NaN)
            int r2 = r3.g()
            int r1 = r1 - r2
            if (r0 > r1) goto L1d
            int r0 = r3.g()
            int r1 = r4.length
            int r0 = r0 + r1
            java.nio.ByteBuffer r0 = java.nio.ByteBuffer.allocate(r0)
            r3.f(r0, r4)
            byte[] r3 = r0.array()
            return r3
        L1d:
            java.security.GeneralSecurityException r3 = new java.security.GeneralSecurityException
            java.lang.String r4 = "plaintext too long"
            r3.<init>(r4)
            throw r3
    }

    @Override // p208jg.n
    public final byte[] b(byte[] r1) throws java.security.GeneralSecurityException {
            r0 = this;
            java.nio.ByteBuffer r1 = java.nio.ByteBuffer.wrap(r1)
            byte[] r0 = r0.e(r1)
            return r0
    }

    public final java.nio.ByteBuffer c(int r4, byte[] r5) {
            r3 = this;
            int[] r5 = k(r5)
            int[] r3 = r3.d(r4, r5)
            java.lang.Object r4 = r3.clone()
            int[] r4 = (int[]) r4
            j(r4)
            r5 = 0
            r0 = r5
        L13:
            int r1 = r3.length
            if (r0 >= r1) goto L20
            r1 = r3[r0]
            r2 = r4[r0]
            int r1 = r1 + r2
            r3[r0] = r1
            int r0 = r0 + 1
            goto L13
        L20:
            r4 = 64
            java.nio.ByteBuffer r4 = java.nio.ByteBuffer.allocate(r4)
            java.nio.ByteOrder r0 = java.nio.ByteOrder.LITTLE_ENDIAN
            java.nio.ByteBuffer r4 = r4.order(r0)
            java.nio.IntBuffer r0 = r4.asIntBuffer()
            r1 = 16
            r0.put(r3, r5, r1)
            return r4
    }

    public abstract int[] d(int r1, int[] r2);

    public final byte[] e(java.nio.ByteBuffer r3) throws java.security.GeneralSecurityException {
            r2 = this;
            int r0 = r3.remaining()
            int r1 = r2.g()
            if (r0 < r1) goto L23
            int r0 = r2.g()
            byte[] r0 = new byte[r0]
            r3.get(r0)
            int r1 = r3.remaining()
            java.nio.ByteBuffer r1 = java.nio.ByteBuffer.allocate(r1)
            r2.h(r0, r1, r3)
            byte[] r2 = r1.array()
            return r2
        L23:
            java.security.GeneralSecurityException r2 = new java.security.GeneralSecurityException
            java.lang.String r3 = "ciphertext too short"
            r2.<init>(r3)
            throw r2
    }

    public final void f(java.nio.ByteBuffer r3, byte[] r4) throws java.security.GeneralSecurityException {
            r2 = this;
            int r0 = r3.remaining()
            int r1 = r2.g()
            int r0 = r0 - r1
            int r1 = r4.length
            if (r0 < r1) goto L1f
            int r0 = r2.g()
            byte[] r0 = p208jg.r.a(r0)
            r3.put(r0)
            java.nio.ByteBuffer r4 = java.nio.ByteBuffer.wrap(r4)
            r2.h(r0, r3, r4)
            return
        L1f:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Given ByteBuffer output is too small"
            r2.<init>(r3)
            throw r2
    }

    public abstract int g();

    public final void h(byte[] r7, java.nio.ByteBuffer r8, java.nio.ByteBuffer r9) throws java.security.GeneralSecurityException {
            r6 = this;
            int r0 = r9.remaining()
            int r1 = r0 / 64
            int r2 = r1 + 1
            r3 = 0
        L9:
            if (r3 >= r2) goto L22
            int r4 = r6.f61221b
            int r4 = r4 + r3
            java.nio.ByteBuffer r4 = r6.c(r4, r7)
            r5 = 64
            if (r3 != r1) goto L1c
            int r5 = r0 % 64
            p208jg.f.c(r8, r9, r4, r5)
            goto L1f
        L1c:
            p208jg.f.c(r8, r9, r4, r5)
        L1f:
            int r3 = r3 + 1
            goto L9
        L22:
            return
    }
}
