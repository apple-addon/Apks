package I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class J implements F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final B f6615b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f6616c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f6617d;

    public J(int i10, int i11, B b10) {
        this.f6614a = i10;
        this.f6615b = b10;
        this.f6616c = ((long) i10) * 1000000;
        this.f6617d = ((long) i11) * 1000000;
    }

    @Override // I.F
    public final float c(long j10, float f10, float f11, float f12) {
        long j11 = j10 - this.f6617d;
        if (j11 < 0) {
            j11 = 0;
        }
        long j12 = this.f6616c;
        if (j11 > j12) {
            j11 = j12;
        }
        float fA = this.f6615b.a(this.f6614a == 0 ? 1.0f : j11 / j12);
        return (f11 * fA) + ((1 - fA) * f10);
    }

    @Override // I.F
    public final float d(long j10, float f10, float f11, float f12) {
        long j11 = j10 - this.f6617d;
        if (j11 < 0) {
            j11 = 0;
        }
        long j12 = this.f6616c;
        long j13 = j11 > j12 ? j12 : j11;
        if (j13 == 0) {
            return f12;
        }
        return (c(j13, f10, f11, f12) - c(j13 - 1000000, f10, f11, f12)) * 1000.0f;
    }

    @Override // I.F
    public final long e(float f10, float f11, float f12) {
        return this.f6617d + this.f6616c;
    }
}
