package p406th;

import E1.M;
import Ee.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends f implements g {
    @Override // p406th.g
    public final Object a(Object obj) throws i {
        int i10;
        char[] cArr;
        char[] cArr2;
        byte[] bArr = (byte[]) obj;
        M.n(bArr, "byte array argument cannot be null");
        a aVar = (a) this.f3372a;
        aVar.getClass();
        int length = bArr.length;
        if (length == 0) {
            cArr2 = new char[0];
        } else {
            int i11 = (length / 3) * 3;
            int i12 = length - i11;
            int i13 = length - 1;
            int i14 = ((i13 / 3) + 1) << 2;
            if (i12 == 2) {
                i10 = 1;
            } else {
                i10 = i12 == 1 ? 2 : 0;
            }
            boolean z10 = aVar.f76290a;
            char[] cArr3 = new char[z10 ? i14 - i10 : i14];
            int i15 = 0;
            int i16 = 0;
            while (true) {
                cArr = aVar.f76291b;
                if (i15 >= i11) {
                    break;
                }
                int i17 = i15 + 2;
                int i18 = ((bArr[i15] & 255) << 16) | ((bArr[i15 + 1] & 255) << 8);
                i15 += 3;
                int i19 = i18 | (bArr[i17] & 255);
                cArr3[i16] = cArr[(i19 >>> 18) & 63];
                cArr3[i16 + 1] = cArr[(i19 >>> 12) & 63];
                int i20 = i16 + 3;
                cArr3[i16 + 2] = cArr[(i19 >>> 6) & 63];
                i16 += 4;
                cArr3[i20] = cArr[i19 & 63];
            }
            if (i12 > 0) {
                int i21 = ((bArr[i11] & 255) << 10) | (i12 == 2 ? (bArr[i13] & 255) << 2 : 0);
                cArr3[i14 - 4] = cArr[i21 >> 12];
                cArr3[i14 - 3] = cArr[(i21 >>> 6) & 63];
                if (i12 == 2) {
                    cArr3[i14 - 2] = cArr[i21 & 63];
                } else if (!z10) {
                    cArr3[i14 - 2] = '=';
                }
                if (!z10) {
                    cArr3[i14 - 1] = '=';
                }
            }
            cArr2 = cArr3;
        }
        return new String(cArr2);
    }
}
