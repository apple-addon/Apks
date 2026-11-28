package J8;

import com.apple.android.music.playback.model.AudioQuality;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f9294a;

    static {
        int[] iArr = new int[AudioQuality.values().length];
        try {
            iArr[AudioQuality.HIGH_EFFICIENCY.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[AudioQuality.HIGH_QUALITY.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[AudioQuality.LOSSLESS.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[AudioQuality.HIGH_RES_LOSSLESS.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[AudioQuality.DOLBY_ATMOS.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[AudioQuality.DOLBY_AUDIO.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[AudioQuality.NONE.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        f9294a = iArr;
    }
}
