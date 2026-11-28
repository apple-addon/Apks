package p367rh;

import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.Signature;
import java.security.SignatureException;
import p307oh.g;
import p307oh.h;
import p463wh.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends c implements h {
    @Override // p367rh.h
    public final byte[] a(byte[] bArr) {
        try {
            return c(bArr);
        } catch (InvalidKeyException e10) {
            throw new c("Invalid Elliptic Curve PrivateKey. " + e10.getMessage(), e10);
        } catch (SignatureException e11) {
            throw new c("Unable to calculate signature using Elliptic Curve PrivateKey. " + e11.getMessage(), e11);
        } catch (g e12) {
            throw new c("Unable to convert signature to JOSE format. " + e12.getMessage(), e12);
        }
    }

    public final byte[] c(byte[] bArr) throws g, SignatureException, InvalidKeyException {
        int i10;
        PrivateKey privateKey = (PrivateKey) this.f75147b;
        Signature signatureB = b();
        signatureB.initSign(privateKey);
        signatureB.update(bArr);
        byte[] bArrSign = signatureB.sign();
        int[] iArr = c.a.f75144a;
        h hVar = this.f75146a;
        int i11 = iArr[hVar.ordinal()];
        int i12 = 3;
        if (i11 == 1) {
            i10 = 64;
        } else if (i11 == 2) {
            i10 = 96;
        } else {
            if (i11 != 3) {
                throw new g("Unsupported Algorithm: " + hVar.name());
            }
            i10 = 132;
        }
        if (bArrSign.length < 8 || bArrSign[0] != 48) {
            throw new g("Invalid ECDSA signature format");
        }
        byte b10 = bArrSign[1];
        if (b10 > 0) {
            i12 = 2;
        } else if (b10 != -127) {
            throw new g("Invalid ECDSA signature format");
        }
        int i13 = bArrSign[i12 + 1];
        int i14 = i13;
        while (i14 > 0 && bArrSign[((i12 + 2) + i13) - i14] == 0) {
            i14--;
        }
        int i15 = i12 + 2 + i13;
        int i16 = bArrSign[i15 + 1];
        int i17 = i16;
        while (i17 > 0 && bArrSign[((i15 + 2) + i16) - i17] == 0) {
            i17--;
        }
        int iMax = Math.max(Math.max(i14, i17), i10 / 2);
        int i18 = bArrSign[i12 - 1] & 255;
        if (i18 != bArrSign.length - i12 || i18 != i13 + 4 + i16 || bArrSign[i12] != 2 || bArrSign[i15] != 2) {
            throw new g("Invalid ECDSA signature format");
        }
        int i19 = iMax * 2;
        byte[] bArr2 = new byte[i19];
        System.arraycopy(bArrSign, i15 - i14, bArr2, iMax - i14, i14);
        System.arraycopy(bArrSign, ((i15 + 2) + i16) - i17, bArr2, i19 - i17, i17);
        return bArr2;
    }
}
