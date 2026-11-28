package p717jg;

import com.google.android.exoplayer2.util.Log;
import java.security.GeneralSecurityException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: renamed from: jg.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19542a implements InterfaceC19555n {

    /* JADX INFO: renamed from: d */
    public static final a f62788d = new a();

    /* JADX INFO: renamed from: a */
    public final SecretKeySpec f62789a;

    /* JADX INFO: renamed from: b */
    public final int f62790b;

    /* JADX INFO: renamed from: c */
    public final int f62791c;

    /* JADX INFO: renamed from: jg.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends ThreadLocal<Cipher> {
        @Override // java.lang.ThreadLocal
        public final Cipher initialValue() {
            try {
                return C19553l.f62818e.m25937a("AES/CTR/NoPadding");
            } catch (GeneralSecurityException e10) {
                throw new IllegalStateException(e10);
            }
        }
    }

    public C19542a(byte[] bArr, int i10) throws GeneralSecurityException {
        C19560s.m25940a(bArr.length);
        this.f62789a = new SecretKeySpec(bArr, "AES");
        int blockSize = f62788d.get().getBlockSize();
        this.f62791c = blockSize;
        if (i10 < 12 || i10 > blockSize) {
            throw new GeneralSecurityException("invalid IV size");
        }
        this.f62790b = i10;
    }

    @Override // p717jg.InterfaceC19555n
    /* JADX INFO: renamed from: a */
    public final byte[] mo25911a(byte[] bArr) throws GeneralSecurityException {
        int length = bArr.length;
        int i10 = this.f62790b;
        if (length > Log.LOG_LEVEL_OFF - i10) {
            throw new GeneralSecurityException("plaintext length can not exceed " + (Log.LOG_LEVEL_OFF - i10));
        }
        byte[] bArr2 = new byte[bArr.length + i10];
        byte[] bArrM25939a = C19559r.m25939a(i10);
        System.arraycopy(bArrM25939a, 0, bArr2, 0, i10);
        m25913c(bArr, 0, bArr.length, bArr2, this.f62790b, bArrM25939a, true);
        return bArr2;
    }

    @Override // p717jg.InterfaceC19555n
    /* JADX INFO: renamed from: b */
    public final byte[] mo25912b(byte[] bArr) throws GeneralSecurityException {
        int length = bArr.length;
        int i10 = this.f62790b;
        if (length < i10) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        byte[] bArr2 = new byte[i10];
        System.arraycopy(bArr, 0, bArr2, 0, i10);
        int length2 = bArr.length;
        int i11 = this.f62790b;
        byte[] bArr3 = new byte[length2 - i11];
        m25913c(bArr, i11, bArr.length - i11, bArr3, 0, bArr2, false);
        return bArr3;
    }

    /* JADX INFO: renamed from: c */
    public final void m25913c(byte[] bArr, int i10, int i11, byte[] bArr2, int i12, byte[] bArr3, boolean z10) throws GeneralSecurityException {
        Cipher cipher = f62788d.get();
        byte[] bArr4 = new byte[this.f62791c];
        System.arraycopy(bArr3, 0, bArr4, 0, this.f62790b);
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr4);
        SecretKeySpec secretKeySpec = this.f62789a;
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
