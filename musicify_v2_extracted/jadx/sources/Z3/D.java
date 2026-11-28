package Z3;

import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.player.AudioVariantThreshold;
import com.google.android.exoplayer2.util.MimeTypes;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f27960a = {MimeTypes.AUDIO_MPEG_L1, MimeTypes.AUDIO_MPEG_L2, MimeTypes.AUDIO_MPEG};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f27961b = {AudioVariantThreshold.TRACK_SAMPLE_THRESHOLD_LOSSLESS, AudioVariantThreshold.TRACK_SAMPLE_THRESHOLD_HI_RES_LOSSLESS, 32000};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f27962c = {32000, 64000, 96000, 128000, 160000, 192000, 224000, AudioVariantThreshold.TRACK_BITRATE_THRESHOLD_HIGH_QUALITY, 288000, 320000, 352000, 384000, 416000, 448000};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f27963d = {32000, AudioVariantThreshold.TRACK_SAMPLE_THRESHOLD_HI_RES_LOSSLESS, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 176000, 192000, 224000, AudioVariantThreshold.TRACK_BITRATE_THRESHOLD_HIGH_QUALITY};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f27964e = {32000, AudioVariantThreshold.TRACK_SAMPLE_THRESHOLD_HI_RES_LOSSLESS, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, AudioVariantThreshold.TRACK_BITRATE_THRESHOLD_HIGH_QUALITY, 320000, 384000};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f27965f = {32000, 40000, AudioVariantThreshold.TRACK_SAMPLE_THRESHOLD_HI_RES_LOSSLESS, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, AudioVariantThreshold.TRACK_BITRATE_THRESHOLD_HIGH_QUALITY, 320000};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int[] f27966g = {8000, 16000, 24000, 32000, 40000, AudioVariantThreshold.TRACK_SAMPLE_THRESHOLD_HI_RES_LOSSLESS, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000};

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f27967a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f27968b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f27969c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f27970d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f27971e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f27972f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f27973g;

        public final boolean a(int i10) {
            int i11;
            int i12;
            int i13;
            int i14;
            if (!((i10 & (-2097152)) == -2097152) || (i11 = (i10 >>> 19) & 3) == 1 || (i12 = (i10 >>> 17) & 3) == 0 || (i13 = (i10 >>> 12) & 15) == 0 || i13 == 15 || (i14 = (i10 >>> 10) & 3) == 3) {
                return false;
            }
            this.f27967a = i11;
            this.f27968b = D.f27960a[3 - i12];
            int i15 = D.f27961b[i14];
            this.f27970d = i15;
            if (i11 == 2) {
                this.f27970d = i15 / 2;
            } else if (i11 == 0) {
                this.f27970d = i15 / 4;
            }
            int i16 = (i10 >>> 9) & 1;
            int i17 = 1152;
            if (i12 != 1) {
                if (i12 != 2) {
                    if (i12 != 3) {
                        throw new IllegalArgumentException();
                    }
                    i17 = BR.showDescription;
                }
            } else if (i11 != 3) {
                i17 = 576;
            }
            this.f27973g = i17;
            if (i12 == 3) {
                int i18 = i11 == 3 ? D.f27962c[i13 - 1] : D.f27963d[i13 - 1];
                this.f27972f = i18;
                this.f27969c = (((i18 * 12) / this.f27970d) + i16) * 4;
            } else {
                if (i11 == 3) {
                    int i19 = i12 == 2 ? D.f27964e[i13 - 1] : D.f27965f[i13 - 1];
                    this.f27972f = i19;
                    this.f27969c = ((i19 * 144) / this.f27970d) + i16;
                } else {
                    int i20 = D.f27966g[i13 - 1];
                    this.f27972f = i20;
                    this.f27969c = (((i12 == 1 ? 72 : 144) * i20) / this.f27970d) + i16;
                }
            }
            this.f27971e = ((i10 >> 6) & 3) == 3 ? 1 : 2;
            return true;
        }
    }

    public static int a(int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        if (!((i10 & (-2097152)) == -2097152) || (i11 = (i10 >>> 19) & 3) == 1 || (i12 = (i10 >>> 17) & 3) == 0 || (i13 = (i10 >>> 12) & 15) == 0 || i13 == 15 || (i14 = (i10 >>> 10) & 3) == 3) {
            return -1;
        }
        int i16 = f27961b[i14];
        if (i11 == 2) {
            i16 /= 2;
        } else if (i11 == 0) {
            i16 /= 4;
        }
        int i17 = (i10 >>> 9) & 1;
        if (i12 == 3) {
            return ((((i11 == 3 ? f27962c[i13 - 1] : f27963d[i13 - 1]) * 12) / i16) + i17) * 4;
        }
        if (i11 == 3) {
            i15 = i12 == 2 ? f27964e[i13 - 1] : f27965f[i13 - 1];
        } else {
            i15 = f27966g[i13 - 1];
        }
        if (i11 == 3) {
            return J3.F.a(i15, 144, i16, i17);
        }
        return J3.F.a(i12 == 1 ? 72 : 144, i15, i16, i17);
    }
}
