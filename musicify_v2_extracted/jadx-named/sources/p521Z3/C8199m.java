package p521Z3;

import com.apple.android.mediaservices.javanative.common.CFTypes;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.player.AudioVariantThreshold;
import com.apple.android.music.replayinapp.ReplayShareViewModel;
import com.google.android.exoplayer2.C16311C;
import java.util.Arrays;
import p047C3.C0495I;

/* JADX INFO: renamed from: Z3.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8199m {

    /* JADX INFO: renamed from: a */
    public static final int[] f28505a = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};

    /* JADX INFO: renamed from: b */
    public static final int[] f28506b = {-1, 8000, 16000, 32000, -1, -1, 11025, 22050, AudioVariantThreshold.TRACK_SAMPLE_THRESHOLD_LOSSLESS, -1, -1, 12000, 24000, AudioVariantThreshold.TRACK_SAMPLE_THRESHOLD_HI_RES_LOSSLESS, -1, -1};

    /* JADX INFO: renamed from: c */
    public static final int[] f28507c = {64, 112, 128, 192, 224, 256, C13449BR.showDescription, C13449BR.totalTime, 512, 640, 768, 896, 1024, 1152, CFTypes.kCFStringEncodingWindowsLatin1, CFTypes.kCFStringEncodingASCII, ReplayShareViewModel.SHARE_ASSET_HEIGHT, C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};

    /* JADX INFO: renamed from: d */
    public static final int[] f28508d = {8000, 16000, 32000, 64000, 128000, 22050, AudioVariantThreshold.TRACK_SAMPLE_THRESHOLD_LOSSLESS, 88200, 176400, 352800, 12000, 24000, AudioVariantThreshold.TRACK_SAMPLE_THRESHOLD_HI_RES_LOSSLESS, 96000, 192000, 384000};

    /* JADX INFO: renamed from: e */
    public static final int[] f28509e = {5, 8, 10, 12};

    /* JADX INFO: renamed from: f */
    public static final int[] f28510f = {6, 9, 12, 15};

    /* JADX INFO: renamed from: g */
    public static final int[] f28511g = {2, 4, 6, 8};

    /* JADX INFO: renamed from: h */
    public static final int[] f28512h = {9, 11, 13, 16};

    /* JADX INFO: renamed from: i */
    public static final int[] f28513i = {5, 8, 10, 12};

    /* JADX INFO: renamed from: Z3.m$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final String f28514a;

        /* JADX INFO: renamed from: b */
        public final int f28515b;

        /* JADX INFO: renamed from: c */
        public final int f28516c;

        public a(int i10, long j10, String str, int i11, int i12) {
            this.f28514a = str;
            this.f28516c = i10;
            this.f28515b = i11;
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0060  */
    /* JADX WARN: Code duplicated, block: B:17:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static int m10735a(byte[] bArr) {
        int i10;
        byte b10;
        int i11;
        int i12;
        byte b11;
        boolean z10 = false;
        byte b12 = bArr[0];
        if (b12 != -2) {
            if (b12 == -1) {
                i12 = ((bArr[7] & 3) << 12) | ((bArr[6] & 255) << 4);
                b11 = bArr[9];
            } else if (b12 != 31) {
                i10 = ((bArr[5] & 3) << 12) | ((bArr[6] & 255) << 4);
                b10 = bArr[7];
            } else {
                i12 = ((bArr[6] & 3) << 12) | ((bArr[7] & 255) << 4);
                b11 = bArr[8];
            }
            i11 = (((b11 & 60) >> 2) | i12) + 1;
            z10 = true;
            if (z10) {
                return (i11 * 16) / 14;
            }
            return i11;
        }
        i10 = ((bArr[4] & 3) << 12) | ((bArr[7] & 255) << 4);
        b10 = bArr[6];
        i11 = (((b10 & 240) >> 4) | i10) + 1;
        if (z10) {
            return (i11 * 16) / 14;
        }
        return i11;
    }

    /* JADX INFO: renamed from: b */
    public static int m10736b(int i10) {
        if (i10 == 2147385345 || i10 == -25230976 || i10 == 536864768 || i10 == -14745368) {
            return 1;
        }
        if (i10 == 1683496997 || i10 == 622876772) {
            return 2;
        }
        if (i10 == 1078008818 || i10 == -233094848) {
            return 3;
        }
        return (i10 == 1908687592 || i10 == -398277519) ? 4 : 0;
    }

    /* JADX INFO: renamed from: c */
    public static C0495I m10737c(byte[] bArr) {
        byte b10 = bArr[0];
        if (b10 == 127 || b10 == 100 || b10 == 64 || b10 == 113) {
            return new C0495I(bArr, bArr.length);
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        byte b11 = bArrCopyOf[0];
        if (b11 == -2 || b11 == -1 || b11 == 37 || b11 == -14 || b11 == -24) {
            for (int i10 = 0; i10 < bArrCopyOf.length - 1; i10 += 2) {
                byte b12 = bArrCopyOf[i10];
                int i11 = i10 + 1;
                bArrCopyOf[i10] = bArrCopyOf[i11];
                bArrCopyOf[i11] = b12;
            }
        }
        C0495I c0495i = new C0495I(bArrCopyOf, bArrCopyOf.length);
        if (bArrCopyOf[0] == 31) {
            C0495I c0495i2 = new C0495I(bArrCopyOf, bArrCopyOf.length);
            while (c0495i2.m850b() >= 16) {
                c0495i2.m863o(2);
                int iM855g = c0495i2.m855g(14) & 16383;
                int iMin = Math.min(8 - c0495i.f1625c, 14);
                int i12 = c0495i.f1625c;
                int i13 = (8 - i12) - iMin;
                byte[] bArr2 = c0495i.f1623a;
                int i14 = c0495i.f1624b;
                byte b13 = (byte) (((65280 >> i12) | ((1 << i13) - 1)) & bArr2[i14]);
                bArr2[i14] = b13;
                int i15 = 14 - iMin;
                bArr2[i14] = (byte) (b13 | ((iM855g >>> i15) << i13));
                int i16 = i14 + 1;
                while (i15 > 8) {
                    c0495i.f1623a[i16] = (byte) (iM855g >>> (i15 - 8));
                    i15 -= 8;
                    i16++;
                }
                int i17 = 8 - i15;
                byte[] bArr3 = c0495i.f1623a;
                byte b14 = (byte) (bArr3[i16] & ((1 << i17) - 1));
                bArr3[i16] = b14;
                bArr3[i16] = (byte) (((iM855g & ((1 << i15) - 1)) << i17) | b14);
                c0495i.m863o(14);
                c0495i.m849a();
            }
        }
        c0495i.m860l(bArrCopyOf, bArrCopyOf.length);
        return c0495i;
    }

    /* JADX INFO: renamed from: d */
    public static int m10738d(C0495I c0495i, int[] iArr) {
        int i10 = 0;
        for (int i11 = 0; i11 < 3 && c0495i.m854f(); i11++) {
            i10++;
        }
        int i12 = 0;
        for (int i13 = 0; i13 < i10; i13++) {
            i12 += 1 << iArr[i13];
        }
        return c0495i.m855g(iArr[i10]) + i12;
    }
}
