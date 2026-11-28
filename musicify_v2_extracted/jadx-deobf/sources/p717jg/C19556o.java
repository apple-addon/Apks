package p717jg;

import com.apple.android.music.library3.C12947Q0;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import p677hg.InterfaceC18959a;

/* JADX INFO: renamed from: jg.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19556o implements InterfaceC18959a {

    /* JADX INFO: renamed from: a */
    public final SecretKeySpec f62822a;

    /* JADX INFO: renamed from: b */
    public final byte[] f62823b;

    /* JADX INFO: renamed from: c */
    public final byte[] f62824c;

    public C19556o(byte[] bArr) throws GeneralSecurityException {
        C19560s.m25940a(bArr.length);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        this.f62822a = secretKeySpec;
        Cipher cipherM25937a = C19553l.f62818e.m25937a("AES/ECB/NoPadding");
        cipherM25937a.init(1, secretKeySpec);
        byte[] bArrM16684n = C12947Q0.m16684n(cipherM25937a.doFinal(new byte[16]));
        this.f62823b = bArrM16684n;
        this.f62824c = C12947Q0.m16684n(bArrM16684n);
    }

    @Override // p677hg.InterfaceC18959a
    /* JADX INFO: renamed from: a */
    public final byte[] mo25154a(int i10, byte[] bArr) throws GeneralSecurityException {
        byte[] bArrM25925e;
        if (i10 > 16) {
            throw new InvalidAlgorithmParameterException("outputLength too large, max is 16 bytes");
        }
        Cipher cipherM25937a = C19553l.f62818e.m25937a("AES/ECB/NoPadding");
        cipherM25937a.init(1, this.f62822a);
        int iMax = Math.max(1, (int) Math.ceil(((double) bArr.length) / 16.0d));
        if (iMax * 16 == bArr.length) {
            bArrM25925e = C19547f.m25924d((iMax - 1) * 16, bArr, 0, this.f62823b, 16);
        } else {
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, (iMax - 1) * 16, bArr.length);
            if (bArrCopyOfRange.length >= 16) {
                throw new IllegalArgumentException("x must be smaller than a block.");
            }
            byte[] bArrCopyOf = Arrays.copyOf(bArrCopyOfRange, 16);
            bArrCopyOf[bArrCopyOfRange.length] = -128;
            bArrM25925e = C19547f.m25925e(bArrCopyOf, this.f62824c);
        }
        byte[] bArrDoFinal = new byte[16];
        for (int i11 = 0; i11 < iMax - 1; i11++) {
            bArrDoFinal = cipherM25937a.doFinal(C19547f.m25924d(0, bArrDoFinal, i11 * 16, bArr, 16));
        }
        return Arrays.copyOf(cipherM25937a.doFinal(C19547f.m25925e(bArrM25925e, bArrDoFinal)), i10);
    }
}
