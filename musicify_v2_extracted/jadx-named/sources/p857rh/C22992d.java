package p857rh;

import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.Signature;
import java.security.SignatureException;
import p802oh.C21220g;
import p802oh.EnumC21221h;
import p936wh.C24708c;

/* JADX INFO: renamed from: rh.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C22992d extends AbstractC22991c implements InterfaceC22996h {
    @Override // p857rh.InterfaceC22996h
    /* JADX INFO: renamed from: a */
    public final byte[] mo29326a(byte[] bArr) {
        try {
            return m29327c(bArr);
        } catch (InvalidKeyException e10) {
            throw new C24708c("Invalid Elliptic Curve PrivateKey. " + e10.getMessage(), e10);
        } catch (SignatureException e11) {
            throw new C24708c("Unable to calculate signature using Elliptic Curve PrivateKey. " + e11.getMessage(), e11);
        } catch (C21220g e12) {
            throw new C24708c("Unable to convert signature to JOSE format. " + e12.getMessage(), e12);
        }
    }

    /* JADX INFO: renamed from: c */
    public final byte[] m29327c(byte[] bArr) throws C21220g, SignatureException, InvalidKeyException {
        int i10;
        PrivateKey privateKey = (PrivateKey) this.f76873b;
        Signature signatureMo29328b = mo29328b();
        signatureMo29328b.initSign(privateKey);
        signatureMo29328b.update(bArr);
        byte[] bArrSign = signatureMo29328b.sign();
        int[] iArr = AbstractC22991c.a.f76870a;
        EnumC21221h enumC21221h = this.f76872a;
        int i11 = iArr[enumC21221h.ordinal()];
        int i12 = 3;
        if (i11 == 1) {
            i10 = 64;
        } else if (i11 == 2) {
            i10 = 96;
        } else {
            if (i11 != 3) {
                throw new C21220g("Unsupported Algorithm: " + enumC21221h.name());
            }
            i10 = 132;
        }
        if (bArrSign.length < 8 || bArrSign[0] != 48) {
            throw new C21220g("Invalid ECDSA signature format");
        }
        byte b10 = bArrSign[1];
        if (b10 > 0) {
            i12 = 2;
        } else if (b10 != -127) {
            throw new C21220g("Invalid ECDSA signature format");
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
            throw new C21220g("Invalid ECDSA signature format");
        }
        int i19 = iMax * 2;
        byte[] bArr2 = new byte[i19];
        System.arraycopy(bArrSign, i15 - i14, bArr2, iMax - i14, i14);
        System.arraycopy(bArrSign, ((i15 + 2) + i16) - i17, bArr2, i19 - i17, i17);
        return bArr2;
    }
}
