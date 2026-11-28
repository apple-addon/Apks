package th;

import p089E1.C0953M;
import p102Ee.C1074f;

/* JADX INFO: renamed from: th.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C23344b extends C1074f {
    /* JADX INFO: renamed from: c */
    public final Object m29651c(String str) throws C23348f {
        int[] iArr;
        int i10;
        int i11;
        C0953M.m1673n(str, "String argument cannot be null");
        char[] charArray = str.toCharArray();
        C23343a c23343a = (C23343a) this.f3379a;
        c23343a.getClass();
        int length = charArray != null ? charArray.length : 0;
        if (length == 0) {
            return new byte[0];
        }
        int i12 = length - 1;
        int i13 = 0;
        while (true) {
            iArr = c23343a.f78038c;
            if (i13 >= i12 || iArr[charArray[i13]] >= 0) {
                break;
            }
            i13++;
        }
        while (i12 > 0 && iArr[charArray[i12]] < 0) {
            i12--;
        }
        boolean z10 = true;
        if (charArray[i12] == '=') {
            i10 = charArray[i12 + (-1)] == '=' ? 2 : 1;
        } else {
            i10 = 0;
        }
        int i14 = (i12 - i13) + 1;
        if (length > 76) {
            i11 = (charArray[76] == '\r' ? i14 / 78 : 0) << 1;
        } else {
            i11 = 0;
        }
        int i15 = (((i14 - i11) * 6) >> 3) - i10;
        byte[] bArr = new byte[i15];
        int i16 = (i15 / 3) * 3;
        int i17 = 0;
        int i18 = 0;
        while (i17 < i16) {
            int i19 = i13 + 4;
            int iM29650a = (c23343a.m29650a(charArray[i13 + 1]) << 12) | (c23343a.m29650a(charArray[i13]) << 18) | (c23343a.m29650a(charArray[i13 + 2]) << 6) | c23343a.m29650a(charArray[i13 + 3]);
            bArr[i17] = (byte) (iM29650a >> 16);
            int i20 = i17 + 2;
            boolean z11 = z10;
            bArr[i17 + 1] = (byte) (iM29650a >> 8);
            i17 += 3;
            bArr[i20] = (byte) iM29650a;
            if (i11 <= 0 || (i18 = i18 + 1) != 19) {
                i13 = i19;
            } else {
                i13 += 6;
                i18 = 0;
            }
            z10 = z11;
        }
        if (i17 < i15) {
            int iM29650a2 = 0;
            int i21 = 0;
            while (i13 <= i12 - i10) {
                iM29650a2 |= c23343a.m29650a(charArray[i13]) << (18 - (i21 * 6));
                i21++;
                i13++;
            }
            int i22 = 16;
            while (i17 < i15) {
                bArr[i17] = (byte) (iM29650a2 >> i22);
                i22 -= 8;
                i17++;
            }
        }
        return bArr;
    }
}
