package p521Z3;

import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.player.AudioVariantThreshold;
import com.google.android.exoplayer2.util.MimeTypes;
import p195J3.C2454F;

/* JADX INFO: renamed from: Z3.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8174D {

    /* JADX INFO: renamed from: a */
    public static final String[] f28356a = {MimeTypes.AUDIO_MPEG_L1, MimeTypes.AUDIO_MPEG_L2, MimeTypes.AUDIO_MPEG};

    /* JADX INFO: renamed from: b */
    public static final int[] f28357b = {AudioVariantThreshold.TRACK_SAMPLE_THRESHOLD_LOSSLESS, AudioVariantThreshold.TRACK_SAMPLE_THRESHOLD_HI_RES_LOSSLESS, 32000};

    /* JADX INFO: renamed from: c */
    public static final int[] f28358c = {32000, 64000, 96000, 128000, 160000, 192000, 224000, AudioVariantThreshold.TRACK_BITRATE_THRESHOLD_HIGH_QUALITY, 288000, 320000, 352000, 384000, 416000, 448000};

    /* JADX INFO: renamed from: d */
    public static final int[] f28359d = {32000, AudioVariantThreshold.TRACK_SAMPLE_THRESHOLD_HI_RES_LOSSLESS, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 176000, 192000, 224000, AudioVariantThreshold.TRACK_BITRATE_THRESHOLD_HIGH_QUALITY};

    /* JADX INFO: renamed from: e */
    public static final int[] f28360e = {32000, AudioVariantThreshold.TRACK_SAMPLE_THRESHOLD_HI_RES_LOSSLESS, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, AudioVariantThreshold.TRACK_BITRATE_THRESHOLD_HIGH_QUALITY, 320000, 384000};

    /* JADX INFO: renamed from: f */
    public static final int[] f28361f = {32000, 40000, AudioVariantThreshold.TRACK_SAMPLE_THRESHOLD_HI_RES_LOSSLESS, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, AudioVariantThreshold.TRACK_BITRATE_THRESHOLD_HIGH_QUALITY, 320000};

    /* JADX INFO: renamed from: g */
    public static final int[] f28362g = {8000, 16000, 24000, 32000, 40000, AudioVariantThreshold.TRACK_SAMPLE_THRESHOLD_HI_RES_LOSSLESS, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000};

    /* JADX INFO: renamed from: Z3.D$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public int f28363a;

        /* JADX INFO: renamed from: b */
        public String f28364b;

        /* JADX INFO: renamed from: c */
        public int f28365c;

        /* JADX INFO: renamed from: d */
        public int f28366d;

        /* JADX INFO: renamed from: e */
        public int f28367e;

        /* JADX INFO: renamed from: f */
        public int f28368f;

        /* JADX INFO: renamed from: g */
        public int f28369g;

        /* JADX INFO: renamed from: a */
        public final boolean m10695a(int i10) {
            int i11;
            int i12;
            int i13;
            int i14;
            if (!((i10 & (-2097152)) == -2097152) || (i11 = (i10 >>> 19) & 3) == 1 || (i12 = (i10 >>> 17) & 3) == 0 || (i13 = (i10 >>> 12) & 15) == 0 || i13 == 15 || (i14 = (i10 >>> 10) & 3) == 3) {
                return false;
            }
            this.f28363a = i11;
            this.f28364b = C8174D.f28356a[3 - i12];
            int i15 = C8174D.f28357b[i14];
            this.f28366d = i15;
            if (i11 == 2) {
                this.f28366d = i15 / 2;
            } else if (i11 == 0) {
                this.f28366d = i15 / 4;
            }
            int i16 = (i10 >>> 9) & 1;
            int i17 = 1152;
            if (i12 != 1) {
                if (i12 != 2) {
                    if (i12 != 3) {
                        throw new IllegalArgumentException();
                    }
                    i17 = C13449BR.showDescription;
                }
            } else if (i11 != 3) {
                i17 = 576;
            }
            this.f28369g = i17;
            if (i12 == 3) {
                int i18 = i11 == 3 ? C8174D.f28358c[i13 - 1] : C8174D.f28359d[i13 - 1];
                this.f28368f = i18;
                this.f28365c = (((i18 * 12) / this.f28366d) + i16) * 4;
            } else {
                if (i11 == 3) {
                    int i19 = i12 == 2 ? C8174D.f28360e[i13 - 1] : C8174D.f28361f[i13 - 1];
                    this.f28368f = i19;
                    this.f28365c = ((i19 * 144) / this.f28366d) + i16;
                } else {
                    int i20 = C8174D.f28362g[i13 - 1];
                    this.f28368f = i20;
                    this.f28365c = (((i12 == 1 ? 72 : 144) * i20) / this.f28366d) + i16;
                }
            }
            this.f28367e = ((i10 >> 6) & 3) == 3 ? 1 : 2;
            return true;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m10694a(int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        if (!((i10 & (-2097152)) == -2097152) || (i11 = (i10 >>> 19) & 3) == 1 || (i12 = (i10 >>> 17) & 3) == 0 || (i13 = (i10 >>> 12) & 15) == 0 || i13 == 15 || (i14 = (i10 >>> 10) & 3) == 3) {
            return -1;
        }
        int i16 = f28357b[i14];
        if (i11 == 2) {
            i16 /= 2;
        } else if (i11 == 0) {
            i16 /= 4;
        }
        int i17 = (i10 >>> 9) & 1;
        if (i12 == 3) {
            return ((((i11 == 3 ? f28358c[i13 - 1] : f28359d[i13 - 1]) * 12) / i16) + i17) * 4;
        }
        if (i11 == 3) {
            i15 = i12 == 2 ? f28360e[i13 - 1] : f28361f[i13 - 1];
        } else {
            i15 = f28362g[i13 - 1];
        }
        if (i11 == 3) {
            return C2454F.m3863a(i15, 144, i16, i17);
        }
        return C2454F.m3863a(i12 == 1 ? 72 : 144, i15, i16, i17);
    }
}
