package p715jd;

import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.google.android.exoplayer2.C16311C;

/* JADX INFO: renamed from: jd.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19500d {

    /* JADX INFO: renamed from: a */
    public static final String f62692a = String.valueOf(Integer.MIN_VALUE);

    /* JADX INFO: renamed from: b */
    public static final String f62693b = String.valueOf(Long.MIN_VALUE);

    /* JADX INFO: renamed from: c */
    public static final int[] f62694c = new int[ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE];

    static {
        int i10 = 0;
        for (int i11 = 0; i11 < 10; i11++) {
            for (int i12 = 0; i12 < 10; i12++) {
                int i13 = 0;
                while (i13 < 10) {
                    f62694c[i10] = ((i11 + 48) << 16) | ((i12 + 48) << 8) | (i13 + 48);
                    i13++;
                    i10++;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m25859a(byte[] bArr, int i10, int i11) {
        int i12 = f62694c[i10];
        bArr[i11] = (byte) (i12 >> 16);
        int i13 = i11 + 2;
        bArr[i11 + 1] = (byte) (i12 >> 8);
        int i14 = i11 + 3;
        bArr[i13] = (byte) i12;
        return i14;
    }

    /* JADX INFO: renamed from: b */
    public static int m25860b(char[] cArr, int i10, int i11) {
        int i12 = f62694c[i10];
        cArr[i11] = (char) (i12 >> 16);
        int i13 = i11 + 2;
        cArr[i11 + 1] = (char) ((i12 >> 8) & 127);
        int i14 = i11 + 3;
        cArr[i13] = (char) (i12 & 127);
        return i14;
    }

    /* JADX INFO: renamed from: c */
    public static int m25861c(byte[] bArr, int i10, int i11) {
        int i12 = f62694c[i10];
        if (i10 > 9) {
            if (i10 > 99) {
                bArr[i11] = (byte) (i12 >> 16);
                i11++;
            }
            bArr[i11] = (byte) (i12 >> 8);
            i11++;
        }
        int i13 = i11 + 1;
        bArr[i11] = (byte) i12;
        return i13;
    }

    /* JADX INFO: renamed from: d */
    public static int m25862d(char[] cArr, int i10, int i11) {
        int i12 = f62694c[i10];
        if (i10 > 9) {
            if (i10 > 99) {
                cArr[i11] = (char) (i12 >> 16);
                i11++;
            }
            cArr[i11] = (char) ((i12 >> 8) & 127);
            i11++;
        }
        int i13 = i11 + 1;
        cArr[i11] = (char) (i12 & 127);
        return i13;
    }

    /* JADX INFO: renamed from: e */
    public static int m25863e(byte[] bArr, int i10, int i11) {
        int i12 = i10 / ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE;
        int i13 = i10 - (i12 * ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
        int i14 = i12 / ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE;
        int i15 = i12 - (i14 * ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
        int[] iArr = f62694c;
        int i16 = iArr[i14];
        bArr[i11] = (byte) (i16 >> 16);
        bArr[i11 + 1] = (byte) (i16 >> 8);
        bArr[i11 + 2] = (byte) i16;
        int i17 = iArr[i15];
        bArr[i11 + 3] = (byte) (i17 >> 16);
        bArr[i11 + 4] = (byte) (i17 >> 8);
        bArr[i11 + 5] = (byte) i17;
        int i18 = iArr[i13];
        bArr[i11 + 6] = (byte) (i18 >> 16);
        int i19 = i11 + 8;
        bArr[i11 + 7] = (byte) (i18 >> 8);
        int i20 = i11 + 9;
        bArr[i19] = (byte) i18;
        return i20;
    }

    /* JADX INFO: renamed from: f */
    public static int m25864f(char[] cArr, int i10, int i11) {
        int i12 = i10 / ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE;
        int i13 = i10 - (i12 * ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
        int i14 = i12 / ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE;
        int[] iArr = f62694c;
        int i15 = iArr[i14];
        cArr[i11] = (char) (i15 >> 16);
        cArr[i11 + 1] = (char) ((i15 >> 8) & 127);
        cArr[i11 + 2] = (char) (i15 & 127);
        int i16 = iArr[i12 - (i14 * ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE)];
        cArr[i11 + 3] = (char) (i16 >> 16);
        cArr[i11 + 4] = (char) ((i16 >> 8) & 127);
        cArr[i11 + 5] = (char) (i16 & 127);
        int i17 = iArr[i13];
        cArr[i11 + 6] = (char) (i17 >> 16);
        int i18 = i11 + 8;
        cArr[i11 + 7] = (char) ((i17 >> 8) & 127);
        int i19 = i11 + 9;
        cArr[i18] = (char) (i17 & 127);
        return i19;
    }

    /* JADX INFO: renamed from: g */
    public static int m25865g(byte[] bArr, int i10, int i11) {
        int i12;
        if (i10 < 0) {
            if (i10 == Integer.MIN_VALUE) {
                String str = f62692a;
                int length = str.length();
                int i13 = 0;
                while (i13 < length) {
                    bArr[i11] = (byte) str.charAt(i13);
                    i13++;
                    i11++;
                }
                return i11;
            }
            bArr[i11] = 45;
            i10 = -i10;
            i11++;
        }
        if (i10 < 1000000) {
            if (i10 >= 1000) {
                int i14 = i10 / ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE;
                return m25859a(bArr, i10 - (i14 * ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE), m25861c(bArr, i14, i11));
            }
            if (i10 >= 10) {
                return m25861c(bArr, i10, i11);
            }
            int i15 = i11 + 1;
            bArr[i11] = (byte) (i10 + 48);
            return i15;
        }
        if (i10 < 1000000000) {
            int i16 = i10 / ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE;
            int i17 = i10 - (i16 * ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
            int i18 = i16 / ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE;
            return m25859a(bArr, i17, m25859a(bArr, i16 - (i18 * ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE), m25861c(bArr, i18, i11)));
        }
        int i19 = i10 - 1000000000;
        if (i19 >= 1000000000) {
            i19 = i10 - 2000000000;
            i12 = i11 + 1;
            bArr[i11] = 50;
        } else {
            i12 = i11 + 1;
            bArr[i11] = 49;
        }
        return m25863e(bArr, i19, i12);
    }

    /* JADX INFO: renamed from: h */
    public static int m25866h(char[] cArr, int i10, int i11) {
        int i12;
        if (i10 < 0) {
            if (i10 == Integer.MIN_VALUE) {
                String str = f62692a;
                int length = str.length();
                str.getChars(0, length, cArr, i11);
                return length + i11;
            }
            cArr[i11] = '-';
            i10 = -i10;
            i11++;
        }
        if (i10 < 1000000) {
            if (i10 >= 1000) {
                int i13 = i10 / ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE;
                return m25860b(cArr, i10 - (i13 * ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE), m25862d(cArr, i13, i11));
            }
            if (i10 >= 10) {
                return m25862d(cArr, i10, i11);
            }
            cArr[i11] = (char) (i10 + 48);
            return i11 + 1;
        }
        if (i10 < 1000000000) {
            int i14 = i10 / ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE;
            int i15 = i10 - (i14 * ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
            int i16 = i14 / ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE;
            return m25860b(cArr, i15, m25860b(cArr, i14 - (i16 * ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE), m25862d(cArr, i16, i11)));
        }
        int i17 = i10 - 1000000000;
        if (i17 >= 1000000000) {
            i17 = i10 - 2000000000;
            i12 = i11 + 1;
            cArr[i11] = '2';
        } else {
            i12 = i11 + 1;
            cArr[i11] = '1';
        }
        return m25864f(cArr, i17, i12);
    }

    /* JADX INFO: renamed from: i */
    public static int m25867i(long j10, byte[] bArr, int i10) {
        int iM25863e;
        if (j10 < 0) {
            if (j10 > -2147483648L) {
                return m25865g(bArr, (int) j10, i10);
            }
            if (j10 == Long.MIN_VALUE) {
                String str = f62693b;
                int length = str.length();
                int i11 = 0;
                while (i11 < length) {
                    bArr[i10] = (byte) str.charAt(i11);
                    i11++;
                    i10++;
                }
                return i10;
            }
            bArr[i10] = 45;
            j10 = -j10;
            i10++;
        } else if (j10 <= 2147483647L) {
            return m25865g(bArr, (int) j10, i10);
        }
        long j11 = j10 / C16311C.NANOS_PER_SECOND;
        long j12 = j10 - (j11 * C16311C.NANOS_PER_SECOND);
        if (j11 < C16311C.NANOS_PER_SECOND) {
            int i12 = (int) j11;
            int[] iArr = f62694c;
            if (i12 >= 1000000) {
                int i13 = i12 / ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE;
                int i14 = i12 - (i13 * ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
                int i15 = i13 / ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE;
                int i16 = i13 - (i15 * ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
                int iM25861c = m25861c(bArr, i15, i10);
                int i17 = iArr[i16];
                bArr[iM25861c] = (byte) (i17 >> 16);
                bArr[iM25861c + 1] = (byte) (i17 >> 8);
                bArr[iM25861c + 2] = (byte) i17;
                int i18 = iArr[i14];
                bArr[iM25861c + 3] = (byte) (i18 >> 16);
                int i19 = iM25861c + 5;
                bArr[iM25861c + 4] = (byte) (i18 >> 8);
                iM25863e = iM25861c + 6;
                bArr[i19] = (byte) i18;
            } else if (i12 < 1000) {
                iM25863e = m25861c(bArr, i12, i10);
            } else {
                int i20 = i12 / ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE;
                int i21 = i12 - (i20 * ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
                int i22 = iArr[i20];
                if (i20 > 9) {
                    if (i20 > 99) {
                        bArr[i10] = (byte) (i22 >> 16);
                        i10++;
                    }
                    bArr[i10] = (byte) (i22 >> 8);
                    i10++;
                }
                bArr[i10] = (byte) i22;
                int i23 = iArr[i21];
                bArr[i10 + 1] = (byte) (i23 >> 16);
                int i24 = i10 + 3;
                bArr[i10 + 2] = (byte) (i23 >> 8);
                iM25863e = i10 + 4;
                bArr[i24] = (byte) i23;
            }
        } else {
            long j13 = j11 / C16311C.NANOS_PER_SECOND;
            long j14 = j11 - (C16311C.NANOS_PER_SECOND * j13);
            iM25863e = m25863e(bArr, (int) j14, m25861c(bArr, (int) j13, i10));
        }
        return m25863e(bArr, (int) j12, iM25863e);
    }

    /* JADX INFO: renamed from: j */
    public static int m25868j(long j10, char[] cArr, int i10) {
        int iM25864f;
        if (j10 < 0) {
            if (j10 > -2147483648L) {
                return m25866h(cArr, (int) j10, i10);
            }
            if (j10 == Long.MIN_VALUE) {
                String str = f62693b;
                int length = str.length();
                str.getChars(0, length, cArr, i10);
                return length + i10;
            }
            cArr[i10] = '-';
            j10 = -j10;
            i10++;
        } else if (j10 <= 2147483647L) {
            return m25866h(cArr, (int) j10, i10);
        }
        long j11 = j10 / C16311C.NANOS_PER_SECOND;
        long j12 = j10 - (j11 * C16311C.NANOS_PER_SECOND);
        if (j11 < C16311C.NANOS_PER_SECOND) {
            int i11 = (int) j11;
            int[] iArr = f62694c;
            if (i11 >= 1000000) {
                int i12 = i11 / ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE;
                int i13 = i11 - (i12 * ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
                int i14 = i12 / ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE;
                int i15 = i12 - (i14 * ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
                int iM25862d = m25862d(cArr, i14, i10);
                int i16 = iArr[i15];
                cArr[iM25862d] = (char) (i16 >> 16);
                cArr[iM25862d + 1] = (char) ((i16 >> 8) & 127);
                cArr[iM25862d + 2] = (char) (i16 & 127);
                int i17 = iArr[i13];
                cArr[iM25862d + 3] = (char) (i17 >> 16);
                int i18 = iM25862d + 5;
                cArr[iM25862d + 4] = (char) ((i17 >> 8) & 127);
                iM25864f = iM25862d + 6;
                cArr[i18] = (char) (i17 & 127);
            } else if (i11 < 1000) {
                iM25864f = m25862d(cArr, i11, i10);
            } else {
                int i19 = i11 / ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE;
                int i20 = i11 - (i19 * ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
                int i21 = iArr[i19];
                if (i19 > 9) {
                    if (i19 > 99) {
                        cArr[i10] = (char) (i21 >> 16);
                        i10++;
                    }
                    cArr[i10] = (char) ((i21 >> 8) & 127);
                    i10++;
                }
                cArr[i10] = (char) (i21 & 127);
                int i22 = iArr[i20];
                cArr[i10 + 1] = (char) (i22 >> 16);
                int i23 = i10 + 3;
                cArr[i10 + 2] = (char) ((i22 >> 8) & 127);
                iM25864f = i10 + 4;
                cArr[i23] = (char) (i22 & 127);
            }
        } else {
            long j13 = j11 / C16311C.NANOS_PER_SECOND;
            long j14 = j11 - (C16311C.NANOS_PER_SECOND * j13);
            iM25864f = m25864f(cArr, (int) j14, m25862d(cArr, (int) j13, i10));
        }
        return m25864f(cArr, (int) j12, iM25864f);
    }
}
