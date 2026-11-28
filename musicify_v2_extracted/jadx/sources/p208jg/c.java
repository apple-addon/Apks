package p208jg;

import J3.C1358q;
import java.security.GeneralSecurityException;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements p040bg.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f61209b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SecretKeySpec f61210a;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends ThreadLocal<Cipher> {
        @Override // java.lang.ThreadLocal
        public final Cipher initialValue() {
            try {
                return l.f61229e.a("AES/GCM/NoPadding");
            } catch (GeneralSecurityException e10) {
                throw new IllegalStateException(e10);
            }
        }
    }

    public c(byte[] bArr) throws GeneralSecurityException {
        s.a(bArr.length);
        this.f61210a = new SecretKeySpec(bArr, "AES");
    }

    public static AlgorithmParameterSpec c(int i10, byte[] bArr) throws GeneralSecurityException {
        int i11;
        if (p133g1.c.k()) {
            try {
                i11 = Class.forName("android.os.Build$VERSION").getDeclaredField("SDK_INT").getInt(null);
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException unused) {
                i11 = -1;
            }
            if (i11 <= 19) {
                return new IvParameterSpec(bArr, 0, i10);
            }
        }
        return new GCMParameterSpec(128, bArr, 0, i10);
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
        a aVar = f61209b;
        aVar.get().init(1, this.f61210a, algorithmParameterSpecC);
        if (bArr2 != null && bArr2.length != 0) {
            aVar.get().updateAAD(bArr2);
        }
        int iDoFinal = aVar.get().doFinal(bArr, 0, bArr.length, bArr3, 12);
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
        a aVar = f61209b;
        aVar.get().init(2, this.f61210a, algorithmParameterSpecC);
        if (bArr2 != null && bArr2.length != 0) {
            aVar.get().updateAAD(bArr2);
        }
        return aVar.get().doFinal(bArr, 12, bArr.length - 12);
    }
}
