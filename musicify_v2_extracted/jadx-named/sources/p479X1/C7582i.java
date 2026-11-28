package p479X1;

/* JADX INFO: renamed from: X1.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7582i extends C7576c {

    /* JADX INFO: renamed from: d */
    public double f25791d;

    /* JADX INFO: renamed from: e */
    public double f25792e;

    @Override // p479X1.C7576c
    /* JADX INFO: renamed from: a */
    public final double mo10068a(double d10) {
        double d11 = this.f25792e;
        double d12 = this.f25791d;
        if (d10 < d11) {
            return (d11 * d10) / (((d11 - d10) * d12) + d10);
        }
        return ((d10 - 1.0d) * (1.0d - d11)) / ((1.0d - d10) - ((d11 - d10) * d12));
    }

    @Override // p479X1.C7576c
    /* JADX INFO: renamed from: b */
    public final double mo10069b(double d10) {
        double d11 = this.f25792e;
        double d12 = this.f25791d;
        if (d10 < d11) {
            double d13 = d12 * d11 * d11;
            double d14 = ((d11 - d10) * d12) + d10;
            return d13 / (d14 * d14);
        }
        double d15 = d11 - 1.0d;
        double d16 = (((d11 - d10) * (-d12)) - d10) + 1.0d;
        return ((d15 * d12) * d15) / (d16 * d16);
    }
}
