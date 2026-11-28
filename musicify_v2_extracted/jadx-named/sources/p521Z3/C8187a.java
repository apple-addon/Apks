package p521Z3;

import com.apple.android.music.playback.player.AudioVariantThreshold;
import p047C3.C0495I;
import p047C3.C0550x;
import p118F9.C1357c;
import p987z3.C25701B;

/* JADX INFO: renamed from: Z3.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8187a {

    /* JADX INFO: renamed from: a */
    public static final int[] f28415a = {96000, 88200, 64000, AudioVariantThreshold.TRACK_SAMPLE_THRESHOLD_HI_RES_LOSSLESS, AudioVariantThreshold.TRACK_SAMPLE_THRESHOLD_LOSSLESS, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350};

    /* JADX INFO: renamed from: b */
    public static final int[] f28416b = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    /* JADX INFO: renamed from: Z3.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int f28417a;

        /* JADX INFO: renamed from: b */
        public final int f28418b;

        /* JADX INFO: renamed from: c */
        public final String f28419c;

        public a(int i10, int i11, String str) {
            this.f28417a = i10;
            this.f28418b = i11;
            this.f28419c = str;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m10708a(C0495I c0495i) throws C25701B {
        int iM855g = c0495i.m855g(4);
        if (iM855g == 15) {
            if (c0495i.m850b() >= 24) {
                return c0495i.m855g(24);
            }
            throw C25701B.m32071a(null, "AAC header insufficient data");
        }
        if (iM855g < 13) {
            return f28415a[iM855g];
        }
        throw C25701B.m32071a(null, "AAC header wrong Sampling Frequency Index");
    }

    /* JADX INFO: renamed from: b */
    public static a m10709b(C0495I c0495i, boolean z10) throws C25701B {
        int iM855g = c0495i.m855g(5);
        if (iM855g == 31) {
            iM855g = c0495i.m855g(6) + 32;
        }
        int iM10708a = m10708a(c0495i);
        int iM855g2 = c0495i.m855g(4);
        String strM2282a = C1357c.m2282a(iM855g, "mp4a.40.");
        if (iM855g == 5 || iM855g == 29) {
            iM10708a = m10708a(c0495i);
            int iM855g3 = c0495i.m855g(5);
            if (iM855g3 == 31) {
                iM855g3 = c0495i.m855g(6) + 32;
            }
            iM855g = iM855g3;
            if (iM855g == 22) {
                iM855g2 = c0495i.m855g(4);
            }
        }
        if (z10) {
            if (iM855g != 1 && iM855g != 2 && iM855g != 3 && iM855g != 4 && iM855g != 6 && iM855g != 7 && iM855g != 17) {
                switch (iM855g) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        break;
                    default:
                        throw C25701B.m32073c("Unsupported audio object type: " + iM855g);
                }
            }
            if (c0495i.m854f()) {
                C0550x.m1062g("Unexpected frameLengthFlag = 1");
            }
            if (c0495i.m854f()) {
                c0495i.m863o(14);
            }
            boolean zM854f = c0495i.m854f();
            if (iM855g2 == 0) {
                throw new UnsupportedOperationException();
            }
            if (iM855g == 6 || iM855g == 20) {
                c0495i.m863o(3);
            }
            if (zM854f) {
                if (iM855g == 22) {
                    c0495i.m863o(16);
                }
                if (iM855g == 17 || iM855g == 19 || iM855g == 20 || iM855g == 23) {
                    c0495i.m863o(3);
                }
                c0495i.m863o(1);
            }
            switch (iM855g) {
                case 17:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    int iM855g4 = c0495i.m855g(2);
                    if (iM855g4 == 2 || iM855g4 == 3) {
                        throw C25701B.m32073c("Unsupported epConfig: " + iM855g4);
                    }
                    break;
            }
        }
        int i10 = f28416b[iM855g2];
        if (i10 != -1) {
            return new a(iM10708a, i10, strM2282a);
        }
        throw C25701B.m32071a(null, null);
    }
}
