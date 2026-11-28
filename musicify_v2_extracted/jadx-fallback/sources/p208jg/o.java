package p208jg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o implements p167hg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final javax.crypto.spec.SecretKeySpec f61233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f61234b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f61235c;

    public o(byte[] r3) throws java.security.GeneralSecurityException {
            r2 = this;
            r2.<init>()
            int r0 = r3.length
            p208jg.s.a(r0)
            javax.crypto.spec.SecretKeySpec r0 = new javax.crypto.spec.SecretKeySpec
            java.lang.String r1 = "AES"
            r0.<init>(r3, r1)
            r2.f61233a = r0
            jg.l<jg.m$a, javax.crypto.Cipher> r3 = p208jg.l.f61229e
            java.lang.String r1 = "AES/ECB/NoPadding"
            java.lang.Object r3 = r3.a(r1)
            javax.crypto.Cipher r3 = (javax.crypto.Cipher) r3
            r1 = 1
            r3.init(r1, r0)
            r0 = 16
            byte[] r0 = new byte[r0]
            byte[] r3 = r3.doFinal(r0)
            byte[] r3 = com.apple.android.music.library3.Q0.n(r3)
            r2.f61234b = r3
            byte[] r3 = com.apple.android.music.library3.Q0.n(r3)
            r2.f61235c = r3
            return
    }

    @Override // p167hg.a
    public final byte[] a(int r9, byte[] r10) throws java.security.GeneralSecurityException {
            r8 = this;
            r0 = 16
            if (r9 > r0) goto L75
            jg.l<jg.m$a, javax.crypto.Cipher> r1 = p208jg.l.f61229e
            java.lang.String r2 = "AES/ECB/NoPadding"
            java.lang.Object r1 = r1.a(r2)
            javax.crypto.Cipher r1 = (javax.crypto.Cipher) r1
            javax.crypto.spec.SecretKeySpec r2 = r8.f61233a
            r3 = 1
            r1.init(r3, r2)
            int r2 = r10.length
            double r4 = (double) r2
            r6 = 4625196817309499392(0x4030000000000000, double:16.0)
            double r4 = r4 / r6
            double r4 = java.lang.Math.ceil(r4)
            int r2 = (int) r4
            int r2 = java.lang.Math.max(r3, r2)
            int r4 = r2 * 16
            int r5 = r10.length
            r6 = 0
            if (r4 != r5) goto L32
            int r4 = r2 + (-1)
            int r4 = r4 * r0
            byte[] r8 = r8.f61234b
            byte[] r8 = p208jg.f.d(r4, r10, r6, r8, r0)
            goto L4c
        L32:
            int r4 = r2 + (-1)
            int r4 = r4 * r0
            int r5 = r10.length
            byte[] r4 = java.util.Arrays.copyOfRange(r10, r4, r5)
            int r5 = r4.length
            if (r5 >= r0) goto L6d
            byte[] r5 = java.util.Arrays.copyOf(r4, r0)
            int r4 = r4.length
            r7 = -128(0xffffffffffffff80, float:NaN)
            r5[r4] = r7
            byte[] r8 = r8.f61235c
            byte[] r8 = p208jg.f.e(r5, r8)
        L4c:
            byte[] r4 = new byte[r0]
            r5 = r6
        L4f:
            int r7 = r2 + (-1)
            if (r5 >= r7) goto L60
            int r7 = r5 * 16
            byte[] r4 = p208jg.f.d(r6, r4, r7, r10, r0)
            byte[] r4 = r1.doFinal(r4)
            int r5 = r5 + 1
            goto L4f
        L60:
            byte[] r8 = p208jg.f.e(r8, r4)
            byte[] r8 = r1.doFinal(r8)
            byte[] r8 = java.util.Arrays.copyOf(r8, r9)
            return r8
        L6d:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r9 = "x must be smaller than a block."
            r8.<init>(r9)
            throw r8
        L75:
            java.security.InvalidAlgorithmParameterException r8 = new java.security.InvalidAlgorithmParameterException
            java.lang.String r9 = "outputLength too large, max is 16 bytes"
            r8.<init>(r9)
            throw r8
    }
}
