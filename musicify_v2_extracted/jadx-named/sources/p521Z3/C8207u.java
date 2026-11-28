package p521Z3;

import p047C3.C0519d0;

/* JADX INFO: renamed from: Z3.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8207u implements InterfaceC8176F {

    /* JADX INFO: renamed from: a */
    public final C8208v f28519a;

    /* JADX INFO: renamed from: b */
    public final long f28520b;

    public C8207u(C8208v c8208v, long j10) {
        this.f28519a = c8208v;
        this.f28520b = j10;
    }

    @Override // p521Z3.InterfaceC8176F
    public final long getDurationUs() {
        return this.f28519a.m10748b();
    }

    @Override // p521Z3.InterfaceC8176F
    public final InterfaceC8176F.a getSeekPoints(long j10) {
        C8208v c8208v = this.f28519a;
        c8208v.f28531k.getClass();
        C8208v.a aVar = c8208v.f28531k;
        long[] jArr = aVar.f28533a;
        int iM992f = C0519d0.m992f(jArr, C0519d0.m997k((((long) c8208v.f28525e) * j10) / 1000000, 0L, c8208v.f28530j - 1), false);
        long j11 = iM992f == -1 ? 0L : jArr[iM992f];
        long[] jArr2 = aVar.f28534b;
        long j12 = iM992f != -1 ? jArr2[iM992f] : 0L;
        int i10 = c8208v.f28525e;
        long j13 = (j11 * 1000000) / ((long) i10);
        long j14 = this.f28520b;
        C8177G c8177g = new C8177G(j13, j12 + j14);
        if (j13 == j10 || iM992f == jArr.length - 1) {
            return new InterfaceC8176F.a(c8177g, c8177g);
        }
        int i11 = iM992f + 1;
        return new InterfaceC8176F.a(c8177g, new C8177G((jArr[i11] * 1000000) / ((long) i10), j14 + jArr2[i11]));
    }

    @Override // p521Z3.InterfaceC8176F
    public final boolean isSeekable() {
        return true;
    }
}
