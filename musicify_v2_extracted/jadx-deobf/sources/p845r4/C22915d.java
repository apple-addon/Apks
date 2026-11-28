package p845r4;

import java.io.IOException;
import p521Z3.C8196j;

/* JADX INFO: renamed from: r4.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C22915d {

    /* JADX INFO: renamed from: d */
    public static final long[] f76539d = {128, 64, 32, 16, 8, 4, 2, 1};

    /* JADX INFO: renamed from: a */
    public final byte[] f76540a = new byte[8];

    /* JADX INFO: renamed from: b */
    public int f76541b;

    /* JADX INFO: renamed from: c */
    public int f76542c;

    /* JADX INFO: renamed from: a */
    public static long m29254a(byte[] bArr, int i10, boolean z10) {
        long j10 = ((long) bArr[0]) & 255;
        if (z10) {
            j10 &= ~f76539d[i10 - 1];
        }
        for (int i11 = 1; i11 < i10; i11++) {
            j10 = (j10 << 8) | (((long) bArr[i11]) & 255);
        }
        return j10;
    }

    /* JADX INFO: renamed from: b */
    public static int m29255b(int i10) {
        for (int i11 = 0; i11 < 8; i11++) {
            if ((f76539d[i11] & ((long) i10)) != 0) {
                return i11 + 1;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: c */
    public final long m29256c(C8196j c8196j, boolean z10, boolean z11, int i10) throws IOException {
        int i11 = this.f76541b;
        byte[] bArr = this.f76540a;
        if (i11 == 0) {
            if (!c8196j.readFully(bArr, 0, 1, z10)) {
                return -1L;
            }
            int iM29255b = m29255b(bArr[0] & 255);
            this.f76542c = iM29255b;
            if (iM29255b == -1) {
                throw new IllegalStateException("No valid varint length mask found");
            }
            this.f76541b = 1;
        }
        int i12 = this.f76542c;
        if (i12 > i10) {
            this.f76541b = 0;
            return -2L;
        }
        if (i12 != 1) {
            c8196j.readFully(bArr, 1, i12 - 1, false);
        }
        this.f76541b = 0;
        return m29254a(bArr, this.f76542c, z11);
    }
}
