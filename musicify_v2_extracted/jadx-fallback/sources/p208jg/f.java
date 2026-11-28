package p208jg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f {
    public static byte[] a(byte[]... r7) throws java.security.GeneralSecurityException {
            int r0 = r7.length
            r1 = 0
            r2 = r1
            r3 = r2
        L4:
            if (r2 >= r0) goto L1c
            r4 = r7[r2]
            int r5 = r4.length
            r6 = 2147483647(0x7fffffff, float:NaN)
            int r6 = r6 - r5
            if (r3 > r6) goto L14
            int r4 = r4.length
            int r3 = r3 + r4
            int r2 = r2 + 1
            goto L4
        L14:
            java.security.GeneralSecurityException r7 = new java.security.GeneralSecurityException
            java.lang.String r0 = "exceeded size limit"
            r7.<init>(r0)
            throw r7
        L1c:
            byte[] r0 = new byte[r3]
            int r2 = r7.length
            r3 = r1
            r4 = r3
        L21:
            if (r3 >= r2) goto L2e
            r5 = r7[r3]
            int r6 = r5.length
            java.lang.System.arraycopy(r5, r1, r0, r4, r6)
            int r5 = r5.length
            int r4 = r4 + r5
            int r3 = r3 + 1
            goto L21
        L2e:
            return r0
    }

    public static final boolean b(byte[] r5, byte[] r6) {
            r0 = 0
            if (r5 == 0) goto L1d
            if (r6 != 0) goto L6
            goto L1d
        L6:
            int r1 = r5.length
            int r2 = r6.length
            if (r1 == r2) goto Lb
            return r0
        Lb:
            r1 = r0
            r2 = r1
        Ld:
            int r3 = r5.length
            if (r1 >= r3) goto L19
            r3 = r5[r1]
            r4 = r6[r1]
            r3 = r3 ^ r4
            r2 = r2 | r3
            int r1 = r1 + 1
            goto Ld
        L19:
            if (r2 != 0) goto L1d
            r5 = 1
            return r5
        L1d:
            return r0
    }

    public static final void c(java.nio.ByteBuffer r3, java.nio.ByteBuffer r4, java.nio.ByteBuffer r5, int r6) {
            if (r6 < 0) goto L28
            int r0 = r4.remaining()
            if (r0 < r6) goto L28
            int r0 = r5.remaining()
            if (r0 < r6) goto L28
            int r0 = r3.remaining()
            if (r0 < r6) goto L28
            r0 = 0
        L15:
            if (r0 >= r6) goto L27
            byte r1 = r4.get()
            byte r2 = r5.get()
            r1 = r1 ^ r2
            byte r1 = (byte) r1
            r3.put(r1)
            int r0 = r0 + 1
            goto L15
        L27:
            return
        L28:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "That combination of buffers, offsets and length to xor result in out-of-bond accesses."
            r3.<init>(r4)
            throw r3
    }

    public static final byte[] d(int r4, byte[] r5, int r6, byte[] r7, int r8) {
            if (r8 < 0) goto L1f
            int r0 = r5.length
            int r0 = r0 - r8
            if (r0 < r4) goto L1f
            int r0 = r7.length
            int r0 = r0 - r8
            if (r0 < r6) goto L1f
            byte[] r0 = new byte[r8]
            r1 = 0
        Ld:
            if (r1 >= r8) goto L1e
            int r2 = r1 + r4
            r2 = r5[r2]
            int r3 = r1 + r6
            r3 = r7[r3]
            r2 = r2 ^ r3
            byte r2 = (byte) r2
            r0[r1] = r2
            int r1 = r1 + 1
            goto Ld
        L1e:
            return r0
        L1f:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "That combination of buffers, offsets and length to xor result in out-of-bond accesses."
            r4.<init>(r5)
            throw r4
    }

    public static final byte[] e(byte[] r2, byte[] r3) {
            int r0 = r2.length
            int r1 = r3.length
            if (r0 != r1) goto Lb
            int r0 = r2.length
            r1 = 0
            byte[] r2 = d(r1, r2, r1, r3, r0)
            return r2
        Lb:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "The lengths of x and y should match."
            r2.<init>(r3)
            throw r2
    }
}
