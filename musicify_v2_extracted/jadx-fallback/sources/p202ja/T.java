package p202ja;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class T {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p202ja.T f60556a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.lang.String f60557b = null;

    static {
            ja.T r0 = new ja.T
            r0.<init>()
            p202ja.T.f60556a = r0
            java.lang.Class<ja.T> r0 = p202ja.T.class
            java.lang.String r0 = r0.getSimpleName()
            p202ja.T.f60557b = r0
            return
    }

    public T() {
            r0 = this;
            r0.<init>()
            return
    }

    public static O2.e.a a(java.lang.String r1) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r1)
            java.lang.String r1 = "__cipher"
            r0.append(r1)
            java.lang.String r1 = r0.toString()
            O2.e$a r1 = O2.h.d(r1)
            return r1
    }

    public static K2.InterfaceC1581i b() {
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            N2.c r1 = p202ja.C0.f60407e
            vi.l<java.lang.Object>[] r2 = p202ja.C0.f60403a
            r3 = 3
            r2 = r2[r3]
            java.lang.Object r0 = r1.a(r0, r2)
            K2.i r0 = (K2.InterfaceC1581i) r0
            return r0
    }

    public static O2.e.a d(java.lang.String r1) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r1)
            java.lang.String r1 = "__iv"
            r0.append(r1)
            java.lang.String r1 = r0.toString()
            O2.e$a r1 = O2.h.d(r1)
            return r1
    }

    public static final void f(java.lang.String r4, java.lang.String r5) {
            java.lang.String r0 = "key_api_token_"
            java.lang.String r4 = r0.concat(r4)
            ja.T r0 = p202ja.T.f60556a
            r0.getClass()
            java.lang.String r0 = "TAG"
            java.lang.String r1 = p202ja.T.f60557b
            kotlin.jvm.internal.l.f(r1, r0)
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            ja.N r2 = new ja.N
            r3 = 0
            r2.<init>(r4, r5, r3)
            com.apple.android.music.utils.H.a(r1, r0, r2)
            return
    }

    public final synchronized javax.crypto.SecretKey c() {
            r4 = this;
            monitor-enter(r4)
            java.lang.String r0 = "AndroidKeyStore"
            java.security.KeyStore r0 = java.security.KeyStore.getInstance(r0)     // Catch: java.lang.Throwable -> L20
            r1 = 0
            r0.load(r1)     // Catch: java.lang.Throwable -> L20
            java.lang.String r2 = "music_token_store_key"
            java.security.KeyStore$Entry r0 = r0.getEntry(r2, r1)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L22
            java.security.KeyStore$SecretKeyEntry r0 = (java.security.KeyStore.SecretKeyEntry) r0     // Catch: java.lang.Throwable -> L20
            javax.crypto.SecretKey r0 = r0.getSecretKey()     // Catch: java.lang.Throwable -> L20
            java.lang.String r1 = "getSecretKey(...)"
            kotlin.jvm.internal.l.f(r0, r1)     // Catch: java.lang.Throwable -> L20
            monitor-exit(r4)
            return r0
        L20:
            r0 = move-exception
            goto L5e
        L22:
            java.lang.String r0 = "AES"
            java.lang.String r1 = "AndroidKeyStore"
            javax.crypto.KeyGenerator r0 = javax.crypto.KeyGenerator.getInstance(r0, r1)     // Catch: java.lang.Throwable -> L20
            android.security.keystore.KeyGenParameterSpec$Builder r1 = new android.security.keystore.KeyGenParameterSpec$Builder     // Catch: java.lang.Throwable -> L20
            java.lang.String r2 = "music_token_store_key"
            r3 = 3
            r1.<init>(r2, r3)     // Catch: java.lang.Throwable -> L20
            java.lang.String r2 = "GCM"
            java.lang.String[] r2 = new java.lang.String[]{r2}     // Catch: java.lang.Throwable -> L20
            android.security.keystore.KeyGenParameterSpec$Builder r1 = r1.setBlockModes(r2)     // Catch: java.lang.Throwable -> L20
            java.lang.String r2 = "NoPadding"
            java.lang.String[] r2 = new java.lang.String[]{r2}     // Catch: java.lang.Throwable -> L20
            android.security.keystore.KeyGenParameterSpec$Builder r1 = r1.setEncryptionPaddings(r2)     // Catch: java.lang.Throwable -> L20
            r2 = 256(0x100, float:3.59E-43)
            android.security.keystore.KeyGenParameterSpec$Builder r1 = r1.setKeySize(r2)     // Catch: java.lang.Throwable -> L20
            android.security.keystore.KeyGenParameterSpec r1 = r1.build()     // Catch: java.lang.Throwable -> L20
            r0.init(r1)     // Catch: java.lang.Throwable -> L20
            javax.crypto.SecretKey r0 = r0.generateKey()     // Catch: java.lang.Throwable -> L20
            java.lang.String r1 = "generateKey(...)"
            kotlin.jvm.internal.l.f(r0, r1)     // Catch: java.lang.Throwable -> L20
            monitor-exit(r4)
            return r0
        L5e:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L20
            throw r0
    }

    public final java.lang.Object e(java.lang.String r9, p150gi.c r10) {
            r8 = this;
            java.lang.String r0 = "decode(...)"
            boolean r1 = r10 instanceof p202ja.L
            if (r1 == 0) goto L15
            r1 = r10
            ja.L r1 = (p202ja.L) r1
            int r2 = r1.f60506e
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.f60506e = r2
            goto L1a
        L15:
            ja.L r1 = new ja.L
            r1.<init>(r8, r10)
        L1a:
            java.lang.Object r10 = r1.f60504c
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            int r3 = r1.f60506e
            r4 = 1
            r5 = 2
            r6 = 0
            if (r3 == 0) goto L3e
            if (r3 == r4) goto L36
            if (r3 != r5) goto L2e
            p020ai.r.b(r10)     // Catch: java.lang.Exception -> Lbf
            goto Lbf
        L2e:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L36:
            java.lang.String r9 = r1.f60503b
            ja.T r8 = r1.f60502a
            p020ai.r.b(r10)     // Catch: java.lang.Exception -> Lbf
            goto L56
        L3e:
            p020ai.r.b(r10)
            K2.i r10 = b()     // Catch: java.lang.Exception -> Lbf
            Qj.g r10 = r10.getData()     // Catch: java.lang.Exception -> Lbf
            r1.f60502a = r8     // Catch: java.lang.Exception -> Lbf
            r1.f60503b = r9     // Catch: java.lang.Exception -> Lbf
            r1.f60506e = r4     // Catch: java.lang.Exception -> Lbf
            java.lang.Object r10 = com.apple.android.music.library3.Q0.v(r10, r1)     // Catch: java.lang.Exception -> Lbf
            if (r10 != r2) goto L56
            goto Lbe
        L56:
            O2.e r10 = (O2.e) r10     // Catch: java.lang.Exception -> Lbf
            r8.getClass()
            O2.e$a r3 = a(r9)
            java.lang.Object r3 = r10.c(r3)
            java.lang.String r3 = (java.lang.String) r3
            if (r3 != 0) goto L68
            goto Lbf
        L68:
            O2.e$a r4 = d(r9)
            java.lang.Object r10 = r10.c(r4)
            java.lang.String r10 = (java.lang.String) r10
            if (r10 != 0) goto L75
            goto Lbf
        L75:
            r4 = 0
            byte[] r3 = android.util.Base64.decode(r3, r4)     // Catch: java.lang.Exception -> La9
            kotlin.jvm.internal.l.f(r3, r0)     // Catch: java.lang.Exception -> La9
            byte[] r10 = android.util.Base64.decode(r10, r4)     // Catch: java.lang.Exception -> La9
            kotlin.jvm.internal.l.f(r10, r0)     // Catch: java.lang.Exception -> La9
            java.lang.String r0 = "AES/GCM/NoPadding"
            javax.crypto.Cipher r0 = javax.crypto.Cipher.getInstance(r0)     // Catch: java.lang.Exception -> La9
            javax.crypto.SecretKey r8 = r8.c()     // Catch: java.lang.Exception -> La9
            javax.crypto.spec.GCMParameterSpec r4 = new javax.crypto.spec.GCMParameterSpec     // Catch: java.lang.Exception -> La9
            r7 = 128(0x80, float:1.8E-43)
            r4.<init>(r7, r10)     // Catch: java.lang.Exception -> La9
            r0.init(r5, r8, r4)     // Catch: java.lang.Exception -> La9
            byte[] r8 = r0.doFinal(r3)     // Catch: java.lang.Exception -> La9
            java.lang.String r10 = "doFinal(...)"
            kotlin.jvm.internal.l.f(r8, r10)     // Catch: java.lang.Exception -> La9
            java.lang.String r10 = new java.lang.String     // Catch: java.lang.Exception -> La9
            java.nio.charset.Charset r0 = Gj.C1150b.f5517b     // Catch: java.lang.Exception -> La9
            r10.<init>(r8, r0)     // Catch: java.lang.Exception -> La9
            return r10
        La9:
            K2.i r8 = b()     // Catch: java.lang.Exception -> Lbf
            ja.M r10 = new ja.M     // Catch: java.lang.Exception -> Lbf
            r10.<init>(r9, r6)     // Catch: java.lang.Exception -> Lbf
            r1.f60502a = r6     // Catch: java.lang.Exception -> Lbf
            r1.f60503b = r6     // Catch: java.lang.Exception -> Lbf
            r1.f60506e = r5     // Catch: java.lang.Exception -> Lbf
            java.lang.Object r8 = O2.j.f(r8, r10, r1)     // Catch: java.lang.Exception -> Lbf
            if (r8 != r2) goto Lbf
        Lbe:
            return r2
        Lbf:
            return r6
    }

    public final java.lang.Object g(java.lang.String r6, java.lang.String r7, p150gi.c r8) {
            r5 = this;
            boolean r0 = r8 instanceof p202ja.P
            if (r0 == 0) goto L13
            r0 = r8
            ja.P r0 = (p202ja.P) r0
            int r1 = r0.f60545c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f60545c = r1
            goto L18
        L13:
            ja.P r0 = new ja.P
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.f60543a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f60545c
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L36
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            p020ai.r.b(r8)     // Catch: java.lang.Exception -> L94
            goto L94
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            p020ai.r.b(r8)     // Catch: java.lang.Exception -> L4e
            goto L4e
        L36:
            p020ai.r.b(r8)
            r8 = 0
            if (r7 != 0) goto L51
            K2.i r5 = b()     // Catch: java.lang.Exception -> L4e
            ja.Q r7 = new ja.Q     // Catch: java.lang.Exception -> L4e
            r7.<init>(r6, r8)     // Catch: java.lang.Exception -> L4e
            r0.f60545c = r4     // Catch: java.lang.Exception -> L4e
            java.lang.Object r5 = O2.j.f(r5, r7, r0)     // Catch: java.lang.Exception -> L4e
            if (r5 != r1) goto L4e
            goto L93
        L4e:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L51:
            java.lang.String r2 = "AES/GCM/NoPadding"
            javax.crypto.Cipher r2 = javax.crypto.Cipher.getInstance(r2)     // Catch: java.lang.Exception -> L97
            javax.crypto.SecretKey r5 = r5.c()     // Catch: java.lang.Exception -> L97
            r2.init(r4, r5)     // Catch: java.lang.Exception -> L97
            java.nio.charset.Charset r5 = Gj.C1150b.f5517b     // Catch: java.lang.Exception -> L97
            byte[] r5 = r7.getBytes(r5)     // Catch: java.lang.Exception -> L97
            java.lang.String r7 = "getBytes(...)"
            kotlin.jvm.internal.l.f(r5, r7)     // Catch: java.lang.Exception -> L97
            byte[] r5 = r2.doFinal(r5)     // Catch: java.lang.Exception -> L97
            byte[] r7 = r2.getIV()     // Catch: java.lang.Exception -> L97
            kotlin.Pair r2 = new kotlin.Pair     // Catch: java.lang.Exception -> L97
            r2.<init>(r5, r7)     // Catch: java.lang.Exception -> L97
            java.lang.Object r5 = r2.getFirst()     // Catch: java.lang.Exception -> L97
            byte[] r5 = (byte[]) r5     // Catch: java.lang.Exception -> L97
            java.lang.Object r7 = r2.getSecond()     // Catch: java.lang.Exception -> L97
            byte[] r7 = (byte[]) r7     // Catch: java.lang.Exception -> L97
            K2.i r2 = b()     // Catch: java.lang.Exception -> L94
            ja.S r4 = new ja.S     // Catch: java.lang.Exception -> L94
            r4.<init>(r6, r5, r7, r8)     // Catch: java.lang.Exception -> L94
            r0.f60545c = r3     // Catch: java.lang.Exception -> L94
            java.lang.Object r5 = O2.j.f(r2, r4, r0)     // Catch: java.lang.Exception -> L94
            if (r5 != r1) goto L94
        L93:
            return r1
        L94:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L97:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
