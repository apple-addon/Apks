package p710j8;

import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;

/* JADX INFO: renamed from: j8.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19328B {

    /* JADX INFO: renamed from: a */
    public final double f61811a;

    /* JADX INFO: renamed from: b */
    public final double f61812b;

    /* JADX INFO: renamed from: c */
    public final boolean f61813c;

    /* JADX INFO: renamed from: d */
    public final EnumC19337K f61814d;

    public C19328B(double d10, double d11, boolean z10, EnumC19337K placeType) {
        C19981l.m26525g(placeType, "placeType");
        this.f61811a = d10;
        this.f61812b = d11;
        this.f61813c = z10;
        this.f61814d = placeType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19328B)) {
            return false;
        }
        C19328B c19328b = (C19328B) obj;
        return Double.compare(this.f61811a, c19328b.f61811a) == 0 && Double.compare(this.f61812b, c19328b.f61812b) == 0 && this.f61813c == c19328b.f61813c && this.f61814d == c19328b.f61814d;
    }

    public final int hashCode() {
        return this.f61814d.hashCode() + C1364j.m2296b((Double.hashCode(this.f61812b) + (Double.hashCode(this.f61811a) * 31)) * 31, 31, this.f61813c);
    }

    public final String toString() {
        return "LocationCoordinate(latitude=" + this.f61811a + ", longitude=" + this.f61812b + ", isNearby=" + this.f61813c + ", placeType=" + this.f61814d + ")";
    }

    public /* synthetic */ C19328B(double d10, double d11, EnumC19337K enumC19337K, int i10) {
        this(d10, d11, (i10 & 4) == 0, (i10 & 8) != 0 ? EnumC19337K.LOCALITY : enumC19337K);
    }
}
