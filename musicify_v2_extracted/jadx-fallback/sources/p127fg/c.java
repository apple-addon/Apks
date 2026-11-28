package p127fg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements p040bg.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.security.KeyStore f58152a;

    public c() throws java.security.GeneralSecurityException {
            r2 = this;
            java.lang.String r0 = "AndroidKeyStore"
            java.security.KeyStore r0 = java.security.KeyStore.getInstance(r0)     // Catch: java.lang.Throwable -> L10
            r1 = 0
            r0.load(r1)     // Catch: java.lang.Throwable -> L10
            r2.<init>()
            r2.f58152a = r0
            return
        L10:
            r2 = move-exception
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r2)
            throw r0
    }

    public static void c(java.lang.String r3) throws java.security.GeneralSecurityException {
            fg.c r0 = new fg.c
            r0.<init>()
            boolean r0 = r0.d(r3)
            if (r0 != 0) goto L42
            java.lang.String r3 = p208jg.s.b(r3)
            java.lang.String r0 = "AES"
            java.lang.String r1 = "AndroidKeyStore"
            javax.crypto.KeyGenerator r0 = javax.crypto.KeyGenerator.getInstance(r0, r1)
            android.security.keystore.KeyGenParameterSpec$Builder r1 = new android.security.keystore.KeyGenParameterSpec$Builder
            r2 = 3
            r1.<init>(r3, r2)
            r3 = 256(0x100, float:3.59E-43)
            android.security.keystore.KeyGenParameterSpec$Builder r3 = r1.setKeySize(r3)
            java.lang.String r1 = "GCM"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            android.security.keystore.KeyGenParameterSpec$Builder r3 = r3.setBlockModes(r1)
            java.lang.String r1 = "NoPadding"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            android.security.keystore.KeyGenParameterSpec$Builder r3 = r3.setEncryptionPaddings(r1)
            android.security.keystore.KeyGenParameterSpec r3 = r3.build()
            r0.init(r3)
            r0.generateKey()
            return
        L42:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "cannot generate a new key "
            java.lang.String r2 = " because it already exists; please delete it with deleteKey() and try again"
            java.lang.String r3 = F9.j.c(r1, r3, r2)
            r0.<init>(r3)
            throw r0
    }

    @Override // p040bg.i
    public final synchronized boolean a(java.lang.String r2) {
            r1 = this;
            monitor-enter(r1)
            java.util.Locale r0 = java.util.Locale.US     // Catch: java.lang.Throwable -> Lf
            java.lang.String r2 = r2.toLowerCase(r0)     // Catch: java.lang.Throwable -> Lf
            java.lang.String r0 = "android-keystore://"
            boolean r2 = r2.startsWith(r0)     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r1)
            return r2
        Lf:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lf
            throw r2
    }

    @Override // p040bg.i
    public final synchronized p127fg.b b(java.lang.String r4) throws java.security.GeneralSecurityException {
            r3 = this;
            monitor-enter(r3)
            fg.b r0 = new fg.b     // Catch: java.lang.Throwable -> L2d
            java.lang.String r4 = p208jg.s.b(r4)     // Catch: java.lang.Throwable -> L2d
            java.security.KeyStore r1 = r3.f58152a     // Catch: java.lang.Throwable -> L2d
            r0.<init>(r4, r1)     // Catch: java.lang.Throwable -> L2d
            r4 = 10
            byte[] r4 = p208jg.r.a(r4)     // Catch: java.lang.Throwable -> L2d
            r1 = 0
            byte[] r1 = new byte[r1]     // Catch: java.lang.Throwable -> L2d
            byte[] r2 = r0.a(r4, r1)     // Catch: java.lang.Throwable -> L2d
            byte[] r1 = r0.b(r2, r1)     // Catch: java.lang.Throwable -> L2d
            boolean r4 = java.util.Arrays.equals(r4, r1)     // Catch: java.lang.Throwable -> L2d
            if (r4 == 0) goto L25
            monitor-exit(r3)
            return r0
        L25:
            java.security.KeyStoreException r4 = new java.security.KeyStoreException     // Catch: java.lang.Throwable -> L2d
            java.lang.String r0 = "cannot use Android Keystore: encryption/decryption of non-empty message and empty aad returns an incorrect result"
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L2d
            throw r4     // Catch: java.lang.Throwable -> L2d
        L2d:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L2d
            throw r4
    }

    public final synchronized boolean d(java.lang.String r3) throws java.security.GeneralSecurityException {
            r2 = this;
            monitor-enter(r2)
            java.lang.String r3 = p208jg.s.b(r3)     // Catch: java.lang.Throwable -> Ld
            java.security.KeyStore r0 = r2.f58152a     // Catch: java.lang.Throwable -> Ld java.lang.NullPointerException -> Lf
            boolean r3 = r0.containsAlias(r3)     // Catch: java.lang.Throwable -> Ld java.lang.NullPointerException -> Lf
            monitor-exit(r2)
            return r3
        Ld:
            r3 = move-exception
            goto L31
        Lf:
            r0 = 20
            java.lang.Thread.sleep(r0)     // Catch: java.lang.Throwable -> Ld java.io.IOException -> L21 java.lang.InterruptedException -> L23
            java.lang.String r0 = "AndroidKeyStore"
            java.security.KeyStore r0 = java.security.KeyStore.getInstance(r0)     // Catch: java.lang.Throwable -> Ld java.io.IOException -> L21 java.lang.InterruptedException -> L23
            r2.f58152a = r0     // Catch: java.lang.Throwable -> Ld java.io.IOException -> L21 java.lang.InterruptedException -> L23
            r1 = 0
            r0.load(r1)     // Catch: java.lang.Throwable -> Ld java.io.IOException -> L21 java.lang.InterruptedException -> L23
            goto L23
        L21:
            r3 = move-exception
            goto L2b
        L23:
            java.security.KeyStore r0 = r2.f58152a     // Catch: java.lang.Throwable -> Ld
            boolean r3 = r0.containsAlias(r3)     // Catch: java.lang.Throwable -> Ld
            monitor-exit(r2)
            return r3
        L2b:
            java.security.GeneralSecurityException r0 = new java.security.GeneralSecurityException     // Catch: java.lang.Throwable -> Ld
            r0.<init>(r3)     // Catch: java.lang.Throwable -> Ld
            throw r0     // Catch: java.lang.Throwable -> Ld
        L31:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Ld
            throw r3
    }
}
