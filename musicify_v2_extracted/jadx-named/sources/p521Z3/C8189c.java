package p521Z3;

import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.replayinapp.ReplayShareViewModel;
import com.google.android.exoplayer2.C16311C;
import p047C3.C0495I;
import p047C3.C0497K;
import p987z3.C25701B;

/* JADX INFO: renamed from: Z3.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8189c {

    /* JADX INFO: renamed from: a */
    public static final int[] f28426a = {2002, 2000, ReplayShareViewModel.SHARE_ASSET_HEIGHT, 1601, 1600, 1001, ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE, 960, 800, 800, 480, C13449BR.sidePadding, C13449BR.sidePadding, C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY};

    /* JADX INFO: renamed from: Z3.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public boolean f28427a;

        /* JADX INFO: renamed from: b */
        public int f28428b;

        /* JADX INFO: renamed from: c */
        public int f28429c;

        /* JADX INFO: renamed from: d */
        public boolean f28430d;

        /* JADX INFO: renamed from: e */
        public int f28431e;

        /* JADX INFO: renamed from: f */
        public int f28432f;

        /* JADX INFO: renamed from: g */
        public int f28433g;
    }

    /* JADX INFO: renamed from: Z3.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final int f28434a;

        /* JADX INFO: renamed from: b */
        public final int f28435b;

        /* JADX INFO: renamed from: c */
        public final int f28436c;

        public b(int i10, int i11, int i12) {
            this.f28434a = i10;
            this.f28435b = i11;
            this.f28436c = i12;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m10711a(int i10, C0497K c0497k) {
        c0497k.m880K(7);
        byte[] bArr = c0497k.f1631a;
        bArr[0] = -84;
        bArr[1] = 64;
        bArr[2] = -1;
        bArr[3] = -1;
        bArr[4] = (byte) ((i10 >> 16) & 255);
        bArr[5] = (byte) ((i10 >> 8) & 255);
        bArr[6] = (byte) (i10 & 255);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0083  */
    /* JADX WARN: Code duplicated, block: B:44:0x008b  */
    /* JADX WARN: Code duplicated, block: B:47:0x0090  */
    /* JADX INFO: renamed from: b */
    public static b m10712b(C0495I c0495i) {
        int i10;
        int i11;
        int iM855g = c0495i.m855g(16);
        int iM855g2 = c0495i.m855g(16);
        if (iM855g2 == 65535) {
            iM855g2 = c0495i.m855g(24);
            i10 = 7;
        } else {
            i10 = 4;
        }
        int i12 = iM855g2 + i10;
        if (iM855g == 44097) {
            i12 += 2;
        }
        if (c0495i.m855g(2) == 3) {
            do {
                c0495i.m855g(2);
            } while (c0495i.m854f());
        }
        int iM855g3 = c0495i.m855g(10);
        if (c0495i.m854f() && c0495i.m855g(3) > 0) {
            c0495i.m863o(2);
        }
        int i13 = c0495i.m854f() ? 48000 : 44100;
        int iM855g4 = c0495i.m855g(4);
        int[] iArr = f28426a;
        if (i13 == 44100 && iM855g4 == 13) {
            i11 = iArr[iM855g4];
        } else if (i13 != 48000 || iM855g4 >= 14) {
            i11 = 0;
        } else {
            int i14 = iArr[iM855g4];
            int i15 = iM855g3 % 5;
            if (i15 == 1) {
                if (iM855g4 != 3 || iM855g4 == 8) {
                    i11 = i14 + 1;
                } else {
                    i11 = i14;
                }
            } else if (i15 != 2) {
                if (i15 == 3) {
                    if (iM855g4 != 3) {
                    }
                    i11 = i14 + 1;
                } else if (i15 == 4 && (iM855g4 == 3 || iM855g4 == 8 || iM855g4 == 11)) {
                    i11 = i14 + 1;
                } else {
                    i11 = i14;
                }
            } else if (iM855g4 == 8 || iM855g4 == 11) {
                i11 = i14 + 1;
            } else {
                i11 = i14;
            }
        }
        return new b(i13, i12, i11);
    }

    /* JADX INFO: renamed from: c */
    public static void m10713c(C0495I c0495i, a aVar) throws C25701B {
        int iM855g = c0495i.m855g(5);
        c0495i.m863o(2);
        if (c0495i.m854f()) {
            c0495i.m863o(5);
        }
        if (iM855g >= 7 && iM855g <= 10) {
            c0495i.m862n();
        }
        if (c0495i.m854f()) {
            int iM855g2 = c0495i.m855g(3);
            if (aVar.f28428b == -1 && iM855g >= 0 && iM855g <= 15 && (iM855g2 == 0 || iM855g2 == 1)) {
                aVar.f28428b = iM855g;
            }
            if (c0495i.m854f()) {
                m10715e(c0495i);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m10714d(C0495I c0495i, a aVar) throws C25701B {
        c0495i.m863o(2);
        boolean zM854f = c0495i.m854f();
        int iM855g = c0495i.m855g(8);
        for (int i10 = 0; i10 < iM855g; i10++) {
            c0495i.m863o(2);
            if (c0495i.m854f()) {
                c0495i.m863o(5);
            }
            if (zM854f) {
                c0495i.m863o(24);
            } else {
                if (c0495i.m854f()) {
                    if (!c0495i.m854f()) {
                        c0495i.m863o(4);
                    }
                    aVar.f28429c = c0495i.m855g(6) + 1;
                }
                c0495i.m863o(4);
            }
        }
        if (c0495i.m854f()) {
            c0495i.m863o(3);
            if (c0495i.m854f()) {
                m10715e(c0495i);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m10715e(C0495I c0495i) throws C25701B {
        int iM855g = c0495i.m855g(6);
        if (iM855g < 2 || iM855g > 42) {
            throw C25701B.m32073c(String.format("Invalid language tag bytes number: %d. Must be between 2 and 42.", Integer.valueOf(iM855g)));
        }
        c0495i.m863o(iM855g * 8);
    }
}
