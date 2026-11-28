package com.apple.android.music.storeapi.stores;

import android.content.Context;
import android.content.SharedPreferences;
import android.security.keystore.KeyGenParameterSpec;
import com.apple.android.music.storeapi.stores.interfaces.EncryptedKeyStoreInterface;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.util.Arrays;
import javax.crypto.KeyGenerator;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p040bg.g;
import p040bg.p;
import p106eg.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005H\u0016J\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\f\u001a\u00020\u0005H\u0016J\u0010\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0005H\u0016J\b\u0010\u0010\u001a\u00020\u000bH\u0016R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/apple/android/music/storeapi/stores/EncryptedKeyStore;", "Lcom/apple/android/music/storeapi/stores/interfaces/EncryptedKeyStoreInterface;", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "sharedPreferences", "Landroid/content/SharedPreferences;", "setKey", "", "key", "value", "getKey", "removeKey", "clear", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EncryptedKeyStore implements EncryptedKeyStoreInterface {
    private final String TAG = "EncryptedKeyStore";
    private final SharedPreferences sharedPreferences;

    public EncryptedKeyStore() throws GeneralSecurityException, IOException {
        g gVarA;
        g gVarA2;
        KeyGenParameterSpec keyGenParameterSpec = p275n5.b.f65733a;
        if (keyGenParameterSpec.getKeySize() != 256) {
            throw new IllegalArgumentException("invalid key size, want 256 bits got " + keyGenParameterSpec.getKeySize() + " bits");
        }
        if (!Arrays.equals(keyGenParameterSpec.getBlockModes(), new String[]{"GCM"})) {
            throw new IllegalArgumentException("invalid block mode, want GCM got " + Arrays.toString(keyGenParameterSpec.getBlockModes()));
        }
        if (keyGenParameterSpec.getPurposes() != 3) {
            throw new IllegalArgumentException("invalid purposes mode, want PURPOSE_ENCRYPT | PURPOSE_DECRYPT got " + keyGenParameterSpec.getPurposes());
        }
        if (!Arrays.equals(keyGenParameterSpec.getEncryptionPaddings(), new String[]{"NoPadding"})) {
            throw new IllegalArgumentException("invalid padding mode, want NoPadding got " + Arrays.toString(keyGenParameterSpec.getEncryptionPaddings()));
        }
        if (keyGenParameterSpec.isUserAuthenticationRequired() && keyGenParameterSpec.getUserAuthenticationValidityDurationSeconds() < 1) {
            throw new IllegalArgumentException("per-operation authentication is not supported (UserAuthenticationValidityDurationSeconds must be >0)");
        }
        String keystoreAlias = keyGenParameterSpec.getKeystoreAlias();
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        if (!keyStore.containsAlias(keystoreAlias)) {
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
            keyGenerator.init(keyGenParameterSpec);
            keyGenerator.generateKey();
        }
        String keystoreAlias2 = keyGenParameterSpec.getKeystoreAlias();
        l.f(keystoreAlias2, "getOrCreate(...)");
        Context context = (Context) Oc.c.h().a().f2301a;
        n5.a.d dVar = n5.a.d.AES256_SIV;
        n5.a.e eVar = n5.a.e.AES256_GCM;
        int i10 = p106eg.c.f57332a;
        p.f(new p106eg.b(p187ig.p.class, new p106eg.a(p040bg.c.class)), true);
        p.g(new d());
        p062cg.a.a();
        p127fg.a.C0685a c0685a = new p127fg.a.C0685a();
        c0685a.f58149e = dVar.a();
        c0685a.d(context, "__androidx_security_crypto_encrypted_prefs_key_keyset__");
        String strConcat = "android-keystore://".concat(keystoreAlias2);
        if (!strConcat.startsWith("android-keystore://")) {
            throw new IllegalArgumentException("key URI must start with android-keystore://");
        }
        c0685a.f58147c = strConcat;
        p127fg.a aVarA = c0685a.a();
        synchronized (aVarA) {
            gVarA = aVarA.f58144a.a();
        }
        p127fg.a.C0685a c0685a2 = new p127fg.a.C0685a();
        c0685a2.f58149e = eVar.a();
        c0685a2.d(context, "__androidx_security_crypto_encrypted_prefs_value_keyset__");
        String strConcat2 = "android-keystore://".concat(keystoreAlias2);
        if (!strConcat2.startsWith("android-keystore://")) {
            throw new IllegalArgumentException("key URI must start with android-keystore://");
        }
        c0685a2.f58147c = strConcat2;
        p127fg.a aVarA2 = c0685a2.a();
        synchronized (aVarA2) {
            gVarA2 = aVarA2.f58144a.a();
        }
        this.sharedPreferences = new p275n5.a(context.getSharedPreferences("storeapi_encrypted_keystore", 0), (p040bg.a) gVarA2.a(p040bg.a.class), (p040bg.c) gVarA.a(p040bg.c.class));
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.EncryptedKeyStoreInterface
    public void clear() {
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        editorEdit.clear();
        editorEdit.apply();
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.EncryptedKeyStoreInterface
    public String getKey(String key) {
        l.g(key, "key");
        return this.sharedPreferences.getString(key, null);
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.EncryptedKeyStoreInterface
    public void removeKey(String key) {
        l.g(key, "key");
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        editorEdit.remove(key);
        editorEdit.apply();
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.EncryptedKeyStoreInterface
    public void setKey(String key, String value) {
        l.g(key, "key");
        l.g(value, "value");
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        editorEdit.putString(key, value);
        editorEdit.apply();
    }
}
