package p717jg;

import bg.InterfaceC10022a;
import java.security.GeneralSecurityException;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import p195J3.C2519q;
import p649g1.C18623c;

/* JADX INFO: renamed from: jg.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19544c implements InterfaceC10022a {

    /* JADX INFO: renamed from: b */
    public static final a f62798b = new a();

    /* JADX INFO: renamed from: a */
    public final SecretKeySpec f62799a;

    /* JADX INFO: renamed from: jg.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends ThreadLocal<Cipher> {
        @Override // java.lang.ThreadLocal
        public final Cipher initialValue() {
            try {
                return C19553l.f62818e.m25937a("AES/GCM/NoPadding");
            } catch (GeneralSecurityException e10) {
                throw new IllegalStateException(e10);
            }
        }
    }

    public C19544c(byte[] bArr) throws GeneralSecurityException {
        C19560s.m25940a(bArr.length);
        this.f62799a = new SecretKeySpec(bArr, "AES");
    }

    /* JADX INFO: renamed from: c */
    public static AlgorithmParameterSpec m25917c(int i10, byte[] bArr) throws GeneralSecurityException {
        int i11;
        if (C18623c.m24756k()) {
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

    @Override // bg.InterfaceC10022a
    /* JADX INFO: renamed from: a */
    public final byte[] mo14261a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length > 2147483619) {
            throw new GeneralSecurityException("plaintext too long");
        }
        byte[] bArr3 = new byte[bArr.length + 28];
        byte[] bArrM25939a = C19559r.m25939a(12);
        System.arraycopy(bArrM25939a, 0, bArr3, 0, 12);
        AlgorithmParameterSpec algorithmParameterSpecM25917c = m25917c(bArrM25939a.length, bArrM25939a);
        a aVar = f62798b;
        aVar.get().init(1, this.f62799a, algorithmParameterSpecM25917c);
        if (bArr2 != null && bArr2.length != 0) {
            aVar.get().updateAAD(bArr2);
        }
        int iDoFinal = aVar.get().doFinal(bArr, 0, bArr.length, bArr3, 12);
        if (iDoFinal == bArr.length + 16) {
            return bArr3;
        }
        throw new GeneralSecurityException(C2519q.m4021d(iDoFinal - bArr.length, "encryption failed; GCM tag must be 16 bytes, but got only ", " bytes"));
    }

    @Override // bg.InterfaceC10022a
    /* JADX INFO: renamed from: b */
    public final byte[] mo14262b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length < 28) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        AlgorithmParameterSpec algorithmParameterSpecM25917c = m25917c(12, bArr);
        a aVar = f62798b;
        aVar.get().init(2, this.f62799a, algorithmParameterSpecM25917c);
        if (bArr2 != null && bArr2.length != 0) {
            aVar.get().updateAAD(bArr2);
        }
        return aVar.get().doFinal(bArr, 12, bArr.length - 12);
    }
}
