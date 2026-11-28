package p354r4;

import Z3.C2802j;
import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long[] f74817d = {128, 64, 32, 16, 8, 4, 2, 1};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f74818a = new byte[8];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f74819b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f74820c;

    public static long a(byte[] bArr, int i10, boolean z10) {
        long j10 = ((long) bArr[0]) & 255;
        if (z10) {
            j10 &= ~f74817d[i10 - 1];
        }
        for (int i11 = 1; i11 < i10; i11++) {
            j10 = (j10 << 8) | (((long) bArr[i11]) & 255);
        }
        return j10;
    }

    public static int b(int i10) {
        for (int i11 = 0; i11 < 8; i11++) {
            if ((f74817d[i11] & ((long) i10)) != 0) {
                return i11 + 1;
            }
        }
        return -1;
    }

    public final long c(C2802j c2802j, boolean z10, boolean z11, int i10) throws IOException {
        int i11 = this.f74819b;
        byte[] bArr = this.f74818a;
        if (i11 == 0) {
            if (!c2802j.readFully(bArr, 0, 1, z10)) {
                return -1L;
            }
            int iB = b(bArr[0] & 255);
            this.f74820c = iB;
            if (iB == -1) {
                throw new IllegalStateException("No valid varint length mask found");
            }
            this.f74819b = 1;
        }
        int i12 = this.f74820c;
        if (i12 > i10) {
            this.f74819b = 0;
            return -2L;
        }
        if (i12 != 1) {
            c2802j.readFully(bArr, 1, i12 - 1, false);
        }
        this.f74819b = 0;
        return a(bArr, this.f74820c, z11);
    }
}
