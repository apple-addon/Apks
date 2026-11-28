package p208jg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements p208jg.n {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p208jg.a.C0728a f61199d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final javax.crypto.spec.SecretKeySpec f61200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f61201b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f61202c;

    /* JADX INFO: renamed from: jg.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0728a extends java.lang.ThreadLocal<javax.crypto.Cipher> {
        @Override // java.lang.ThreadLocal
        public final javax.crypto.Cipher initialValue() {
                r1 = this;
                jg.l<jg.m$a, javax.crypto.Cipher> r1 = p208jg.l.f61229e     // Catch: java.security.GeneralSecurityException -> Lb
                java.lang.String r0 = "AES/CTR/NoPadding"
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
            jg.a$a r0 = new jg.a$a
            r0.<init>()
            p208jg.a.f61199d = r0
            return
    }

    public a(byte[] r3, int r4) throws java.security.GeneralSecurityException {
            r2 = this;
            r2.<init>()
            int r0 = r3.length
            p208jg.s.a(r0)
            javax.crypto.spec.SecretKeySpec r0 = new javax.crypto.spec.SecretKeySpec
            java.lang.String r1 = "AES"
            r0.<init>(r3, r1)
            r2.f61200a = r0
            jg.a$a r3 = p208jg.a.f61199d
            java.lang.Object r3 = r3.get()
            javax.crypto.Cipher r3 = (javax.crypto.Cipher) r3
            int r3 = r3.getBlockSize()
            r2.f61202c = r3
            r0 = 12
            if (r4 < r0) goto L27
            if (r4 > r3) goto L27
            r2.f61201b = r4
            return
        L27:
            java.security.GeneralSecurityException r2 = new java.security.GeneralSecurityException
            java.lang.String r3 = "invalid IV size"
            r2.<init>(r3)
            throw r2
    }

    @Override // p208jg.n
    public final byte[] a(byte[] r12) throws java.security.GeneralSecurityException {
            r11 = this;
            int r0 = r12.length
            r1 = 2147483647(0x7fffffff, float:NaN)
            int r2 = r11.f61201b
            int r3 = r1 - r2
            if (r0 > r3) goto L21
            int r0 = r12.length
            int r0 = r0 + r2
            byte[] r7 = new byte[r0]
            byte[] r9 = p208jg.r.a(r2)
            r0 = 0
            java.lang.System.arraycopy(r9, r0, r7, r0, r2)
            int r6 = r12.length
            int r8 = r11.f61201b
            r10 = 1
            r5 = 0
            r3 = r11
            r4 = r12
            r3.c(r4, r5, r6, r7, r8, r9, r10)
            return r7
        L21:
            java.security.GeneralSecurityException r11 = new java.security.GeneralSecurityException
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r0 = "plaintext length can not exceed "
            r12.<init>(r0)
            int r1 = r1 - r2
            r12.append(r1)
            java.lang.String r12 = r12.toString()
            r11.<init>(r12)
            throw r11
    }

    @Override // p208jg.n
    public final byte[] b(byte[] r11) throws java.security.GeneralSecurityException {
            r10 = this;
            int r0 = r11.length
            int r1 = r10.f61201b
            if (r0 < r1) goto L1c
            byte[] r8 = new byte[r1]
            r0 = 0
            java.lang.System.arraycopy(r11, r0, r8, r0, r1)
            int r0 = r11.length
            int r4 = r10.f61201b
            int r0 = r0 - r4
            byte[] r6 = new byte[r0]
            int r0 = r11.length
            int r5 = r0 - r4
            r7 = 0
            r9 = 0
            r2 = r10
            r3 = r11
            r2.c(r3, r4, r5, r6, r7, r8, r9)
            return r6
        L1c:
            java.security.GeneralSecurityException r10 = new java.security.GeneralSecurityException
            java.lang.String r11 = "ciphertext too short"
            r10.<init>(r11)
            throw r10
    }

    public final void c(byte[] r5, int r6, int r7, byte[] r8, int r9, byte[] r10, boolean r11) throws java.security.GeneralSecurityException {
            r4 = this;
            jg.a$a r0 = p208jg.a.f61199d
            java.lang.Object r0 = r0.get()
            javax.crypto.Cipher r0 = (javax.crypto.Cipher) r0
            int r1 = r4.f61202c
            byte[] r1 = new byte[r1]
            r2 = 0
            int r3 = r4.f61201b
            java.lang.System.arraycopy(r10, r2, r1, r2, r3)
            javax.crypto.spec.IvParameterSpec r10 = new javax.crypto.spec.IvParameterSpec
            r10.<init>(r1)
            javax.crypto.spec.SecretKeySpec r4 = r4.f61200a
            if (r11 == 0) goto L21
            r11 = 1
            r0.init(r11, r4, r10)
        L1f:
            r4 = r0
            goto L26
        L21:
            r11 = 2
            r0.init(r11, r4, r10)
            goto L1f
        L26:
            int r4 = r4.doFinal(r5, r6, r7, r8, r9)
            if (r4 != r7) goto L2d
            return
        L2d:
            java.security.GeneralSecurityException r4 = new java.security.GeneralSecurityException
            java.lang.String r5 = "stored output's length does not match input's length"
            r4.<init>(r5)
            throw r4
    }
}
