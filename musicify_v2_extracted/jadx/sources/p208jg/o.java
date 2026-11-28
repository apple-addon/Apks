package p208jg;

import com.apple.android.music.library3.Q0;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import p167hg.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SecretKeySpec f61233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f61234b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f61235c;

    public o(byte[] bArr) throws GeneralSecurityException {
        s.a(bArr.length);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        this.f61233a = secretKeySpec;
        Cipher cipherA = l.f61229e.a("AES/ECB/NoPadding");
        cipherA.init(1, secretKeySpec);
        byte[] bArrN = Q0.n(cipherA.doFinal(new byte[16]));
        this.f61234b = bArrN;
        this.f61235c = Q0.n(bArrN);
    }

    @Override // p167hg.a
    public final byte[] a(int i10, byte[] bArr) throws GeneralSecurityException {
        byte[] bArrE;
        if (i10 > 16) {
            throw new InvalidAlgorithmParameterException("outputLength too large, max is 16 bytes");
        }
        Cipher cipherA = l.f61229e.a("AES/ECB/NoPadding");
        cipherA.init(1, this.f61233a);
        int iMax = Math.max(1, (int) Math.ceil(((double) bArr.length) / 16.0d));
        if (iMax * 16 == bArr.length) {
            bArrE = f.d((iMax - 1) * 16, bArr, 0, this.f61234b, 16);
        } else {
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, (iMax - 1) * 16, bArr.length);
            if (bArrCopyOfRange.length >= 16) {
                throw new IllegalArgumentException("x must be smaller than a block.");
            }
            byte[] bArrCopyOf = Arrays.copyOf(bArrCopyOfRange, 16);
            bArrCopyOf[bArrCopyOfRange.length] = -128;
            bArrE = f.e(bArrCopyOf, this.f61235c);
        }
        byte[] bArrDoFinal = new byte[16];
        for (int i11 = 0; i11 < iMax - 1; i11++) {
            bArrDoFinal = cipherA.doFinal(f.d(0, bArrDoFinal, i11 * 16, bArr, 16));
        }
        return Arrays.copyOf(cipherA.doFinal(f.e(bArrE, bArrDoFinal)), i10);
    }
}
