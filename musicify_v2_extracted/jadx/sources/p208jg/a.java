package p208jg;

import com.google.android.exoplayer2.util.Log;
import java.security.GeneralSecurityException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements n {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0728a f61199d = new C0728a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SecretKeySpec f61200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f61201b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f61202c;

    /* JADX INFO: renamed from: jg.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0728a extends ThreadLocal<Cipher> {
        @Override // java.lang.ThreadLocal
        public final Cipher initialValue() {
            try {
                return l.f61229e.a("AES/CTR/NoPadding");
            } catch (GeneralSecurityException e10) {
                throw new IllegalStateException(e10);
            }
        }
    }

    public a(byte[] bArr, int i10) throws GeneralSecurityException {
        s.a(bArr.length);
        this.f61200a = new SecretKeySpec(bArr, "AES");
        int blockSize = f61199d.get().getBlockSize();
        this.f61202c = blockSize;
        if (i10 < 12 || i10 > blockSize) {
            throw new GeneralSecurityException("invalid IV size");
        }
        this.f61201b = i10;
    }

    @Override // p208jg.n
    public final byte[] a(byte[] bArr) throws GeneralSecurityException {
        int length = bArr.length;
        int i10 = this.f61201b;
        if (length > Log.LOG_LEVEL_OFF - i10) {
            throw new GeneralSecurityException("plaintext length can not exceed " + (Log.LOG_LEVEL_OFF - i10));
        }
        byte[] bArr2 = new byte[bArr.length + i10];
        byte[] bArrA = r.a(i10);
        System.arraycopy(bArrA, 0, bArr2, 0, i10);
        c(bArr, 0, bArr.length, bArr2, this.f61201b, bArrA, true);
        return bArr2;
    }

    @Override // p208jg.n
    public final byte[] b(byte[] bArr) throws GeneralSecurityException {
        int length = bArr.length;
        int i10 = this.f61201b;
        if (length < i10) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        byte[] bArr2 = new byte[i10];
        System.arraycopy(bArr, 0, bArr2, 0, i10);
        int length2 = bArr.length;
        int i11 = this.f61201b;
        byte[] bArr3 = new byte[length2 - i11];
        c(bArr, i11, bArr.length - i11, bArr3, 0, bArr2, false);
        return bArr3;
    }

    public final void c(byte[] bArr, int i10, int i11, byte[] bArr2, int i12, byte[] bArr3, boolean z10) throws GeneralSecurityException {
        Cipher cipher = f61199d.get();
        byte[] bArr4 = new byte[this.f61202c];
        System.arraycopy(bArr3, 0, bArr4, 0, this.f61201b);
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr4);
        SecretKeySpec secretKeySpec = this.f61200a;
        if (z10) {
            cipher.init(1, secretKeySpec, ivParameterSpec);
        } else {
            cipher.init(2, secretKeySpec, ivParameterSpec);
        }
        if (cipher.doFinal(bArr, i10, i11, bArr2, i12) != i11) {
            throw new GeneralSecurityException("stored output's length does not match input's length");
        }
    }
}
