package W0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f24720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f24721b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f24722c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final double f24723d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final double f24724e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final double f24725f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final double f24726g;

    public p(double d10, double d11, double d12, double d13, double d14, double d15, double d16) {
        this.f24720a = d10;
        this.f24721b = d11;
        this.f24722c = d12;
        this.f24723d = d13;
        this.f24724e = d14;
        this.f24725f = d15;
        this.f24726g = d16;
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
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Double.compare(this.f24720a, pVar.f24720a) == 0 && Double.compare(this.f24721b, pVar.f24721b) == 0 && Double.compare(this.f24722c, pVar.f24722c) == 0 && Double.compare(this.f24723d, pVar.f24723d) == 0 && Double.compare(this.f24724e, pVar.f24724e) == 0 && Double.compare(this.f24725f, pVar.f24725f) == 0 && Double.compare(this.f24726g, pVar.f24726g) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f24726g) + ((Double.hashCode(this.f24725f) + ((Double.hashCode(this.f24724e) + ((Double.hashCode(this.f24723d) + ((Double.hashCode(this.f24722c) + ((Double.hashCode(this.f24721b) + (Double.hashCode(this.f24720a) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "TransferParameters(gamma=" + this.f24720a + ", a=" + this.f24721b + ", b=" + this.f24722c + ", c=" + this.f24723d + ", d=" + this.f24724e + ", e=" + this.f24725f + ", f=" + this.f24726g + ')';
    }

    public /* synthetic */ p(double d10, double d11, double d12, double d13, double d14) {
        this(d10, d11, d12, d13, d14, 0.0d, 0.0d);
    }
}
