package p200j8;

import F9.j;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f60240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f60241b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f60242c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final K f60243d;

    public B(double d10, double d11, boolean z10, K placeType) {
        l.g(placeType, "placeType");
        this.f60240a = d10;
        this.f60241b = d11;
        this.f60242c = z10;
        this.f60243d = placeType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof B)) {
            return false;
        }
        B b10 = (B) obj;
        return Double.compare(this.f60240a, b10.f60240a) == 0 && Double.compare(this.f60241b, b10.f60241b) == 0 && this.f60242c == b10.f60242c && this.f60243d == b10.f60243d;
    }

    public final int hashCode() {
        return this.f60243d.hashCode() + j.b((Double.hashCode(this.f60241b) + (Double.hashCode(this.f60240a) * 31)) * 31, 31, this.f60242c);
    }

    public final String toString() {
        return "LocationCoordinate(latitude=" + this.f60240a + ", longitude=" + this.f60241b + ", isNearby=" + this.f60242c + ", placeType=" + this.f60243d + ")";
    }

    public /* synthetic */ B(double d10, double d11, K k10, int i10) {
        this(d10, d11, (i10 & 4) == 0, (i10 & 8) != 0 ? K.LOCALITY : k10);
    }
}
