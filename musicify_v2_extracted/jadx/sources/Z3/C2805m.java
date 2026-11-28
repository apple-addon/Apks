package Z3;

import com.apple.android.mediaservices.javanative.common.CFTypes;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.player.AudioVariantThreshold;
import com.apple.android.music.replayinapp.ReplayShareViewModel;
import java.util.Arrays;

/* JADX INFO: renamed from: Z3.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2805m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f28108a = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f28109b = {-1, 8000, 16000, 32000, -1, -1, 11025, 22050, AudioVariantThreshold.TRACK_SAMPLE_THRESHOLD_LOSSLESS, -1, -1, 12000, 24000, AudioVariantThreshold.TRACK_SAMPLE_THRESHOLD_HI_RES_LOSSLESS, -1, -1};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f28110c = {64, 112, 128, 192, 224, 256, BR.showDescription, BR.totalTime, 512, 640, 768, 896, 1024, 1152, CFTypes.kCFStringEncodingWindowsLatin1, CFTypes.kCFStringEncodingASCII, ReplayShareViewModel.SHARE_ASSET_HEIGHT, com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f28111d = {8000, 16000, 32000, 64000, 128000, 22050, AudioVariantThreshold.TRACK_SAMPLE_THRESHOLD_LOSSLESS, 88200, 176400, 352800, 12000, 24000, AudioVariantThreshold.TRACK_SAMPLE_THRESHOLD_HI_RES_LOSSLESS, 96000, 192000, 384000};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f28112e = {5, 8, 10, 12};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f28113f = {6, 9, 12, 15};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int[] f28114g = {2, 4, 6, 8};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int[] f28115h = {9, 11, 13, 16};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f28116i = {5, 8, 10, 12};

    /* JADX INFO: renamed from: Z3.m$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f28117a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f28118b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f28119c;

        public a(int i10, long j10, String str, int i11, int i12) {
            this.f28117a = str;
            this.f28119c = i10;
            this.f28118b = i11;
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0060  */
    /* JADX WARN: Code duplicated, block: B:17:? A[RETURN, SYNTHETIC] */
    public static int a(byte[] bArr) {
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

    public static int b(int i10) {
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

    public static C3.I c(byte[] bArr) {
        byte b10 = bArr[0];
        if (b10 == 127 || b10 == 100 || b10 == 64 || b10 == 113) {
            return new C3.I(bArr, bArr.length);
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
        C3.I i12 = new C3.I(bArrCopyOf, bArrCopyOf.length);
        if (bArrCopyOf[0] == 31) {
            C3.I i13 = new C3.I(bArrCopyOf, bArrCopyOf.length);
            while (i13.b() >= 16) {
                i13.o(2);
                int iG = i13.g(14) & 16383;
                int iMin = Math.min(8 - i12.f1632c, 14);
                int i14 = i12.f1632c;
                int i15 = (8 - i14) - iMin;
                byte[] bArr2 = i12.f1630a;
                int i16 = i12.f1631b;
                byte b13 = (byte) (((65280 >> i14) | ((1 << i15) - 1)) & bArr2[i16]);
                bArr2[i16] = b13;
                int i17 = 14 - iMin;
                bArr2[i16] = (byte) (b13 | ((iG >>> i17) << i15));
                int i18 = i16 + 1;
                while (i17 > 8) {
                    i12.f1630a[i18] = (byte) (iG >>> (i17 - 8));
                    i17 -= 8;
                    i18++;
                }
                int i19 = 8 - i17;
                byte[] bArr3 = i12.f1630a;
                byte b14 = (byte) (bArr3[i18] & ((1 << i19) - 1));
                bArr3[i18] = b14;
                bArr3[i18] = (byte) (((iG & ((1 << i17) - 1)) << i19) | b14);
                i12.o(14);
                i12.a();
            }
        }
        i12.l(bArrCopyOf, bArrCopyOf.length);
        return i12;
    }

    public static int d(C3.I i10, int[] iArr) {
        int i11 = 0;
        for (int i12 = 0; i12 < 3 && i10.f(); i12++) {
            i11++;
        }
        int i13 = 0;
        for (int i14 = 0; i14 < i11; i14++) {
            i13 += 1 << iArr[i14];
        }
        return i10.g(iArr[i11]) + i13;
    }
}
