package Z3;

import com.apple.android.music.playback.BR;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.replayinapp.ReplayShareViewModel;

/* JADX INFO: renamed from: Z3.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2795c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f28030a = {2002, 2000, ReplayShareViewModel.SHARE_ASSET_HEIGHT, 1601, 1600, 1001, ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE, 960, 800, 800, 480, BR.sidePadding, BR.sidePadding, com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY};

    /* JADX INFO: renamed from: Z3.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f28031a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f28032b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f28033c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f28034d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f28035e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f28036f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f28037g;
    }

    /* JADX INFO: renamed from: Z3.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f28038a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f28039b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f28040c;

        public b(int i10, int i11, int i12) {
            this.f28038a = i10;
            this.f28039b = i11;
            this.f28040c = i12;
        }
    }

    public static void a(int i10, C3.K k10) {
        k10.K(7);
        byte[] bArr = k10.f1638a;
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
    public static b b(C3.I i10) {
        int i11;
        int i12;
        int iG = i10.g(16);
        int iG2 = i10.g(16);
        if (iG2 == 65535) {
            iG2 = i10.g(24);
            i11 = 7;
        } else {
            i11 = 4;
        }
        int i13 = iG2 + i11;
        if (iG == 44097) {
            i13 += 2;
        }
        if (i10.g(2) == 3) {
            do {
                i10.g(2);
            } while (i10.f());
        }
        int iG3 = i10.g(10);
        if (i10.f() && i10.g(3) > 0) {
            i10.o(2);
        }
        int i14 = i10.f() ? 48000 : 44100;
        int iG4 = i10.g(4);
        int[] iArr = f28030a;
        if (i14 == 44100 && iG4 == 13) {
            i12 = iArr[iG4];
        } else if (i14 != 48000 || iG4 >= 14) {
            i12 = 0;
        } else {
            int i15 = iArr[iG4];
            int i16 = iG3 % 5;
            if (i16 == 1) {
                if (iG4 != 3 || iG4 == 8) {
                    i12 = i15 + 1;
                } else {
                    i12 = i15;
                }
            } else if (i16 != 2) {
                if (i16 == 3) {
                    if (iG4 != 3) {
                    }
                    i12 = i15 + 1;
                } else if (i16 == 4 && (iG4 == 3 || iG4 == 8 || iG4 == 11)) {
                    i12 = i15 + 1;
                } else {
                    i12 = i15;
                }
            } else if (iG4 == 8 || iG4 == 11) {
                i12 = i15 + 1;
            } else {
                i12 = i15;
            }
        }
        return new b(i14, i13, i12);
    }

    public static void c(C3.I i10, a aVar) throws p509z3.B {
        int iG = i10.g(5);
        i10.o(2);
        if (i10.f()) {
            i10.o(5);
        }
        if (iG >= 7 && iG <= 10) {
            i10.n();
        }
        if (i10.f()) {
            int iG2 = i10.g(3);
            if (aVar.f28032b == -1 && iG >= 0 && iG <= 15 && (iG2 == 0 || iG2 == 1)) {
                aVar.f28032b = iG;
            }
            if (i10.f()) {
                e(i10);
            }
        }
    }

    public static void d(C3.I i10, a aVar) throws p509z3.B {
        i10.o(2);
        boolean zF = i10.f();
        int iG = i10.g(8);
        for (int i11 = 0; i11 < iG; i11++) {
            i10.o(2);
            if (i10.f()) {
                i10.o(5);
            }
            if (zF) {
                i10.o(24);
            } else {
                if (i10.f()) {
                    if (!i10.f()) {
                        i10.o(4);
                    }
                    aVar.f28033c = i10.g(6) + 1;
                }
                i10.o(4);
            }
        }
        if (i10.f()) {
            i10.o(3);
            if (i10.f()) {
                e(i10);
            }
        }
    }

    public static void e(C3.I i10) throws p509z3.B {
        int iG = i10.g(6);
        if (iG < 2 || iG > 42) {
            throw p509z3.B.c(String.format("Invalid language tag bytes number: %d. Must be between 2 and 42.", Integer.valueOf(iG)));
        }
        i10.o(iG * 8);
    }
}
