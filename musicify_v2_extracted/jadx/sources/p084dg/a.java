package p084dg;

import J3.C1358q;
import java.security.GeneralSecurityException;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import p133g1.c;
import p208jg.l;
import p208jg.r;
import p208jg.s;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements p040bg.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0662a f56883b = new C0662a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SecretKeySpec f56884a;

    /* JADX INFO: renamed from: dg.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0662a extends ThreadLocal<Cipher> {
        @Override // java.lang.ThreadLocal
        public final Cipher initialValue() {
            try {
                return l.f61229e.a("AES/GCM-SIV/NoPadding");
            } catch (GeneralSecurityException e10) {
                throw new IllegalStateException(e10);
            }
        }
    }

    public a(byte[] bArr) throws GeneralSecurityException {
        s.a(bArr.length);
        this.f56884a = new SecretKeySpec(bArr, "AES");
    }

    public static AlgorithmParameterSpec c(int i10, byte[] bArr) throws GeneralSecurityException {
        try {
            Class.forName("javax.crypto.spec.GCMParameterSpec");
            return new GCMParameterSpec(128, bArr, 0, i10);
        } catch (ClassNotFoundException unused) {
            if (c.k()) {
                return new IvParameterSpec(bArr, 0, i10);
            }
            throw new GeneralSecurityException("cannot use AES-GCM: javax.crypto.spec.GCMParameterSpec not found");
        }
    }

    @Override // p040bg.a
    public final byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length > 2147483619) {
            throw new GeneralSecurityException("plaintext too long");
        }
        byte[] bArr3 = new byte[bArr.length + 28];
        byte[] bArrA = r.a(12);
        System.arraycopy(bArrA, 0, bArr3, 0, 12);
        AlgorithmParameterSpec algorithmParameterSpecC = c(bArrA.length, bArrA);
        C0662a c0662a = f56883b;
        c0662a.get().init(1, this.f56884a, algorithmParameterSpecC);
        if (bArr2 != null && bArr2.length != 0) {
            c0662a.get().updateAAD(bArr2);
        }
        int iDoFinal = c0662a.get().doFinal(bArr, 0, bArr.length, bArr3, 12);
        if (iDoFinal == bArr.length + 16) {
            return bArr3;
        }
        throw new GeneralSecurityException(C1358q.d(iDoFinal - bArr.length, "encryption failed; GCM tag must be 16 bytes, but got only ", " bytes"));
    }

    @Override // p040bg.a
    public final byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length < 28) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        AlgorithmParameterSpec algorithmParameterSpecC = c(12, bArr);
        C0662a c0662a = f56883b;
        c0662a.get().init(2, this.f56884a, algorithmParameterSpecC);
        if (bArr2 != null && bArr2.length != 0) {
            c0662a.get().updateAAD(bArr2);
        }
        return c0662a.get().doFinal(bArr, 12, bArr.length - 12);
    }
}
