package Z3;

/* JADX INFO: renamed from: Z3.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C2801i implements F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f28081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f28082b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f28083c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f28084d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f28085e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f28086f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f28087g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f28088h;

    public C2801i(long j10, long j11, int i10, int i11, boolean z10, boolean z11) {
        this.f28081a = j10;
        this.f28082b = j11;
        this.f28083c = i11 == -1 ? 1 : i11;
        this.f28085e = i10;
        this.f28087g = z10;
        this.f28088h = z11;
        if (j10 == -1) {
            this.f28084d = -1L;
            this.f28086f = com.google.android.exoplayer2.C.TIME_UNSET;
        } else {
            long j12 = j10 - j11;
            this.f28084d = j12;
            this.f28086f = (Math.max(0L, j12) * 8000000) / ((long) i10);
        }
    }

    @Override // Z3.F
    public final boolean a() {
        return this.f28088h;
    }

    @Override // Z3.F
    public final long getDurationUs() {
        return this.f28086f;
    }

    @Override // Z3.F
    public final F.a getSeekPoints(long j10) {
        long j11 = this.f28084d;
        long j12 = this.f28082b;
        if (j11 == -1 && !this.f28087g) {
            G g10 = new G(0L, j12);
            return new F.a(g10, g10);
        }
        int i10 = this.f28085e;
        long j13 = this.f28083c;
        long jMin = (((((long) i10) * j10) / 8000000) / j13) * j13;
        if (j11 != -1) {
            jMin = Math.min(jMin, j11 - j13);
        }
        long jMax = Math.max(jMin, 0L) + j12;
        long jMax2 = (Math.max(0L, jMax - j12) * 8000000) / ((long) i10);
        G g11 = new G(jMax2, jMax);
        if (j11 != -1 && jMax2 < j10) {
            long j14 = jMax + j13;
            if (j14 < this.f28081a) {
                return new F.a(g11, new G((Math.max(0L, j14 - j12) * 8000000) / ((long) i10), j14));
            }
        }
        return new F.a(g11, g11);
    }

    @Override // Z3.F
    public final boolean isSeekable() {
        return this.f28084d != -1 || this.f28087g;
    }
}
