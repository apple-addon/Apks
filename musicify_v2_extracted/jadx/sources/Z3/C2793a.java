package Z3;

import C3.C1005x;
import com.apple.android.music.playback.player.AudioVariantThreshold;

/* JADX INFO: renamed from: Z3.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2793a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f28019a = {96000, 88200, 64000, AudioVariantThreshold.TRACK_SAMPLE_THRESHOLD_HI_RES_LOSSLESS, AudioVariantThreshold.TRACK_SAMPLE_THRESHOLD_LOSSLESS, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f28020b = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    /* JADX INFO: renamed from: Z3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0310a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f28021a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f28022b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f28023c;

        public C0310a(int i10, int i11, String str) {
            this.f28021a = i10;
            this.f28022b = i11;
            this.f28023c = str;
        }
    }

    public static int a(C3.I i10) throws p509z3.B {
        int iG = i10.g(4);
        if (iG == 15) {
            if (i10.b() >= 24) {
                return i10.g(24);
            }
            throw p509z3.B.a(null, "AAC header insufficient data");
        }
        if (iG < 13) {
            return f28019a[iG];
        }
        throw p509z3.B.a(null, "AAC header wrong Sampling Frequency Index");
    }

    public static C0310a b(C3.I i10, boolean z10) throws p509z3.B {
        int iG = i10.g(5);
        if (iG == 31) {
            iG = i10.g(6) + 32;
        }
        int iA = a(i10);
        int iG2 = i10.g(4);
        String strA = F9.c.a(iG, "mp4a.40.");
        if (iG == 5 || iG == 29) {
            iA = a(i10);
            int iG3 = i10.g(5);
            if (iG3 == 31) {
                iG3 = i10.g(6) + 32;
            }
            iG = iG3;
            if (iG == 22) {
                iG2 = i10.g(4);
            }
        }
        if (z10) {
            if (iG != 1 && iG != 2 && iG != 3 && iG != 4 && iG != 6 && iG != 7 && iG != 17) {
                switch (iG) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        break;
                    default:
                        throw p509z3.B.c("Unsupported audio object type: " + iG);
                }
            }
            if (i10.f()) {
                C1005x.g("Unexpected frameLengthFlag = 1");
            }
            if (i10.f()) {
                i10.o(14);
            }
            boolean zF = i10.f();
            if (iG2 == 0) {
                throw new UnsupportedOperationException();
            }
            if (iG == 6 || iG == 20) {
                i10.o(3);
            }
            if (zF) {
                if (iG == 22) {
                    i10.o(16);
                }
                if (iG == 17 || iG == 19 || iG == 20 || iG == 23) {
                    i10.o(3);
                }
                i10.o(1);
            }
            switch (iG) {
                case 17:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    int iG4 = i10.g(2);
                    if (iG4 == 2 || iG4 == 3) {
                        throw p509z3.B.c("Unsupported epConfig: " + iG4);
                    }
                    break;
            }
        }
        int i11 = f28020b[iG2];
        if (i11 != -1) {
            return new C0310a(iA, i11, strA);
        }
        throw p509z3.B.a(null, null);
    }
}
