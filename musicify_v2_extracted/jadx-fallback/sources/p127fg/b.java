package p127fg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements p040bg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final javax.crypto.SecretKey f58151a;

    public b(java.lang.String r2, java.security.KeyStore r3) throws java.security.GeneralSecurityException {
            r1 = this;
            r1.<init>()
            r0 = 0
            java.security.Key r3 = r3.getKey(r2, r0)
            javax.crypto.SecretKey r3 = (javax.crypto.SecretKey) r3
            r1.f58151a = r3
            if (r3 == 0) goto Lf
            return
        Lf:
            java.security.InvalidKeyException r1 = new java.security.InvalidKeyException
            java.lang.String r3 = "Keystore cannot load the key with ID: "
            java.lang.String r2 = A.b.e(r3, r2)
            r1.<init>(r2)
            throw r1
    }

    @Override // p040bg.a
    public final byte[] a(byte[] r5, byte[] r6) throws java.security.GeneralSecurityException {
            r4 = this;
            byte[] r4 = r4.d(r5, r6)     // Catch: java.lang.Throwable -> L5
            return r4
        L5:
            double r0 = java.lang.Math.random()
            r2 = 4636737291354636288(0x4059000000000000, double:100.0)
            double r0 = r0 * r2
            int r0 = (int) r0
            long r0 = (long) r0
            java.lang.Thread.sleep(r0)     // Catch: java.lang.InterruptedException -> L11
        L11:
            byte[] r4 = r4.d(r5, r6)
            return r4
    }

    @Override // p040bg.a
    public final byte[] b(byte[] r5, byte[] r6) throws java.security.GeneralSecurityException {
            r4 = this;
            byte[] r4 = r4.c(r5, r6)     // Catch: java.lang.Throwable -> L5
            return r4
        L5:
            double r0 = java.lang.Math.random()
            r2 = 4636737291354636288(0x4059000000000000, double:100.0)
            double r0 = r0 * r2
            int r0 = (int) r0
            long r0 = (long) r0
            java.lang.Thread.sleep(r0)     // Catch: java.lang.InterruptedException -> L11
        L11:
            byte[] r4 = r4.c(r5, r6)
            return r4
    }

    public final byte[] c(byte[] r5, byte[] r6) throws java.security.GeneralSecurityException {
            r4 = this;
            int r0 = r5.length
            r1 = 28
            if (r0 < r1) goto L25
            javax.crypto.spec.GCMParameterSpec r0 = new javax.crypto.spec.GCMParameterSpec
            r1 = 128(0x80, float:1.8E-43)
            r2 = 0
            r3 = 12
            r0.<init>(r1, r5, r2, r3)
            java.lang.String r1 = "AES/GCM/NoPadding"
            javax.crypto.Cipher r1 = javax.crypto.Cipher.getInstance(r1)
            r2 = 2
            javax.crypto.SecretKey r4 = r4.f58151a
            r1.init(r2, r4, r0)
            r1.updateAAD(r6)
            int r4 = r5.length
            int r4 = r4 - r3
            byte[] r4 = r1.doFinal(r5, r3, r4)
            return r4
        L25:
            java.security.GeneralSecurityException r4 = new java.security.GeneralSecurityException
            java.lang.String r5 = "ciphertext too short"
            r4.<init>(r5)
            throw r4
    }

    public final byte[] d(byte[] r8, byte[] r9) throws java.security.GeneralSecurityException {
            r7 = this;
            int r0 = r8.length
            r1 = 2147483619(0x7fffffe3, float:NaN)
            if (r0 > r1) goto L2d
            int r0 = r8.length
            int r0 = r0 + 28
            byte[] r5 = new byte[r0]
            java.lang.String r0 = "AES/GCM/NoPadding"
            javax.crypto.Cipher r1 = javax.crypto.Cipher.getInstance(r0)
            r0 = 1
            javax.crypto.SecretKey r7 = r7.f58151a
            r1.init(r0, r7)
            r1.updateAAD(r9)
            int r4 = r8.length
            r6 = 12
            r3 = 0
            r2 = r8
            r1.doFinal(r2, r3, r4, r5, r6)
            byte[] r7 = r1.getIV()
            r8 = 12
            r9 = 0
            java.lang.System.arraycopy(r7, r9, r5, r9, r8)
            return r5
        L2d:
            java.security.GeneralSecurityException r7 = new java.security.GeneralSecurityException
            java.lang.String r8 = "plaintext too long"
            r7.<init>(r8)
            throw r7
    }
}
