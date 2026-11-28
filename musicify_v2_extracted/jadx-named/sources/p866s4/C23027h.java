package p866s4;

import p047C3.C0519d0;
import p521Z3.C8177G;
import p521Z3.InterfaceC8176F;

/* JADX INFO: renamed from: s4.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23027h implements InterfaceC23025f {

    /* JADX INFO: renamed from: a */
    public final long f76948a;

    /* JADX INFO: renamed from: b */
    public final int f76949b;

    /* JADX INFO: renamed from: c */
    public final long f76950c;

    /* JADX INFO: renamed from: d */
    public final int f76951d;

    /* JADX INFO: renamed from: e */
    public final long f76952e;

    /* JADX INFO: renamed from: f */
    public final long f76953f;

    /* JADX INFO: renamed from: g */
    public final long[] f76954g;

    public C23027h(long j10, int i10, long j11, int i11, long j12, long[] jArr) {
        this.f76948a = j10;
        this.f76949b = i10;
        this.f76950c = j11;
        this.f76951d = i11;
        this.f76952e = j12;
        this.f76954g = jArr;
        this.f76953f = j12 != -1 ? j10 + j12 : -1L;
    }

    @Override // p866s4.InterfaceC23025f
    /* JADX INFO: renamed from: b */
    public final int mo29351b() {
        return this.f76951d;
    }

    @Override // p866s4.InterfaceC23025f
    public final long getDataEndPosition() {
        return this.f76953f;
    }

    @Override // p521Z3.InterfaceC8176F
    public final long getDurationUs() {
        return this.f76950c;
    }

    @Override // p521Z3.InterfaceC8176F
    public final InterfaceC8176F.a getSeekPoints(long j10) {
        double d10;
        double d11;
        boolean zIsSeekable = isSeekable();
        int i10 = this.f76949b;
        long j11 = this.f76948a;
        if (!zIsSeekable) {
            C8177G c8177g = new C8177G(0L, j11 + ((long) i10));
            return new InterfaceC8176F.a(c8177g, c8177g);
        }
        long jM997k = C0519d0.m997k(j10, 0L, this.f76950c);
        double d12 = (jM997k * 100.0d) / this.f76950c;
        double d13 = 0.0d;
        if (d12 <= 0.0d) {
            d10 = 256.0d;
        } else if (d12 >= 100.0d) {
            d10 = 256.0d;
            d13 = 256.0d;
        } else {
            int i11 = (int) d12;
            long[] jArr = this.f76954g;
            jArr.getClass();
            double d14 = jArr[i11];
            if (i11 == 99) {
                d10 = 256.0d;
                d11 = 256.0d;
            } else {
                d10 = 256.0d;
                d11 = jArr[i11 + 1];
            }
            d13 = ((d11 - d14) * (d12 - ((double) i11))) + d14;
        }
        long j12 = this.f76952e;
        C8177G c8177g2 = new C8177G(jM997k, j11 + C0519d0.m997k(Math.round((d13 / d10) * j12), i10, j12 - 1));
        return new InterfaceC8176F.a(c8177g2, c8177g2);
    }

    @Override // p866s4.InterfaceC23025f
    public final long getTimeUs(long j10) {
        long j11 = j10 - this.f76948a;
        if (!isSeekable() || j11 <= this.f76949b) {
            return 0L;
        }
        long[] jArr = this.f76954g;
        jArr.getClass();
        double d10 = (j11 * 256.0d) / this.f76952e;
        int iM992f = C0519d0.m992f(jArr, (long) d10, true);
        long j12 = this.f76950c;
        long j13 = (((long) iM992f) * j12) / 100;
        long j14 = jArr[iM992f];
        int i10 = iM992f + 1;
        long j15 = (j12 * ((long) i10)) / 100;
        long j16 = iM992f == 99 ? 256L : jArr[i10];
        return Math.round((j14 == j16 ? 0.0d : (d10 - j14) / (j16 - j14)) * (j15 - j13)) + j13;
    }

    @Override // p521Z3.InterfaceC8176F
    public final boolean isSeekable() {
        return this.f76954g != null;
    }
}
