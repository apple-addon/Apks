package com.apple.android.music.storeapi.bplist;

import com.apple.android.music.playback.C13449BR;

/* JADX INFO: renamed from: com.apple.android.music.storeapi.bplist.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15329e {

    /* JADX INFO: renamed from: a */
    public static final byte[] f51937a = new byte[255];

    /* JADX INFO: renamed from: b */
    public static final byte[] f51938b = new byte[64];

    static {
        int i10 = 0;
        for (int i11 = 0; i11 < 255; i11++) {
            f51937a[i11] = -1;
        }
        for (int i12 = 90; i12 >= 65; i12--) {
            f51937a[i12] = (byte) (i12 - 65);
        }
        for (int i13 = 122; i13 >= 97; i13--) {
            f51937a[i13] = (byte) (i13 - 71);
        }
        for (int i14 = 57; i14 >= 48; i14--) {
            f51937a[i14] = (byte) (i14 + 4);
        }
        byte[] bArr = f51937a;
        bArr[43] = 62;
        bArr[47] = 63;
        for (int i15 = 0; i15 <= 25; i15++) {
            f51938b[i15] = (byte) (i15 + 65);
        }
        int i16 = 26;
        int i17 = 0;
        while (i16 <= 51) {
            f51938b[i16] = (byte) (i17 + 97);
            i16++;
            i17++;
        }
        int i18 = 52;
        while (i18 <= 61) {
            f51938b[i18] = (byte) (i10 + 48);
            i18++;
            i10++;
        }
        byte[] bArr2 = f51938b;
        bArr2[62] = 43;
        bArr2[63] = 47;
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m19204a(byte[] bArr) {
        if (bArr == null || bArr.length % 4 != 0) {
            return null;
        }
        int length = bArr.length / 4;
        if (length == 0) {
            return new byte[0];
        }
        byte[] bArr2 = new byte[length * 3];
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int i13 = length - 1;
            byte[] bArr3 = f51937a;
            if (i10 >= i13) {
                int i14 = i11 + 1;
                byte b10 = bArr[i11];
                if (!m19206c(b10)) {
                    return null;
                }
                int i15 = i11 + 2;
                byte b11 = bArr[i14];
                if (!m19206c(b11)) {
                    return null;
                }
                byte b12 = bArr3[b10];
                byte b13 = bArr3[b11];
                byte b14 = bArr[i15];
                byte b15 = bArr[i11 + 3];
                if (m19206c(b14) && m19206c(b15)) {
                    byte b16 = bArr3[b14];
                    byte b17 = bArr3[b15];
                    bArr2[i12] = (byte) ((b12 << 2) | (b13 >> 4));
                    bArr2[i12 + 1] = (byte) (((b13 & 15) << 4) | ((b16 >> 2) & 15));
                    bArr2[i12 + 2] = (byte) (b17 | (b16 << 6));
                    return bArr2;
                }
                if (b14 == 61 && b15 == 61) {
                    if ((b13 & 15) != 0) {
                        return null;
                    }
                    int i16 = i10 * 3;
                    byte[] bArr4 = new byte[i16 + 1];
                    System.arraycopy(bArr2, 0, bArr4, 0, i16);
                    bArr4[i12] = (byte) ((b12 << 2) | (b13 >> 4));
                    return bArr4;
                }
                if (b14 == 61 || b15 != 61) {
                    return null;
                }
                byte b18 = bArr3[b14];
                if ((b18 & 3) != 0) {
                    return null;
                }
                int i17 = i10 * 3;
                byte[] bArr5 = new byte[i17 + 2];
                System.arraycopy(bArr2, 0, bArr5, 0, i17);
                bArr5[i12] = (byte) ((b12 << 2) | (b13 >> 4));
                bArr5[i12 + 1] = (byte) (((b18 >> 2) & 15) | ((b13 & 15) << 4));
                return bArr5;
            }
            int i18 = i11 + 1;
            byte b19 = bArr[i11];
            if (!m19206c(b19)) {
                return null;
            }
            int i19 = i11 + 2;
            byte b20 = bArr[i18];
            if (!m19206c(b20)) {
                return null;
            }
            int i20 = i11 + 3;
            byte b21 = bArr[i19];
            if (!m19206c(b21)) {
                return null;
            }
            i11 += 4;
            byte b22 = bArr[i20];
            if (!m19206c(b22)) {
                return null;
            }
            byte b23 = bArr3[b19];
            byte b24 = bArr3[b20];
            byte b25 = bArr3[b21];
            byte b26 = bArr3[b22];
            bArr2[i12] = (byte) ((b23 << 2) | (b24 >> 4));
            int i21 = i12 + 2;
            bArr2[i12 + 1] = (byte) (((b24 & 15) << 4) | ((b25 >> 2) & 15));
            i12 += 3;
            bArr2[i21] = (byte) ((b25 << 6) | b26);
            i10++;
        }
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m19205b(byte[] bArr) {
        byte[] bArr2;
        int length = bArr.length;
        if (length < 0 || length > bArr.length || length < 0) {
            throw new IndexOutOfBoundsException();
        }
        int i10 = length * 8;
        int i11 = i10 % 24;
        int i12 = i10 / 24;
        byte[] bArr3 = i11 != 0 ? new byte[(i12 + 1) * 4] : new byte[i12 * 4];
        int i13 = 0;
        while (true) {
            bArr2 = f51938b;
            if (i13 >= i12) {
                break;
            }
            int i14 = i13 * 3;
            byte b10 = bArr[i14];
            byte b11 = bArr[i14 + 1];
            byte b12 = bArr[i14 + 2];
            byte b13 = (byte) (b11 & 15);
            byte b14 = (byte) (b10 & 3);
            int i15 = i13 * 4;
            int i16 = b10 & (-128);
            int i17 = b10 >> 2;
            if (i16 != 0) {
                i17 ^= 192;
            }
            byte b15 = (byte) i17;
            int i18 = b11 & (-128);
            int i19 = b11 >> 4;
            if (i18 != 0) {
                i19 ^= 240;
            }
            byte b16 = (byte) i19;
            byte b17 = (byte) ((b12 & (-128)) == 0 ? b12 >> 6 : (b12 >> 6) ^ C13449BR.isSelectAllChecked);
            bArr3[i15] = bArr2[b15];
            bArr3[i15 + 1] = bArr2[b16 | (b14 << 4)];
            bArr3[i15 + 2] = bArr2[(b13 << 2) | b17];
            bArr3[i15 + 3] = bArr2[b12 & 63];
            i13++;
        }
        int i20 = i13 * 3;
        int i21 = i13 * 4;
        if (i11 == 8) {
            byte b18 = bArr[i20];
            byte b19 = (byte) (b18 & 3);
            int i22 = b18 & (-128);
            int i23 = b18 >> 2;
            if (i22 != 0) {
                i23 ^= 192;
            }
            bArr3[i21] = bArr2[(byte) i23];
            bArr3[i21 + 1] = bArr2[b19 << 4];
            bArr3[i21 + 2] = 61;
            bArr3[i21 + 3] = 61;
            return bArr3;
        }
        if (i11 == 16) {
            byte b20 = bArr[i20];
            byte b21 = bArr[i20 + 1];
            byte b22 = (byte) (b21 & 15);
            byte b23 = (byte) (b20 & 3);
            int i24 = b20 & (-128);
            int i25 = b20 >> 2;
            if (i24 != 0) {
                i25 ^= 192;
            }
            byte b24 = (byte) i25;
            int i26 = b21 & (-128);
            int i27 = b21 >> 4;
            if (i26 != 0) {
                i27 ^= 240;
            }
            byte b25 = (byte) i27;
            bArr3[i21] = bArr2[b24];
            bArr3[i21 + 1] = bArr2[b25 | (b23 << 4)];
            bArr3[i21 + 2] = bArr2[b22 << 2];
            bArr3[i21 + 3] = 61;
        }
        return bArr3;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m19206c(byte b10) {
        return f51937a[b10] != -1;
    }
}
