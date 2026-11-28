package p645fg;

import android.security.keystore.KeyGenParameterSpec;
import bg.InterfaceC10030i;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.util.Arrays;
import java.util.Locale;
import javax.crypto.KeyGenerator;
import p118F9.C1364j;
import p717jg.C19559r;
import p717jg.C19560s;

/* JADX INFO: renamed from: fg.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18467c implements InterfaceC10030i {

    /* JADX INFO: renamed from: a */
    public KeyStore f59700a;

    public C18467c() throws GeneralSecurityException {
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            this.f59700a = keyStore;
        } catch (IOException | GeneralSecurityException e10) {
            throw new IllegalStateException(e10);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m24616c(String str) throws GeneralSecurityException {
        if (new C18467c().m24617d(str)) {
            throw new IllegalArgumentException(C1364j.m2297c("cannot generate a new key ", str, " because it already exists; please delete it with deleteKey() and try again"));
        }
        String strM25941b = C19560s.m25941b(str);
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
        keyGenerator.init(new KeyGenParameterSpec.Builder(strM25941b, 3).setKeySize(256).setBlockModes("GCM").setEncryptionPaddings("NoPadding").build());
        keyGenerator.generateKey();
    }

    @Override // bg.InterfaceC10030i
    /* JADX INFO: renamed from: a */
    public final synchronized boolean mo14283a(String str) {
        return str.toLowerCase(Locale.US).startsWith("android-keystore://");
    }

    @Override // bg.InterfaceC10030i
    /* JADX INFO: renamed from: b */
    public final synchronized C18466b mo14284b(String str) throws GeneralSecurityException {
        C18466b c18466b;
        c18466b = new C18466b(C19560s.m25941b(str), this.f59700a);
        byte[] bArrM25939a = C19559r.m25939a(10);
        byte[] bArr = new byte[0];
        if (!Arrays.equals(bArrM25939a, c18466b.mo14262b(c18466b.mo14261a(bArrM25939a, bArr), bArr))) {
            throw new KeyStoreException("cannot use Android Keystore: encryption/decryption of non-empty message and empty aad returns an incorrect result");
        }
        return c18466b;
    }

    /* JADX INFO: renamed from: d */
    public final synchronized boolean m24617d(String str) throws GeneralSecurityException {
        String strM25941b;
        strM25941b = C19560s.m25941b(str);
        try {
        } catch (NullPointerException unused) {
            try {
                Thread.sleep(20L);
                KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                this.f59700a = keyStore;
                keyStore.load(null);
            } catch (IOException e10) {
                throw new GeneralSecurityException(e10);
            } catch (InterruptedException unused2) {
            }
            return this.f59700a.containsAlias(strM25941b);
        }
        return this.f59700a.containsAlias(strM25941b);
    }
}
