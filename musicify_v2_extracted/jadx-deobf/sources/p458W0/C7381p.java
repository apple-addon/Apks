package p458W0;

/* JADX INFO: renamed from: W0.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7381p {

    /* JADX INFO: renamed from: a */
    public final double f25045a;

    /* JADX INFO: renamed from: b */
    public final double f25046b;

    /* JADX INFO: renamed from: c */
    public final double f25047c;

    /* JADX INFO: renamed from: d */
    public final double f25048d;

    /* JADX INFO: renamed from: e */
    public final double f25049e;

    /* JADX INFO: renamed from: f */
    public final double f25050f;

    /* JADX INFO: renamed from: g */
    public final double f25051g;

    public C7381p(double d10, double d11, double d12, double d13, double d14, double d15, double d16) {
        this.f25045a = d10;
        this.f25046b = d11;
        this.f25047c = d12;
        this.f25048d = d13;
        this.f25049e = d14;
        this.f25050f = d15;
        this.f25051g = d16;
        if (Double.isNaN(d11) || Double.isNaN(d12) || Double.isNaN(d13) || Double.isNaN(d14) || Double.isNaN(d15) || Double.isNaN(d16) || Double.isNaN(d10)) {
            throw new IllegalArgumentException("Parameters cannot be NaN");
        }
        if (d10 == -2.0d || d10 == -3.0d) {
            return;
        }
        if (d14 < 0.0d || d14 > 1.0d) {
            throw new IllegalArgumentException("Parameter d must be in the range [0..1], was " + d14);
        }
        if (d14 == 0.0d && (d11 == 0.0d || d10 == 0.0d)) {
            throw new IllegalArgumentException("Parameter a or g is zero, the transfer function is constant");
        }
        if (d14 >= 1.0d && d13 == 0.0d) {
            throw new IllegalArgumentException("Parameter c is zero, the transfer function is constant");
        }
        if ((d11 == 0.0d || d10 == 0.0d) && d13 == 0.0d) {
            throw new IllegalArgumentException("Parameter a or g is zero, and c is zero, the transfer function is constant");
        }
        if (d13 < 0.0d) {
            throw new IllegalArgumentException("The transfer function must be increasing");
        }
        if (d11 < 0.0d || d10 < 0.0d) {
            throw new IllegalArgumentException("The transfer function must be positive or increasing");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7381p)) {
            return false;
        }
        C7381p c7381p = (C7381p) obj;
        return Double.compare(this.f25045a, c7381p.f25045a) == 0 && Double.compare(this.f25046b, c7381p.f25046b) == 0 && Double.compare(this.f25047c, c7381p.f25047c) == 0 && Double.compare(this.f25048d, c7381p.f25048d) == 0 && Double.compare(this.f25049e, c7381p.f25049e) == 0 && Double.compare(this.f25050f, c7381p.f25050f) == 0 && Double.compare(this.f25051g, c7381p.f25051g) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f25051g) + ((Double.hashCode(this.f25050f) + ((Double.hashCode(this.f25049e) + ((Double.hashCode(this.f25048d) + ((Double.hashCode(this.f25047c) + ((Double.hashCode(this.f25046b) + (Double.hashCode(this.f25045a) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "TransferParameters(gamma=" + this.f25045a + ", a=" + this.f25046b + ", b=" + this.f25047c + ", c=" + this.f25048d + ", d=" + this.f25049e + ", e=" + this.f25050f + ", f=" + this.f25051g + ')';
    }

    public /* synthetic */ C7381p(double d10, double d11, double d12, double d13, double d14) {
        this(d10, d11, d12, d13, d14, 0.0d, 0.0d);
    }
}
