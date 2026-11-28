package p208jg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements p040bg.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final jg.b.a f61203e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final p208jg.b.C0729b f61204f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f61205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f61206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final javax.crypto.spec.SecretKeySpec f61207c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f61208d;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends java.lang.ThreadLocal<javax.crypto.Cipher> {
        @Override // java.lang.ThreadLocal
        public final javax.crypto.Cipher initialValue() {
                r1 = this;
                jg.l<jg.m$a, javax.crypto.Cipher> r1 = p208jg.l.f61229e     // Catch: java.security.GeneralSecurityException -> Lb
                java.lang.String r0 = "AES/ECB/NOPADDING"
                java.lang.Object r1 = r1.a(r0)     // Catch: java.security.GeneralSecurityException -> Lb
                javax.crypto.Cipher r1 = (javax.crypto.Cipher) r1     // Catch: java.security.GeneralSecurityException -> Lb
                return r1
            Lb:
                r1 = move-exception
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                r0.<init>(r1)
                throw r0
        }
    }

    /* JADX INFO: renamed from: jg.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0729b extends java.lang.ThreadLocal<javax.crypto.Cipher> {
        @Override // java.lang.ThreadLocal
        public final javax.crypto.Cipher initialValue() {
                r1 = this;
                jg.l<jg.m$a, javax.crypto.Cipher> r1 = p208jg.l.f61229e     // Catch: java.security.GeneralSecurityException -> Lb
                java.lang.String r0 = "AES/CTR/NOPADDING"
                java.lang.Object r1 = r1.a(r0)     // Catch: java.security.GeneralSecurityException -> Lb
                javax.crypto.Cipher r1 = (javax.crypto.Cipher) r1     // Catch: java.security.GeneralSecurityException -> Lb
                return r1
            Lb:
                r1 = move-exception
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                r0.<init>(r1)
                throw r0
        }
    }

    static {
            jg.b$a r0 = new jg.b$a
            r0.<init>()
            p208jg.b.f61203e = r0
            jg.b$b r0 = new jg.b$b
            r0.<init>()
            p208jg.b.f61204f = r0
            return
    }

    public b(byte[] r3, int r4) throws java.security.GeneralSecurityException {
            r2 = this;
            r2.<init>()
            r0 = 12
            r1 = 16
            if (r4 == r0) goto L14
            if (r4 != r1) goto Lc
            goto L14
        Lc:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "IV size should be either 12 or 16 bytes"
            r2.<init>(r3)
            throw r2
        L14:
            r2.f61208d = r4
            int r4 = r3.length
            p208jg.s.a(r4)
            javax.crypto.spec.SecretKeySpec r4 = new javax.crypto.spec.SecretKeySpec
            java.lang.String r0 = "AES"
            r4.<init>(r3, r0)
            r2.f61207c = r4
            jg.b$a r3 = p208jg.b.f61203e
            java.lang.Object r3 = r3.get()
            javax.crypto.Cipher r3 = (javax.crypto.Cipher) r3
            r0 = 1
            r3.init(r0, r4)
            byte[] r4 = new byte[r1]
            byte[] r3 = r3.doFinal(r4)
            byte[] r3 = c(r3)
            r2.f61205a = r3
            byte[] r3 = c(r3)
            r2.f61206b = r3
            return
    }

    public static byte[] c(byte[] r6) {
            r0 = 16
            byte[] r0 = new byte[r0]
            r1 = 0
            r2 = r1
        L6:
            r3 = 15
            if (r2 >= r3) goto L1e
            r3 = r6[r2]
            int r3 = r3 << 1
            int r4 = r2 + 1
            r5 = r6[r4]
            r5 = r5 & 255(0xff, float:3.57E-43)
            int r5 = r5 >>> 7
            r3 = r3 ^ r5
            r3 = r3 & 255(0xff, float:3.57E-43)
            byte r3 = (byte) r3
            r0[r2] = r3
            r2 = r4
            goto L6
        L1e:
            r2 = r6[r3]
            int r2 = r2 << 1
            r6 = r6[r1]
            r6 = r6 & 128(0x80, float:1.8E-43)
            if (r6 != 0) goto L29
            goto L2b
        L29:
            r1 = 135(0x87, float:1.89E-43)
        L2b:
            r6 = r2 ^ r1
            byte r6 = (byte) r6
            r0[r3] = r6
            return r0
    }

    public static byte[] e(byte[] r5, byte[] r6) {
            int r0 = r5.length
            byte[] r1 = new byte[r0]
            r2 = 0
        L4:
            if (r2 >= r0) goto L11
            r3 = r5[r2]
            r4 = r6[r2]
            r3 = r3 ^ r4
            byte r3 = (byte) r3
            r1[r2] = r3
            int r2 = r2 + 1
            goto L4
        L11:
            return r1
    }

    @Override // p040bg.a
    public final byte[] a(byte[] r18, byte[] r19) throws java.security.GeneralSecurityException {
            r17 = this;
            r0 = r17
            r6 = r18
            int r1 = r6.length
            r2 = 2147483631(0x7fffffef, float:NaN)
            int r7 = r0.f61208d
            int r2 = r2 - r7
            if (r1 > r2) goto L7f
            int r1 = r6.length
            int r1 = r1 + r7
            r8 = 16
            int r1 = r1 + r8
            byte[] r9 = new byte[r1]
            byte[] r3 = p208jg.r.a(r7)
            r10 = 0
            java.lang.System.arraycopy(r3, r10, r9, r10, r7)
            jg.b$a r1 = p208jg.b.f61203e
            java.lang.Object r1 = r1.get()
            javax.crypto.Cipher r1 = (javax.crypto.Cipher) r1
            javax.crypto.spec.SecretKeySpec r11 = r0.f61207c
            r12 = 1
            r1.init(r12, r11)
            int r5 = r3.length
            r2 = 0
            r4 = 0
            byte[] r13 = r0.d(r1, r2, r3, r4, r5)
            if (r19 != 0) goto L37
            byte[] r0 = new byte[r10]
            r3 = r0
            goto L39
        L37:
            r3 = r19
        L39:
            int r5 = r3.length
            r2 = 1
            r4 = 0
            r0 = r17
            byte[] r14 = r0.d(r1, r2, r3, r4, r5)
            r15 = r0
            r16 = r1
            jg.b$b r0 = p208jg.b.f61204f
            java.lang.Object r0 = r0.get()
            javax.crypto.Cipher r0 = (javax.crypto.Cipher) r0
            javax.crypto.spec.IvParameterSpec r1 = new javax.crypto.spec.IvParameterSpec
            r1.<init>(r13)
            r0.init(r12, r11, r1)
            int r3 = r6.length
            int r5 = r15.f61208d
            r2 = 0
            r1 = r6
            r4 = r9
            r0.doFinal(r1, r2, r3, r4, r5)
            r3 = r4
            int r5 = r6.length
            r2 = 2
            int r4 = r15.f61208d
            r0 = r15
            r1 = r16
            byte[] r0 = r0.d(r1, r2, r3, r4, r5)
            int r1 = r6.length
            int r1 = r1 + r7
        L6c:
            if (r10 >= r8) goto L7e
            int r2 = r1 + r10
            r4 = r14[r10]
            r5 = r13[r10]
            r4 = r4 ^ r5
            r5 = r0[r10]
            r4 = r4 ^ r5
            byte r4 = (byte) r4
            r3[r2] = r4
            int r10 = r10 + 1
            goto L6c
        L7e:
            return r3
        L7f:
            java.security.GeneralSecurityException r0 = new java.security.GeneralSecurityException
            java.lang.String r1 = "plaintext too long"
            r0.<init>(r1)
            throw r0
    }

    @Override // p040bg.a
    public final byte[] b(byte[] r15, byte[] r16) throws java.security.GeneralSecurityException {
            r14 = this;
            int r1 = r15.length
            int r6 = r14.f61208d
            int r1 = r1 - r6
            r7 = 16
            int r8 = r1 + (-16)
            if (r8 < 0) goto L72
            jg.b$a r1 = p208jg.b.f61203e
            java.lang.Object r1 = r1.get()
            javax.crypto.Cipher r1 = (javax.crypto.Cipher) r1
            javax.crypto.spec.SecretKeySpec r9 = r14.f61207c
            r10 = 1
            r1.init(r10, r9)
            int r5 = r14.f61208d
            r2 = 0
            r4 = 0
            r0 = r14
            r3 = r15
            byte[] r11 = r0.d(r1, r2, r3, r4, r5)
            r12 = 0
            if (r16 != 0) goto L29
            byte[] r0 = new byte[r12]
            r3 = r0
            goto L2b
        L29:
            r3 = r16
        L2b:
            int r5 = r3.length
            r2 = 1
            r4 = 0
            r0 = r14
            byte[] r13 = r0.d(r1, r2, r3, r4, r5)
            r2 = 2
            int r4 = r14.f61208d
            r3 = r15
            r5 = r8
            byte[] r0 = r0.d(r1, r2, r3, r4, r5)
            int r1 = r15.length
            int r1 = r1 - r7
            r2 = r12
        L3f:
            if (r12 >= r7) goto L53
            int r4 = r1 + r12
            r4 = r15[r4]
            r8 = r13[r12]
            r4 = r4 ^ r8
            r8 = r11[r12]
            r4 = r4 ^ r8
            r8 = r0[r12]
            r4 = r4 ^ r8
            r2 = r2 | r4
            byte r2 = (byte) r2
            int r12 = r12 + 1
            goto L3f
        L53:
            if (r2 != 0) goto L6a
            jg.b$b r0 = p208jg.b.f61204f
            java.lang.Object r0 = r0.get()
            javax.crypto.Cipher r0 = (javax.crypto.Cipher) r0
            javax.crypto.spec.IvParameterSpec r1 = new javax.crypto.spec.IvParameterSpec
            r1.<init>(r11)
            r0.init(r10, r9, r1)
            byte[] r0 = r0.doFinal(r15, r6, r5)
            return r0
        L6a:
            javax.crypto.AEADBadTagException r0 = new javax.crypto.AEADBadTagException
            java.lang.String r1 = "tag mismatch"
            r0.<init>(r1)
            throw r0
        L72:
            java.security.GeneralSecurityException r0 = new java.security.GeneralSecurityException
            java.lang.String r1 = "ciphertext too short"
            r0.<init>(r1)
            throw r0
    }

    public final byte[] d(javax.crypto.Cipher r8, int r9, byte[] r10, int r11, int r12) throws javax.crypto.IllegalBlockSizeException, javax.crypto.BadPaddingException {
            r7 = this;
            r0 = 16
            byte[] r1 = new byte[r0]
            r2 = 15
            byte r9 = (byte) r9
            r1[r2] = r9
            byte[] r9 = r7.f61205a
            if (r12 != 0) goto L16
            byte[] r7 = e(r1, r9)
            byte[] r7 = r8.doFinal(r7)
            return r7
        L16:
            byte[] r1 = r8.doFinal(r1)
            r2 = 0
            r3 = r2
        L1c:
            int r4 = r12 - r3
            if (r4 <= r0) goto L38
            r4 = r2
        L21:
            if (r4 >= r0) goto L31
            r5 = r1[r4]
            int r6 = r11 + r3
            int r6 = r6 + r4
            r6 = r10[r6]
            r5 = r5 ^ r6
            byte r5 = (byte) r5
            r1[r4] = r5
            int r4 = r4 + 1
            goto L21
        L31:
            byte[] r1 = r8.doFinal(r1)
            int r3 = r3 + 16
            goto L1c
        L38:
            int r3 = r3 + r11
            int r11 = r11 + r12
            byte[] r10 = java.util.Arrays.copyOfRange(r10, r3, r11)
            int r11 = r10.length
            if (r11 != r0) goto L46
            byte[] r7 = e(r10, r9)
            goto L63
        L46:
            byte[] r7 = r7.f61206b
            byte[] r7 = java.util.Arrays.copyOf(r7, r0)
        L4c:
            int r9 = r10.length
            if (r2 >= r9) goto L5a
            r9 = r7[r2]
            r11 = r10[r2]
            r9 = r9 ^ r11
            byte r9 = (byte) r9
            r7[r2] = r9
            int r2 = r2 + 1
            goto L4c
        L5a:
            int r9 = r10.length
            int r10 = r10.length
            r10 = r7[r10]
            r10 = r10 ^ 128(0x80, float:1.8E-43)
            byte r10 = (byte) r10
            r7[r9] = r10
        L63:
            byte[] r7 = e(r1, r7)
            byte[] r7 = r8.doFinal(r7)
            return r7
    }
}
