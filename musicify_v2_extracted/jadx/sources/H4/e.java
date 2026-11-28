package H4;

import C3.C1005x;
import C3.K;
import Z3.C2802j;
import java.io.IOException;
import p509z3.B;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f6121a = {0, 0, 0, 0, 16, 0, -128, 0, 0, -86, 0, 56, -101, 113};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f6122b = {0, 0, 33, 7, -45, 17, -122, 68, -56, -63, -54, 0, 0, 0};

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f6123a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f6124b;

        public a(int i10, long j10) {
            this.f6123a = i10;
            this.f6124b = j10;
        }

        public static a a(C2802j c2802j, K k10) throws IOException {
            c2802j.peekFully(k10.f1638a, 0, 8, false);
            k10.N(0);
            return new a(k10.m(), k10.r());
        }
    }

    public static boolean a(C2802j c2802j) throws IOException {
        K k10 = new K(8);
        int i10 = a.a(c2802j, k10).f6123a;
        if (i10 != 1380533830 && i10 != 1380333108) {
            return false;
        }
        c2802j.peekFully(k10.f1638a, 0, 4, false);
        k10.N(0);
        int iM = k10.m();
        if (iM == 1463899717) {
            return true;
        }
        C1005x.d("Unsupported form type: " + iM);
        return false;
    }

    public static a b(int i10, C2802j c2802j, K k10) throws IOException {
        a aVarA = a.a(c2802j, k10);
        while (true) {
            int i11 = aVarA.f6123a;
            if (i11 == i10) {
                return aVarA;
            }
            A3.f.f(i11, "Ignoring unknown WAV chunk: ");
            long j10 = aVarA.f6124b;
            long j11 = 8 + j10;
            if (j10 % 2 != 0) {
                j11 = 9 + j10;
            }
            if (j11 > 2147483647L) {
                throw B.c("Chunk is too large (~2GB+) to skip; id: " + i11);
            }
            c2802j.h((int) j11, false);
            aVarA = a.a(c2802j, k10);
        }
    }
}
