package p717jg;

import bg.InterfaceC10024c;
import com.apple.android.music.library3.C12947Q0;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.util.Arrays;
import java.util.List;
import javax.crypto.AEADBadTagException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import p138G8.C1592m;
import p649g1.C18623c;

/* JADX INFO: renamed from: jg.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19545d implements InterfaceC10024c {

    /* JADX INFO: renamed from: c */
    public static final List f62800c = Arrays.asList(64);

    /* JADX INFO: renamed from: d */
    public static final byte[] f62801d = new byte[16];

    /* JADX INFO: renamed from: e */
    public static final byte[] f62802e = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1};

    /* JADX INFO: renamed from: a */
    public final C19556o f62803a;

    /* JADX INFO: renamed from: b */
    public final byte[] f62804b;

    public C19545d(byte[] bArr) throws GeneralSecurityException {
        if (!f62800c.contains(Integer.valueOf(bArr.length))) {
            throw new InvalidKeyException(C1592m.m2677b(bArr.length, " bytes; key must have 64 bytes", new StringBuilder("invalid key size: ")));
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, bArr.length / 2);
        this.f62804b = Arrays.copyOfRange(bArr, bArr.length / 2, bArr.length);
        this.f62803a = new C19556o(bArrCopyOfRange);
    }

    @Override // bg.InterfaceC10024c
    /* JADX INFO: renamed from: a */
    public final byte[] mo14263a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length > 2147483631) {
            throw new GeneralSecurityException("plaintext too long");
        }
        Cipher cipherM25937a = C19553l.f62818e.m25937a("AES/CTR/NoPadding");
        byte[] bArrM25918c = m25918c(bArr2, bArr);
        byte[] bArr3 = (byte[]) bArrM25918c.clone();
        bArr3[8] = (byte) (bArr3[8] & 127);
        bArr3[12] = (byte) (bArr3[12] & 127);
        cipherM25937a.init(1, new SecretKeySpec(this.f62804b, "AES"), new IvParameterSpec(bArr3));
        return C19547f.m25921a(bArrM25918c, cipherM25937a.doFinal(bArr));
    }

    @Override // bg.InterfaceC10024c
    /* JADX INFO: renamed from: b */
    public final byte[] mo14264b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length < 16) {
            throw new GeneralSecurityException("Ciphertext too short.");
        }
        Cipher cipherM25937a = C19553l.f62818e.m25937a("AES/CTR/NoPadding");
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, 16);
        byte[] bArr3 = (byte[]) bArrCopyOfRange.clone();
        bArr3[8] = (byte) (bArr3[8] & 127);
        bArr3[12] = (byte) (bArr3[12] & 127);
        cipherM25937a.init(2, new SecretKeySpec(this.f62804b, "AES"), new IvParameterSpec(bArr3));
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, 16, bArr.length);
        byte[] bArrDoFinal = cipherM25937a.doFinal(bArrCopyOfRange2);
        if (bArrCopyOfRange2.length == 0 && bArrDoFinal == null && C18623c.m24756k()) {
            bArrDoFinal = new byte[0];
        }
        if (C19547f.m25922b(bArrCopyOfRange, m25918c(bArr2, bArrDoFinal))) {
            return bArrDoFinal;
        }
        throw new AEADBadTagException("Integrity check failed.");
    }

    /* JADX INFO: renamed from: c */
    public final byte[] m25918c(byte[]... bArr) throws GeneralSecurityException {
        byte[] bArrM25925e;
        int length = bArr.length;
        C19556o c19556o = this.f62803a;
        if (length == 0) {
            return c19556o.mo25154a(16, f62802e);
        }
        byte[] bArrMo25154a = c19556o.mo25154a(16, f62801d);
        for (int i10 = 0; i10 < bArr.length - 1; i10++) {
            byte[] bArr2 = bArr[i10];
            if (bArr2 == null) {
                bArr2 = new byte[0];
            }
            bArrMo25154a = C19547f.m25925e(C12947Q0.m16684n(bArrMo25154a), c19556o.mo25154a(16, bArr2));
        }
        byte[] bArr3 = bArr[bArr.length - 1];
        if (bArr3.length >= 16) {
            if (bArr3.length < bArrMo25154a.length) {
                throw new IllegalArgumentException("xorEnd requires a.length >= b.length");
            }
            int length2 = bArr3.length - bArrMo25154a.length;
            bArrM25925e = Arrays.copyOf(bArr3, bArr3.length);
            for (int i11 = 0; i11 < bArrMo25154a.length; i11++) {
                int i12 = length2 + i11;
                bArrM25925e[i12] = (byte) (bArrM25925e[i12] ^ bArrMo25154a[i11]);
            }
        } else {
            if (bArr3.length >= 16) {
                throw new IllegalArgumentException("x must be smaller than a block.");
            }
            byte[] bArrCopyOf = Arrays.copyOf(bArr3, 16);
            bArrCopyOf[bArr3.length] = -128;
            bArrM25925e = C19547f.m25925e(bArrCopyOf, C12947Q0.m16684n(bArrMo25154a));
        }
        return c19556o.mo25154a(16, bArrM25925e);
    }
}
