package com.apple.android.music.storeapi.stores;

import android.content.Context;
import android.content.SharedPreferences;
import android.security.keystore.KeyGenParameterSpec;
import bg.C10028g;
import bg.C10037p;
import bg.InterfaceC10022a;
import bg.InterfaceC10024c;
import cg.C10337a;
import com.apple.android.music.storeapi.stores.interfaces.EncryptedKeyStoreInterface;
import eg.C18300a;
import eg.C18301b;
import eg.C18302c;
import eg.C18303d;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.util.Arrays;
import javax.crypto.KeyGenerator;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p306Oc.C4446c;
import p645fg.C18465a;
import p696ig.C19202p;
import p774n5.C20751b;
import p774n5.SharedPreferencesC20750a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005H\u0016J\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\f\u001a\u00020\u0005H\u0016J\u0010\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0005H\u0016J\b\u0010\u0010\u001a\u00020\u000bH\u0016R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m26487d2 = {"Lcom/apple/android/music/storeapi/stores/EncryptedKeyStore;", "Lcom/apple/android/music/storeapi/stores/interfaces/EncryptedKeyStoreInterface;", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "sharedPreferences", "Landroid/content/SharedPreferences;", "setKey", "", "key", "value", "getKey", "removeKey", "clear", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class EncryptedKeyStore implements EncryptedKeyStoreInterface {
    private final String TAG = "EncryptedKeyStore";
    private final SharedPreferences sharedPreferences;

    public EncryptedKeyStore() throws GeneralSecurityException, IOException {
        C10028g c10028gM14280a;
        C10028g c10028gM14280a2;
        KeyGenParameterSpec keyGenParameterSpec = C20751b.f67389a;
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
        C19981l.m26524f(keystoreAlias2, "getOrCreate(...)");
        Context context = (Context) C4446c.m6770h().m26776a().f2300a;
        SharedPreferencesC20750a.d dVar = SharedPreferencesC20750a.d.AES256_SIV;
        SharedPreferencesC20750a.e eVar = SharedPreferencesC20750a.e.AES256_GCM;
        int i10 = C18302c.f58853a;
        C10037p.m14302f(new C18301b(C19202p.class, new C18300a(InterfaceC10024c.class)), true);
        C10037p.m14303g(new C18303d());
        C10337a.m14821a();
        C18465a.a aVar = new C18465a.a();
        aVar.f59697e = dVar.m27341a();
        aVar.m24613d(context, "__androidx_security_crypto_encrypted_prefs_key_keyset__");
        String strConcat = "android-keystore://".concat(keystoreAlias2);
        if (!strConcat.startsWith("android-keystore://")) {
            throw new IllegalArgumentException("key URI must start with android-keystore://");
        }
        aVar.f59695c = strConcat;
        C18465a c18465aM24610a = aVar.m24610a();
        synchronized (c18465aM24610a) {
            c10028gM14280a = c18465aM24610a.f59692a.m14280a();
        }
        C18465a.a aVar2 = new C18465a.a();
        aVar2.f59697e = eVar.m27342a();
        aVar2.m24613d(context, "__androidx_security_crypto_encrypted_prefs_value_keyset__");
        String strConcat2 = "android-keystore://".concat(keystoreAlias2);
        if (!strConcat2.startsWith("android-keystore://")) {
            throw new IllegalArgumentException("key URI must start with android-keystore://");
        }
        aVar2.f59695c = strConcat2;
        C18465a c18465aM24610a2 = aVar2.m24610a();
        synchronized (c18465aM24610a2) {
            c10028gM14280a2 = c18465aM24610a2.f59692a.m14280a();
        }
        this.sharedPreferences = new SharedPreferencesC20750a(context.getSharedPreferences("storeapi_encrypted_keystore", 0), (InterfaceC10022a) c10028gM14280a2.m14278a(InterfaceC10022a.class), (InterfaceC10024c) c10028gM14280a.m14278a(InterfaceC10024c.class));
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.EncryptedKeyStoreInterface
    public void clear() {
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        editorEdit.clear();
        editorEdit.apply();
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.EncryptedKeyStoreInterface
    public String getKey(String key) {
        C19981l.m26525g(key, "key");
        return this.sharedPreferences.getString(key, null);
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.EncryptedKeyStoreInterface
    public void removeKey(String key) {
        C19981l.m26525g(key, "key");
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        editorEdit.remove(key);
        editorEdit.apply();
    }

    @Override // com.apple.android.music.storeapi.stores.interfaces.EncryptedKeyStoreInterface
    public void setKey(String key, String value) {
        C19981l.m26525g(key, "key");
        C19981l.m26525g(value, "value");
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        editorEdit.putString(key, value);
        editorEdit.apply();
    }
}
