package p155H4;

import java.io.IOException;
import p003A3.C0051f;
import p047C3.C0497K;
import p047C3.C0550x;
import p521Z3.C8196j;
import p987z3.C25701B;

/* JADX INFO: renamed from: H4.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1897e {

    /* JADX INFO: renamed from: a */
    public static final byte[] f6173a = {0, 0, 0, 0, 16, 0, -128, 0, 0, -86, 0, 56, -101, 113};

    /* JADX INFO: renamed from: b */
    public static final byte[] f6174b = {0, 0, 33, 7, -45, 17, -122, 68, -56, -63, -54, 0, 0, 0};

    /* JADX INFO: renamed from: H4.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int f6175a;

        /* JADX INFO: renamed from: b */
        public final long f6176b;

        public a(int i10, long j10) {
            this.f6175a = i10;
            this.f6176b = j10;
        }

        /* JADX INFO: renamed from: a */
        public static a m3202a(C8196j c8196j, C0497K c0497k) throws IOException {
            c8196j.peekFully(c0497k.f1631a, 0, 8, false);
            c0497k.m883N(0);
            return new a(c0497k.m894m(), c0497k.m899r());
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m3200a(C8196j c8196j) throws IOException {
        C0497K c0497k = new C0497K(8);
        int i10 = a.m3202a(c8196j, c0497k).f6175a;
        if (i10 != 1380533830 && i10 != 1380333108) {
            return false;
        }
        c8196j.peekFully(c0497k.f1631a, 0, 4, false);
        c0497k.m883N(0);
        int iM894m = c0497k.m894m();
        if (iM894m == 1463899717) {
            return true;
        }
        C0550x.m1059d("Unsupported form type: " + iM894m);
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static a m3201b(int i10, C8196j c8196j, C0497K c0497k) throws IOException {
        a aVarM3202a = a.m3202a(c8196j, c0497k);
        while (true) {
            int i11 = aVarM3202a.f6175a;
            if (i11 == i10) {
                return aVarM3202a;
            }
            C0051f.m134f(i11, "Ignoring unknown WAV chunk: ");
            long j10 = aVarM3202a.f6176b;
            long j11 = 8 + j10;
            if (j10 % 2 != 0) {
                j11 = 9 + j10;
            }
            if (j11 > 2147483647L) {
                throw C25701B.m32073c("Chunk is too large (~2GB+) to skip; id: " + i11);
            }
            c8196j.m10730h((int) j11, false);
            aVarM3202a = a.m3202a(c8196j, c0497k);
        }
    }
}
