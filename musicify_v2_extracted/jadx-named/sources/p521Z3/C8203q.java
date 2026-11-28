package p521Z3;

import com.apple.android.music.playback.player.AudioVariantThreshold;
import p987z3.C25701B;

/* JADX INFO: renamed from: Z3.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8203q {
    /* JADX INFO: renamed from: a */
    public static void m10741a(String str, boolean z10) throws C25701B {
        if (!z10) {
            throw C25701B.m32071a(null, str);
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m10742b(int i10) {
        if (i10 == 20) {
            return 63750;
        }
        if (i10 == 30) {
            return 2250000;
        }
        switch (i10) {
            case 5:
                return 80000;
            case 6:
                return 768000;
            case 7:
                return 192000;
            case 8:
                return 2250000;
            case 9:
                return 40000;
            case 10:
                return 100000;
            case 11:
                return 16000;
            case 12:
                return 7000;
            default:
                switch (i10) {
                    case 14:
                        return 3062500;
                    case 15:
                        return 8000;
                    case 16:
                        return AudioVariantThreshold.TRACK_BITRATE_THRESHOLD_HIGH_QUALITY;
                    case 17:
                        return 336000;
                    case 18:
                        return 768000;
                    default:
                        return -2147483647;
                }
        }
    }
}
