package com.apple.android.music.storeapi.stores;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005H\u0016J\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\f\u001a\u00020\u0005H\u0016J\u0010\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0005H\u0016J\b\u0010\u0010\u001a\u00020\u000bH\u0016R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/apple/android/music/storeapi/stores/EncryptedKeyStore;", "Lcom/apple/android/music/storeapi/stores/interfaces/EncryptedKeyStoreInterface;", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "sharedPreferences", "Landroid/content/SharedPreferences;", "setKey", "", "key", "value", "getKey", "removeKey", "clear", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EncryptedKeyStore implements com.apple.android.music.storeapi.stores.interfaces.EncryptedKeyStoreInterface {
    private final java.lang.String TAG;
    private final android.content.SharedPreferences sharedPreferences;

    public EncryptedKeyStore() {
            r9 = this;
            r0 = 0
            r1 = 1
            r9.<init>()
            java.lang.String r2 = "EncryptedKeyStore"
            r9.TAG = r2
            android.security.keystore.KeyGenParameterSpec r2 = p275n5.b.f65733a
            int r3 = r2.getKeySize()
            r4 = 256(0x100, float:3.59E-43)
            if (r3 != r4) goto L184
            java.lang.String[] r3 = r2.getBlockModes()
            java.lang.String r4 = "GCM"
            java.lang.String[] r4 = new java.lang.String[]{r4}
            boolean r3 = java.util.Arrays.equals(r3, r4)
            if (r3 == 0) goto L168
            int r3 = r2.getPurposes()
            r4 = 3
            if (r3 != r4) goto L150
            java.lang.String[] r3 = r2.getEncryptionPaddings()
            java.lang.String r4 = "NoPadding"
            java.lang.String[] r4 = new java.lang.String[]{r4}
            boolean r3 = java.util.Arrays.equals(r3, r4)
            if (r3 == 0) goto L134
            boolean r3 = r2.isUserAuthenticationRequired()
            if (r3 == 0) goto L4f
            int r3 = r2.getUserAuthenticationValidityDurationSeconds()
            if (r3 < r1) goto L47
            goto L4f
        L47:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "per-operation authentication is not supported (UserAuthenticationValidityDurationSeconds must be >0)"
            r9.<init>(r0)
            throw r9
        L4f:
            java.lang.String r3 = r2.getKeystoreAlias()
            java.lang.String r4 = "AndroidKeyStore"
            java.security.KeyStore r5 = java.security.KeyStore.getInstance(r4)
            r6 = 0
            r5.load(r6)
            boolean r3 = r5.containsAlias(r3)
            if (r3 != 0) goto L6f
            java.lang.String r3 = "AES"
            javax.crypto.KeyGenerator r3 = javax.crypto.KeyGenerator.getInstance(r3, r4)
            r3.init(r2)
            r3.generateKey()
        L6f:
            java.lang.String r2 = r2.getKeystoreAlias()
            java.lang.String r3 = "getOrCreate(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            lb.a r3 = Oc.c.h()
            Ck.b0 r3 = r3.a()
            java.lang.Object r3 = r3.f2301a
            android.content.Context r3 = (android.content.Context) r3
            n5.a$d r4 = n5.a.d.AES256_SIV
            n5.a$e r5 = n5.a.e.AES256_GCM
            int r6 = p106eg.c.f57332a
            eg.b r6 = new eg.b
            eg.a r7 = new eg.a
            java.lang.Class<bg.c> r8 = p040bg.c.class
            r7.<init>(r8)
            bg.f$b[] r8 = new bg.f.b[r1]
            r8[r0] = r7
            java.lang.Class<ig.p> r7 = p187ig.p.class
            r6.<init>(r7, r8)
            p040bg.p.f(r6, r1)
            eg.d r1 = new eg.d
            r1.<init>()
            p040bg.p.g(r1)
            p062cg.a.a()
            fg.a$a r1 = new fg.a$a
            r1.<init>()
            bg.e r4 = r4.a()
            r1.f58149e = r4
            java.lang.String r4 = "__androidx_security_crypto_encrypted_prefs_key_keyset__"
            java.lang.String r6 = "storeapi_encrypted_keystore"
            r1.d(r3, r4)
            java.lang.String r4 = "android-keystore://"
            java.lang.String r7 = r4.concat(r2)
            java.lang.String r8 = "android-keystore://"
            boolean r8 = r7.startsWith(r8)
            if (r8 == 0) goto L12c
            r1.f58147c = r7
            fg.a r1 = r1.a()
            monitor-enter(r1)
            bg.h r7 = r1.f58144a     // Catch: java.lang.Throwable -> L129
            bg.g r7 = r7.a()     // Catch: java.lang.Throwable -> L129
            monitor-exit(r1)
            fg.a$a r1 = new fg.a$a
            r1.<init>()
            bg.e r5 = r5.a()
            r1.f58149e = r5
            java.lang.String r5 = "__androidx_security_crypto_encrypted_prefs_value_keyset__"
            r1.d(r3, r5)
            java.lang.String r2 = r4.concat(r2)
            java.lang.String r4 = "android-keystore://"
            boolean r4 = r2.startsWith(r4)
            if (r4 == 0) goto L121
            r1.f58147c = r2
            fg.a r1 = r1.a()
            monitor-enter(r1)
            bg.h r2 = r1.f58144a     // Catch: java.lang.Throwable -> L11e
            bg.g r2 = r2.a()     // Catch: java.lang.Throwable -> L11e
            monitor-exit(r1)
            java.lang.Class<bg.c> r1 = p040bg.c.class
            java.lang.Object r1 = r7.a(r1)
            bg.c r1 = (p040bg.c) r1
            java.lang.Class<bg.a> r4 = p040bg.a.class
            java.lang.Object r2 = r2.a(r4)
            bg.a r2 = (p040bg.a) r2
            n5.a r4 = new n5.a
            android.content.SharedPreferences r0 = r3.getSharedPreferences(r6, r0)
            r4.<init>(r0, r2, r1)
            r9.sharedPreferences = r4
            return
        L11e:
            r9 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L11e
            throw r9
        L121:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "key URI must start with android-keystore://"
            r9.<init>(r0)
            throw r9
        L129:
            r9 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L129
            throw r9
        L12c:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "key URI must start with android-keystore://"
            r9.<init>(r0)
            throw r9
        L134:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "invalid padding mode, want NoPadding got "
            r0.<init>(r1)
            java.lang.String[] r1 = r2.getEncryptionPaddings()
            java.lang.String r1 = java.util.Arrays.toString(r1)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r9.<init>(r0)
            throw r9
        L150:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "invalid purposes mode, want PURPOSE_ENCRYPT | PURPOSE_DECRYPT got "
            r0.<init>(r1)
            int r1 = r2.getPurposes()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r9.<init>(r0)
            throw r9
        L168:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "invalid block mode, want GCM got "
            r0.<init>(r1)
            java.lang.String[] r1 = r2.getBlockModes()
            java.lang.String r1 = java.util.Arrays.toString(r1)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r9.<init>(r0)
            throw r9
        L184:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "invalid key size, want 256 bits got "
            r0.<init>(r1)
            int r1 = r2.getKeySize()
            r0.append(r1)
            java.lang.String r1 = " bits"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r9.<init>(r0)
            throw r9
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.EncryptedKeyStoreInterface
    public void clear() {
            r0 = this;
            android.content.SharedPreferences r0 = r0.sharedPreferences
            android.content.SharedPreferences$Editor r0 = r0.edit()
            r0.clear()
            r0.apply()
            return
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.EncryptedKeyStoreInterface
    public java.lang.String getKey(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            android.content.SharedPreferences r1 = r1.sharedPreferences
            r0 = 0
            java.lang.String r1 = r1.getString(r2, r0)
            return r1
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.EncryptedKeyStoreInterface
    public void removeKey(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            android.content.SharedPreferences r1 = r1.sharedPreferences
            android.content.SharedPreferences$Editor r1 = r1.edit()
            r1.remove(r2)
            r1.apply()
            return
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.EncryptedKeyStoreInterface
    public void setKey(java.lang.String r2, java.lang.String r3) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r3, r0)
            android.content.SharedPreferences r1 = r1.sharedPreferences
            android.content.SharedPreferences$Editor r1 = r1.edit()
            r1.putString(r2, r3)
            r1.apply()
            return
    }
}
