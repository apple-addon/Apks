package p740l0;

/* JADX INFO: renamed from: l0.G0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20009G0 {

    /* JADX INFO: renamed from: a */
    public final EnumC20094p1 f64666a;

    /* JADX INFO: renamed from: b */
    public final EnumC20094p1 f64667b;

    public C20009G0(EnumC20094p1 enumC20094p1, EnumC20094p1 enumC20094p2) {
        this.f64666a = enumC20094p1;
        this.f64667b = enumC20094p2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20009G0)) {
            return false;
        }
        C20009G0 c20009g0 = (C20009G0) obj;
        return this.f64666a == c20009g0.f64666a && this.f64667b == c20009g0.f64667b;
    }

    public final int hashCode() {
        return this.f64667b.hashCode() + (this.f64666a.hashCode() * 31);
    }

    public final String toString() {
        return "SelectionWedgeAffinity(startAffinity=" + this.f64666a + ", endAffinity=" + this.f64667b + ')';
    }
}
