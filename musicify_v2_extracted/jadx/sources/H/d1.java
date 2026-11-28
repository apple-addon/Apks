package H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d1 implements I.G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final R0 f5784a;

    public d1(O1.c cVar) {
        this.f5784a = new R0(e1.f5788a, cVar);
    }

    @Override // I.G
    public final float a(float f10, float f11, long j10) {
        long j11 = j10 / 1000000;
        R0.a aVarA = this.f5784a.a(f11);
        long j12 = aVarA.f5696c;
        return (Math.signum(aVarA.f5694a) * aVarA.f5695b * C1153b.a(j12 > 0 ? j11 / j12 : 1.0f).f5736a) + f10;
    }

    @Override // I.G
    public final float b() {
        return 0.0f;
    }

    @Override // I.G
    public final long c(float f10) {
        return ((long) (Math.exp(this.f5784a.b(f10) / (((double) S0.f5697a) - 1.0d)) * 1000.0d)) * 1000000;
    }

    @Override // I.G
    public final float d(float f10, float f11) {
        R0 r10 = this.f5784a;
        double dB = r10.b(f11);
        double d10 = S0.f5697a;
        return (Math.signum(f11) * ((float) (Math.exp((d10 / (d10 - 1.0d)) * dB) * ((double) (r10.f5691a * r10.f5693c))))) + f10;
    }

    @Override // I.G
    public final float e(long j10, float f10) {
        long j11 = j10 / 1000000;
        R0.a aVarA = this.f5784a.a(f10);
        long j12 = aVarA.f5696c;
        return (((Math.signum(aVarA.f5694a) * C1153b.a(j12 > 0 ? j11 / j12 : 1.0f).f5737b) * aVarA.f5695b) / j12) * 1000.0f;
    }
}
