package p208jg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements p040bg.c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.util.List f61211c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f61212d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f61213e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p208jg.o f61214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f61215b;

    static {
            r0 = 64
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Integer[] r0 = new java.lang.Integer[]{r0}
            java.util.List r0 = java.util.Arrays.asList(r0)
            java.util.List r0 = (java.util.List) r0
            p208jg.d.f61211c = r0
            r0 = 16
            byte[] r1 = new byte[r0]
            p208jg.d.f61212d = r1
            byte[] r0 = new byte[r0]
            r0 = {x0020: FILL_ARRAY_DATA , data: [0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1} // fill-array
            p208jg.d.f61213e = r0
            return
    }

    public d(byte[] r4) throws java.security.GeneralSecurityException {
            r3 = this;
            r3.<init>()
            int r0 = r4.length
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.util.List r1 = p208jg.d.f61211c
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto L2a
            int r0 = r4.length
            int r0 = r0 / 2
            r1 = 0
            byte[] r0 = java.util.Arrays.copyOfRange(r4, r1, r0)
            int r1 = r4.length
            int r1 = r1 / 2
            int r2 = r4.length
            byte[] r4 = java.util.Arrays.copyOfRange(r4, r1, r2)
            r3.f61215b = r4
            jg.o r4 = new jg.o
            r4.<init>(r0)
            r3.f61214a = r4
            return
        L2a:
            java.security.InvalidKeyException r3 = new java.security.InvalidKeyException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "invalid key size: "
            r0.<init>(r1)
            int r4 = r4.length
            java.lang.String r1 = " bytes; key must have 64 bytes"
            java.lang.String r4 = G8.m.b(r4, r1, r0)
            r3.<init>(r4)
            throw r3
    }

    @Override // p040bg.c
    public final byte[] a(byte[] r5, byte[] r6) throws java.security.GeneralSecurityException {
            r4 = this;
            int r0 = r5.length
            r1 = 2147483631(0x7fffffef, float:NaN)
            if (r0 > r1) goto L4f
            jg.l<jg.m$a, javax.crypto.Cipher> r0 = p208jg.l.f61229e
            java.lang.String r1 = "AES/CTR/NoPadding"
            java.lang.Object r0 = r0.a(r1)
            javax.crypto.Cipher r0 = (javax.crypto.Cipher) r0
            byte[][] r6 = new byte[][]{r6, r5}
            byte[] r6 = r4.c(r6)
            java.lang.Object r1 = r6.clone()
            byte[] r1 = (byte[]) r1
            r2 = 8
            r3 = r1[r2]
            r3 = r3 & 127(0x7f, float:1.78E-43)
            byte r3 = (byte) r3
            r1[r2] = r3
            r2 = 12
            r3 = r1[r2]
            r3 = r3 & 127(0x7f, float:1.78E-43)
            byte r3 = (byte) r3
            r1[r2] = r3
            javax.crypto.spec.SecretKeySpec r2 = new javax.crypto.spec.SecretKeySpec
            byte[] r4 = r4.f61215b
            java.lang.String r3 = "AES"
            r2.<init>(r4, r3)
            javax.crypto.spec.IvParameterSpec r4 = new javax.crypto.spec.IvParameterSpec
            r4.<init>(r1)
            r1 = 1
            r0.init(r1, r2, r4)
            byte[] r4 = r0.doFinal(r5)
            byte[][] r4 = new byte[][]{r6, r4}
            byte[] r4 = p208jg.f.a(r4)
            return r4
        L4f:
            java.security.GeneralSecurityException r4 = new java.security.GeneralSecurityException
            java.lang.String r5 = "plaintext too long"
            r4.<init>(r5)
            throw r4
    }

    @Override // p040bg.c
    public final byte[] b(byte[] r9, byte[] r10) throws java.security.GeneralSecurityException {
            r8 = this;
            int r0 = r9.length
            r1 = 16
            if (r0 < r1) goto L6b
            jg.l<jg.m$a, javax.crypto.Cipher> r0 = p208jg.l.f61229e
            java.lang.String r2 = "AES/CTR/NoPadding"
            java.lang.Object r0 = r0.a(r2)
            javax.crypto.Cipher r0 = (javax.crypto.Cipher) r0
            r2 = 0
            byte[] r3 = java.util.Arrays.copyOfRange(r9, r2, r1)
            java.lang.Object r4 = r3.clone()
            byte[] r4 = (byte[]) r4
            r5 = 8
            r6 = r4[r5]
            r6 = r6 & 127(0x7f, float:1.78E-43)
            byte r6 = (byte) r6
            r4[r5] = r6
            r5 = 12
            r6 = r4[r5]
            r6 = r6 & 127(0x7f, float:1.78E-43)
            byte r6 = (byte) r6
            r4[r5] = r6
            javax.crypto.spec.SecretKeySpec r5 = new javax.crypto.spec.SecretKeySpec
            byte[] r6 = r8.f61215b
            java.lang.String r7 = "AES"
            r5.<init>(r6, r7)
            javax.crypto.spec.IvParameterSpec r6 = new javax.crypto.spec.IvParameterSpec
            r6.<init>(r4)
            r4 = 2
            r0.init(r4, r5, r6)
            int r4 = r9.length
            byte[] r9 = java.util.Arrays.copyOfRange(r9, r1, r4)
            byte[] r0 = r0.doFinal(r9)
            int r9 = r9.length
            if (r9 != 0) goto L54
            if (r0 != 0) goto L54
            boolean r9 = p133g1.c.k()
            if (r9 == 0) goto L54
            byte[] r0 = new byte[r2]
        L54:
            byte[][] r9 = new byte[][]{r10, r0}
            byte[] r8 = r8.c(r9)
            boolean r8 = p208jg.f.b(r3, r8)
            if (r8 == 0) goto L63
            return r0
        L63:
            javax.crypto.AEADBadTagException r8 = new javax.crypto.AEADBadTagException
            java.lang.String r9 = "Integrity check failed."
            r8.<init>(r9)
            throw r8
        L6b:
            java.security.GeneralSecurityException r8 = new java.security.GeneralSecurityException
            java.lang.String r9 = "Ciphertext too short."
            r8.<init>(r9)
            throw r8
    }

    public final byte[] c(byte[]... r8) throws java.security.GeneralSecurityException {
            r7 = this;
            int r0 = r8.length
            jg.o r7 = r7.f61214a
            r1 = 16
            if (r0 != 0) goto Le
            byte[] r8 = p208jg.d.f61213e
            byte[] r7 = r7.a(r1, r8)
            return r7
        Le:
            byte[] r0 = p208jg.d.f61212d
            byte[] r0 = r7.a(r1, r0)
            r2 = 0
            r3 = r2
        L16:
            int r4 = r8.length
            int r4 = r4 + (-1)
            if (r3 >= r4) goto L30
            r4 = r8[r3]
            if (r4 != 0) goto L21
            byte[] r4 = new byte[r2]
        L21:
            byte[] r0 = com.apple.android.music.library3.Q0.n(r0)
            byte[] r4 = r7.a(r1, r4)
            byte[] r0 = p208jg.f.e(r0, r4)
            int r3 = r3 + 1
            goto L16
        L30:
            int r3 = r8.length
            int r3 = r3 + (-1)
            r8 = r8[r3]
            int r3 = r8.length
            if (r3 < r1) goto L5c
            int r3 = r8.length
            int r4 = r0.length
            if (r3 < r4) goto L54
            int r3 = r8.length
            int r4 = r0.length
            int r3 = r3 - r4
            int r4 = r8.length
            byte[] r8 = java.util.Arrays.copyOf(r8, r4)
        L44:
            int r4 = r0.length
            if (r2 >= r4) goto L70
            int r4 = r3 + r2
            r5 = r8[r4]
            r6 = r0[r2]
            r5 = r5 ^ r6
            byte r5 = (byte) r5
            r8[r4] = r5
            int r2 = r2 + 1
            goto L44
        L54:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r8 = "xorEnd requires a.length >= b.length"
            r7.<init>(r8)
            throw r7
        L5c:
            int r2 = r8.length
            if (r2 >= r1) goto L75
            byte[] r2 = java.util.Arrays.copyOf(r8, r1)
            int r8 = r8.length
            r3 = -128(0xffffffffffffff80, float:NaN)
            r2[r8] = r3
            byte[] r8 = com.apple.android.music.library3.Q0.n(r0)
            byte[] r8 = p208jg.f.e(r2, r8)
        L70:
            byte[] r7 = r7.a(r1, r8)
            return r7
        L75:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r8 = "x must be smaller than a block."
            r7.<init>(r8)
            throw r7
    }
}
