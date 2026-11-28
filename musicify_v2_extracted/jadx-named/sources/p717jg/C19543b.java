package p717jg;

import bg.InterfaceC10022a;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import javax.crypto.AEADBadTagException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: renamed from: jg.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19543b implements InterfaceC10022a {

    /* JADX INFO: renamed from: e */
    public static final a f62792e = new a();

    /* JADX INFO: renamed from: f */
    public static final b f62793f = new b();

    /* JADX INFO: renamed from: a */
    public final byte[] f62794a;

    /* JADX INFO: renamed from: b */
    public final byte[] f62795b;

    /* JADX INFO: renamed from: c */
    public final SecretKeySpec f62796c;

    /* JADX INFO: renamed from: d */
    public final int f62797d;

    /* JADX INFO: renamed from: jg.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends ThreadLocal<Cipher> {
        @Override // java.lang.ThreadLocal
        public final Cipher initialValue() {
            try {
                return C19553l.f62818e.m25937a("AES/ECB/NOPADDING");
            } catch (GeneralSecurityException e10) {
                throw new IllegalStateException(e10);
            }
        }
    }

    /* JADX INFO: renamed from: jg.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b extends ThreadLocal<Cipher> {
        @Override // java.lang.ThreadLocal
        public final Cipher initialValue() {
            try {
                return C19553l.f62818e.m25937a("AES/CTR/NOPADDING");
            } catch (GeneralSecurityException e10) {
                throw new IllegalStateException(e10);
            }
        }
    }

    public C19543b(byte[] bArr, int i10) throws GeneralSecurityException {
        if (i10 != 12 && i10 != 16) {
            throw new IllegalArgumentException("IV size should be either 12 or 16 bytes");
        }
        this.f62797d = i10;
        C19560s.m25940a(bArr.length);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        this.f62796c = secretKeySpec;
        Cipher cipher = f62792e.get();
        cipher.init(1, secretKeySpec);
        byte[] bArrM25914c = m25914c(cipher.doFinal(new byte[16]));
        this.f62794a = bArrM25914c;
        this.f62795b = m25914c(bArrM25914c);
    }

    /* JADX INFO: renamed from: c */
    public static byte[] m25914c(byte[] bArr) {
        byte[] bArr2 = new byte[16];
        int i10 = 0;
        while (i10 < 15) {
            int i11 = i10 + 1;
            bArr2[i10] = (byte) (((bArr[i10] << 1) ^ ((bArr[i11] & 255) >>> 7)) & 255);
            i10 = i11;
        }
        bArr2[15] = (byte) ((bArr[15] << 1) ^ ((bArr[0] & 128) != 0 ? 135 : 0));
        return bArr2;
    }

    /* JADX INFO: renamed from: e */
    public static byte[] m25915e(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        byte[] bArr3 = new byte[length];
        for (int i10 = 0; i10 < length; i10++) {
            bArr3[i10] = (byte) (bArr[i10] ^ bArr2[i10]);
        }
        return bArr3;
    }

    @Override // bg.InterfaceC10022a
    /* JADX INFO: renamed from: a */
    public final byte[] mo14261a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        int i10 = this.f62797d;
        if (length > 2147483631 - i10) {
            throw new GeneralSecurityException("plaintext too long");
        }
        byte[] bArr3 = new byte[bArr.length + i10 + 16];
        byte[] bArrM25939a = C19559r.m25939a(i10);
        System.arraycopy(bArrM25939a, 0, bArr3, 0, i10);
        Cipher cipher = f62792e.get();
        SecretKeySpec secretKeySpec = this.f62796c;
        cipher.init(1, secretKeySpec);
        byte[] bArrM25916d = m25916d(cipher, 0, bArrM25939a, 0, bArrM25939a.length);
        byte[] bArr4 = bArr2 == null ? new byte[0] : bArr2;
        byte[] bArrM25916d2 = m25916d(cipher, 1, bArr4, 0, bArr4.length);
        Cipher cipher2 = f62793f.get();
        cipher2.init(1, secretKeySpec, new IvParameterSpec(bArrM25916d));
        cipher2.doFinal(bArr, 0, bArr.length, bArr3, this.f62797d);
        byte[] bArrM25916d3 = m25916d(cipher, 2, bArr3, this.f62797d, bArr.length);
        int length2 = bArr.length + i10;
        for (int i11 = 0; i11 < 16; i11++) {
            bArr3[length2 + i11] = (byte) ((bArrM25916d2[i11] ^ bArrM25916d[i11]) ^ bArrM25916d3[i11]);
        }
        return bArr3;
    }

    @Override // bg.InterfaceC10022a
    /* JADX INFO: renamed from: b */
    public final byte[] mo14262b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        int i10 = this.f62797d;
        int i11 = (length - i10) - 16;
        if (i11 < 0) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        Cipher cipher = f62792e.get();
        SecretKeySpec secretKeySpec = this.f62796c;
        cipher.init(1, secretKeySpec);
        byte[] bArrM25916d = m25916d(cipher, 0, bArr, 0, this.f62797d);
        byte[] bArr3 = bArr2 == null ? new byte[0] : bArr2;
        byte[] bArrM25916d2 = m25916d(cipher, 1, bArr3, 0, bArr3.length);
        byte[] bArrM25916d3 = m25916d(cipher, 2, bArr, this.f62797d, i11);
        int length2 = bArr.length - 16;
        byte b10 = 0;
        for (int i12 = 0; i12 < 16; i12++) {
            b10 = (byte) (b10 | (((bArr[length2 + i12] ^ bArrM25916d2[i12]) ^ bArrM25916d[i12]) ^ bArrM25916d3[i12]));
        }
        if (b10 != 0) {
            throw new AEADBadTagException("tag mismatch");
        }
        Cipher cipher2 = f62793f.get();
        cipher2.init(1, secretKeySpec, new IvParameterSpec(bArrM25916d));
        return cipher2.doFinal(bArr, i10, i11);
    }

    /* JADX INFO: renamed from: d */
    public final byte[] m25916d(Cipher cipher, int i10, byte[] bArr, int i11, int i12) throws BadPaddingException, IllegalBlockSizeException {
        byte[] bArrCopyOf;
        byte[] bArr2 = new byte[16];
        bArr2[15] = (byte) i10;
        byte[] bArr3 = this.f62794a;
        if (i12 == 0) {
            return cipher.doFinal(m25915e(bArr2, bArr3));
        }
        byte[] bArrDoFinal = cipher.doFinal(bArr2);
        int i13 = 0;
        while (i12 - i13 > 16) {
            for (int i14 = 0; i14 < 16; i14++) {
                bArrDoFinal[i14] = (byte) (bArrDoFinal[i14] ^ bArr[(i11 + i13) + i14]);
            }
            bArrDoFinal = cipher.doFinal(bArrDoFinal);
            i13 += 16;
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i13 + i11, i11 + i12);
        if (bArrCopyOfRange.length == 16) {
            bArrCopyOf = m25915e(bArrCopyOfRange, bArr3);
        } else {
            bArrCopyOf = Arrays.copyOf(this.f62795b, 16);
            for (int i15 = 0; i15 < bArrCopyOfRange.length; i15++) {
                bArrCopyOf[i15] = (byte) (bArrCopyOf[i15] ^ bArrCopyOfRange[i15]);
            }
            bArrCopyOf[bArrCopyOfRange.length] = (byte) (bArrCopyOf[bArrCopyOfRange.length] ^ 128);
        }
        return cipher.doFinal(m25915e(bArrDoFinal, bArrCopyOf));
    }
}
