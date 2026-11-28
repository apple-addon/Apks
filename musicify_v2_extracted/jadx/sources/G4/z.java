package G4;

import C3.U;
import C3.d0;
import Z3.C2802j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f5010c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f5011d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f5012e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final U f5008a = new U(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f5013f = com.google.android.exoplayer2.C.TIME_UNSET;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f5014g = com.google.android.exoplayer2.C.TIME_UNSET;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f5015h = com.google.android.exoplayer2.C.TIME_UNSET;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3.K f5009b = new C3.K();

    public static int b(byte[] bArr, int i10) {
        return (bArr[i10 + 3] & 255) | ((bArr[i10] & 255) << 24) | ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10 + 2] & 255) << 8);
    }

    public static long c(C3.K k10) {
        int i10 = k10.f1639b;
        if (k10.a() < 9) {
            return com.google.android.exoplayer2.C.TIME_UNSET;
        }
        byte[] bArr = new byte[9];
        k10.k(bArr, 0, 9);
        k10.N(i10);
        byte b10 = bArr[0];
        if ((b10 & 196) == 68) {
            byte b11 = bArr[2];
            if ((b11 & 4) == 4) {
                byte b12 = bArr[4];
                if ((b12 & 4) == 4 && (bArr[5] & 1) == 1 && (bArr[8] & 3) == 3) {
                    long j10 = b10;
                    long j11 = b11;
                    return ((j11 & 3) << 13) | ((j10 & 3) << 28) | (((56 & j10) >> 3) << 30) | ((((long) bArr[1]) & 255) << 20) | (((j11 & 248) >> 3) << 15) | ((((long) bArr[3]) & 255) << 5) | ((((long) b12) & 248) >> 3);
                }
            }
        }
        return com.google.android.exoplayer2.C.TIME_UNSET;
    }

    public final void a(C2802j c2802j) {
        byte[] bArr = d0.f1725f;
        C3.K k10 = this.f5009b;
        k10.getClass();
        k10.L(bArr, bArr.length);
        this.f5010c = true;
        c2802j.f28094f = 0;
    }
}
