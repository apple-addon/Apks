package p208jg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements p040bg.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final jg.c.a f61209b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final javax.crypto.spec.SecretKeySpec f61210a;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends java.lang.ThreadLocal<javax.crypto.Cipher> {
        @Override // java.lang.ThreadLocal
        public final javax.crypto.Cipher initialValue() {
                r1 = this;
                jg.l<jg.m$a, javax.crypto.Cipher> r1 = p208jg.l.f61229e     // Catch: java.security.GeneralSecurityException -> Lb
                java.lang.String r0 = "AES/GCM/NoPadding"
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
            jg.c$a r0 = new jg.c$a
            r0.<init>()
            p208jg.c.f61209b = r0
            return
    }

    public c(byte[] r3) throws java.security.GeneralSecurityException {
            r2 = this;
            r2.<init>()
            int r0 = r3.length
            p208jg.s.a(r0)
            javax.crypto.spec.SecretKeySpec r0 = new javax.crypto.spec.SecretKeySpec
            java.lang.String r1 = "AES"
            r0.<init>(r3, r1)
            r2.f61210a = r0
            return
    }

    public static java.security.spec.AlgorithmParameterSpec c(int r3, byte[] r4) throws java.security.GeneralSecurityException {
            boolean r0 = p133g1.c.k()
            r1 = 0
            if (r0 == 0) goto L24
            java.lang.String r0 = "android.os.Build$VERSION"
            java.lang.Class r0 = java.lang.Class.forName(r0)     // Catch: java.lang.Throwable -> L19
            java.lang.String r2 = "SDK_INT"
            java.lang.reflect.Field r0 = r0.getDeclaredField(r2)     // Catch: java.lang.Throwable -> L19
            r2 = 0
            int r0 = r0.getInt(r2)     // Catch: java.lang.Throwable -> L19
            goto L1a
        L19:
            r0 = -1
        L1a:
            r2 = 19
            if (r0 > r2) goto L24
            javax.crypto.spec.IvParameterSpec r0 = new javax.crypto.spec.IvParameterSpec
            r0.<init>(r4, r1, r3)
            return r0
        L24:
            javax.crypto.spec.GCMParameterSpec r0 = new javax.crypto.spec.GCMParameterSpec
            r2 = 128(0x80, float:1.8E-43)
            r0.<init>(r2, r4, r1, r3)
            return r0
    }

    @Override // p040bg.a
    public final byte[] a(byte[] r8, byte[] r9) throws java.security.GeneralSecurityException {
            r7 = this;
            int r0 = r8.length
            r1 = 2147483619(0x7fffffe3, float:NaN)
            if (r0 > r1) goto L5c
            int r0 = r8.length
            int r0 = r0 + 28
            byte[] r5 = new byte[r0]
            r0 = 12
            byte[] r1 = p208jg.r.a(r0)
            r2 = 0
            java.lang.System.arraycopy(r1, r2, r5, r2, r0)
            int r0 = r1.length
            java.security.spec.AlgorithmParameterSpec r0 = c(r0, r1)
            jg.c$a r1 = p208jg.c.f61209b
            java.lang.Object r2 = r1.get()
            javax.crypto.Cipher r2 = (javax.crypto.Cipher) r2
            javax.crypto.spec.SecretKeySpec r7 = r7.f61210a
            r3 = 1
            r2.init(r3, r7, r0)
            if (r9 == 0) goto L36
            int r7 = r9.length
            if (r7 == 0) goto L36
            java.lang.Object r7 = r1.get()
            javax.crypto.Cipher r7 = (javax.crypto.Cipher) r7
            r7.updateAAD(r9)
        L36:
            java.lang.Object r7 = r1.get()
            r1 = r7
            javax.crypto.Cipher r1 = (javax.crypto.Cipher) r1
            int r4 = r8.length
            r6 = 12
            r3 = 0
            r2 = r8
            int r7 = r1.doFinal(r2, r3, r4, r5, r6)
            int r8 = r2.length
            int r8 = r8 + 16
            if (r7 != r8) goto L4c
            return r5
        L4c:
            int r8 = r2.length
            int r7 = r7 - r8
            java.security.GeneralSecurityException r8 = new java.security.GeneralSecurityException
            java.lang.String r9 = "encryption failed; GCM tag must be 16 bytes, but got only "
            java.lang.String r0 = " bytes"
            java.lang.String r7 = J3.C1358q.d(r7, r9, r0)
            r8.<init>(r7)
            throw r8
        L5c:
            java.security.GeneralSecurityException r7 = new java.security.GeneralSecurityException
            java.lang.String r8 = "plaintext too long"
            r7.<init>(r8)
            throw r7
    }

    @Override // p040bg.a
    public final byte[] b(byte[] r6, byte[] r7) throws java.security.GeneralSecurityException {
            r5 = this;
            int r0 = r6.length
            r1 = 28
            if (r0 < r1) goto L34
            r0 = 12
            java.security.spec.AlgorithmParameterSpec r1 = c(r0, r6)
            jg.c$a r2 = p208jg.c.f61209b
            java.lang.Object r3 = r2.get()
            javax.crypto.Cipher r3 = (javax.crypto.Cipher) r3
            javax.crypto.spec.SecretKeySpec r5 = r5.f61210a
            r4 = 2
            r3.init(r4, r5, r1)
            if (r7 == 0) goto L27
            int r5 = r7.length
            if (r5 == 0) goto L27
            java.lang.Object r5 = r2.get()
            javax.crypto.Cipher r5 = (javax.crypto.Cipher) r5
            r5.updateAAD(r7)
        L27:
            java.lang.Object r5 = r2.get()
            javax.crypto.Cipher r5 = (javax.crypto.Cipher) r5
            int r7 = r6.length
            int r7 = r7 - r0
            byte[] r5 = r5.doFinal(r6, r0, r7)
            return r5
        L34:
            java.security.GeneralSecurityException r5 = new java.security.GeneralSecurityException
            java.lang.String r6 = "ciphertext too short"
            r5.<init>(r6)
            throw r5
    }
}
