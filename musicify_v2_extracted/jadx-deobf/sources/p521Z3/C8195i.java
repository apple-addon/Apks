package p521Z3;

import com.google.android.exoplayer2.C16311C;

/* JADX INFO: renamed from: Z3.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C8195i implements InterfaceC8176F {

    /* JADX INFO: renamed from: a */
    public final long f28478a;

    /* JADX INFO: renamed from: b */
    public final long f28479b;

    /* JADX INFO: renamed from: c */
    public final int f28480c;

    /* JADX INFO: renamed from: d */
    public final long f28481d;

    /* JADX INFO: renamed from: e */
    public final int f28482e;

    /* JADX INFO: renamed from: f */
    public final long f28483f;

    /* JADX INFO: renamed from: g */
    public final boolean f28484g;

    /* JADX INFO: renamed from: h */
    public final boolean f28485h;

    public C8195i(long j10, long j11, int i10, int i11, boolean z10, boolean z11) {
        this.f28478a = j10;
        this.f28479b = j11;
        this.f28480c = i11 == -1 ? 1 : i11;
        this.f28482e = i10;
        this.f28484g = z10;
        this.f28485h = z11;
        if (j10 == -1) {
            this.f28481d = -1L;
            this.f28483f = C16311C.TIME_UNSET;
        } else {
            long j12 = j10 - j11;
            this.f28481d = j12;
            this.f28483f = (Math.max(0L, j12) * 8000000) / ((long) i10);
        }
    }

    @Override // p521Z3.InterfaceC8176F
    /* JADX INFO: renamed from: a */
    public final boolean mo10696a() {
        return this.f28485h;
    }

    @Override // p521Z3.InterfaceC8176F
    public final long getDurationUs() {
        return this.f28483f;
    }

    @Override // p521Z3.InterfaceC8176F
    public final InterfaceC8176F.a getSeekPoints(long j10) {
        long j11 = this.f28481d;
        long j12 = this.f28479b;
        if (j11 == -1 && !this.f28484g) {
            C8177G c8177g = new C8177G(0L, j12);
            return new InterfaceC8176F.a(c8177g, c8177g);
        }
        int i10 = this.f28482e;
        long j13 = this.f28480c;
        long jMin = (((((long) i10) * j10) / 8000000) / j13) * j13;
        if (j11 != -1) {
            jMin = Math.min(jMin, j11 - j13);
        }
        long jMax = Math.max(jMin, 0L) + j12;
        long jMax2 = (Math.max(0L, jMax - j12) * 8000000) / ((long) i10);
        C8177G c8177g2 = new C8177G(jMax2, jMax);
        if (j11 != -1 && jMax2 < j10) {
            long j14 = jMax + j13;
            if (j14 < this.f28478a) {
                return new InterfaceC8176F.a(c8177g2, new C8177G((Math.max(0L, j14 - j12) * 8000000) / ((long) i10), j14));
            }
        }
        return new InterfaceC8176F.a(c8177g2, c8177g2);
    }

    @Override // p521Z3.InterfaceC8176F
    public final boolean isSeekable() {
        return this.f28481d != -1 || this.f28484g;
    }
}
