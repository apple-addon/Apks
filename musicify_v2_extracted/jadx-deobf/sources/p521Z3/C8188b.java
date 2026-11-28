package p521Z3;

import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.player.AudioVariantThreshold;

/* JADX INFO: renamed from: Z3.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8188b {

    /* JADX INFO: renamed from: a */
    public static final int[] f28420a = {1, 2, 3, 6};

    /* JADX INFO: renamed from: b */
    public static final int[] f28421b = {AudioVariantThreshold.TRACK_SAMPLE_THRESHOLD_HI_RES_LOSSLESS, AudioVariantThreshold.TRACK_SAMPLE_THRESHOLD_LOSSLESS, 32000};

    /* JADX INFO: renamed from: c */
    public static final int[] f28422c = {24000, 22050, 16000};

    /* JADX INFO: renamed from: d */
    public static final int[] f28423d = {2, 1, 2, 3, 3, 4, 4, 5};

    /* JADX INFO: renamed from: e */
    public static final int[] f28424e = {32, 40, 48, 56, 64, 80, 96, 112, 128, C13449BR.hasVariation, 192, 224, 256, 320, C13449BR.showDescription, C13449BR.totalTime, 512, 576, 640};

    /* JADX INFO: renamed from: f */
    public static final int[] f28425f = {69, 87, 104, 121, C13449BR.extendGradientColor, C13449BR.hideSeparator, C13449BR.isButtonEnabled, C13449BR.isPlayerVisible, C13449BR.lyrics, C13449BR.querySummarizationText, C13449BR.stationTitle, 487, 557, 696, 835, 975, 1114, 1253, 1393};

    /* JADX INFO: renamed from: a */
    public static int m10710a(int i10, int i11) {
        int i12 = i11 / 2;
        if (i10 < 0 || i10 >= 3 || i11 < 0 || i12 >= 19) {
            return -1;
        }
        int i13 = f28421b[i10];
        if (i13 == 44100) {
            return ((i11 % 2) + f28425f[i12]) * 2;
        }
        int i14 = f28424e[i12];
        return i13 == 32000 ? i14 * 6 : i14 * 4;
    }
}
