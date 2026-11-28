package p645fg;

import bg.InterfaceC10022a;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import java.security.ProviderException;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import p000A.C0001b;

/* JADX INFO: renamed from: fg.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18466b implements InterfaceC10022a {

    /* JADX INFO: renamed from: a */
    public final SecretKey f59699a;

    public C18466b(String str, KeyStore keyStore) throws GeneralSecurityException {
        SecretKey secretKey = (SecretKey) keyStore.getKey(str, null);
        this.f59699a = secretKey;
        if (secretKey == null) {
            throw new InvalidKeyException(C0001b.m5e("Keystore cannot load the key with ID: ", str));
        }
    }

    @Override // bg.InterfaceC10022a
    /* JADX INFO: renamed from: a */
    public final byte[] mo14261a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        try {
            return m24615d(bArr, bArr2);
        } catch (GeneralSecurityException | ProviderException unused) {
            try {
                Thread.sleep((int) (Math.random() * 100.0d));
            } catch (InterruptedException unused2) {
            }
            return m24615d(bArr, bArr2);
        }
    }

    @Override // bg.InterfaceC10022a
    /* JADX INFO: renamed from: b */
    public final byte[] mo14262b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        try {
            return m24614c(bArr, bArr2);
        } catch (GeneralSecurityException | ProviderException unused) {
            try {
                Thread.sleep((int) (Math.random() * 100.0d));
            } catch (InterruptedException unused2) {
            }
            return m24614c(bArr, bArr2);
        }
    }

    /* JADX INFO: renamed from: c */
    public final byte[] m24614c(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length < 28) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        GCMParameterSpec gCMParameterSpec = new GCMParameterSpec(128, bArr, 0, 12);
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(2, this.f59699a, gCMParameterSpec);
        cipher.updateAAD(bArr2);
        return cipher.doFinal(bArr, 12, bArr.length - 12);
    }

    /* JADX INFO: renamed from: d */
    public final byte[] m24615d(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length > 2147483619) {
            throw new GeneralSecurityException("plaintext too long");
        }
        byte[] bArr3 = new byte[bArr.length + 28];
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(1, this.f59699a);
        cipher.updateAAD(bArr2);
        cipher.doFinal(bArr, 0, bArr.length, bArr3, 12);
        System.arraycopy(cipher.getIV(), 0, bArr3, 0, 12);
        return bArr3;
    }
}
