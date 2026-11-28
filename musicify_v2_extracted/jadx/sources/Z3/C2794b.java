package Z3;

import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.player.AudioVariantThreshold;

/* JADX INFO: renamed from: Z3.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2794b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f28024a = {1, 2, 3, 6};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f28025b = {AudioVariantThreshold.TRACK_SAMPLE_THRESHOLD_HI_RES_LOSSLESS, AudioVariantThreshold.TRACK_SAMPLE_THRESHOLD_LOSSLESS, 32000};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f28026c = {24000, 22050, 16000};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f28027d = {2, 1, 2, 3, 3, 4, 4, 5};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f28028e = {32, 40, 48, 56, 64, 80, 96, 112, 128, BR.hasVariation, 192, 224, 256, 320, BR.showDescription, BR.totalTime, 512, 576, 640};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f28029f = {69, 87, 104, 121, BR.extendGradientColor, BR.hideSeparator, BR.isButtonEnabled, BR.isPlayerVisible, BR.lyrics, BR.querySummarizationText, BR.stationTitle, 487, 557, 696, 835, 975, 1114, 1253, 1393};

    public static int a(int i10, int i11) {
        int i12 = i11 / 2;
        if (i10 < 0 || i10 >= 3 || i11 < 0 || i12 >= 19) {
            return -1;
        }
        int i13 = f28025b[i10];
        if (i13 == 44100) {
            return ((i11 % 2) + f28029f[i12]) * 2;
        }
        int i14 = f28028e[i12];
        return i13 == 32000 ? i14 * 6 : i14 * 4;
    }
}
