package p295O1;

import p150H.C1787a;

/* JADX INFO: renamed from: O1.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4290d implements InterfaceC4289c {

    /* JADX INFO: renamed from: a */
    public final float f14575a;

    /* JADX INFO: renamed from: b */
    public final float f14576b;

    public C4290d(float f10, float f11) {
        this.f14575a = f10;
        this.f14576b = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4290d)) {
            return false;
        }
        C4290d c4290d = (C4290d) obj;
        return Float.compare(this.f14575a, c4290d.f14575a) == 0 && Float.compare(this.f14576b, c4290d.f14576b) == 0;
    }

    @Override // p295O1.InterfaceC4289c
    public final float getDensity() {
        return this.f14575a;
    }

    public final int hashCode() {
        return Float.hashCode(this.f14576b) + (Float.hashCode(this.f14575a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DensityImpl(density=");
        sb2.append(this.f14575a);
        sb2.append(", fontScale=");
        return C1787a.m3019e(sb2, this.f14576b, ')');
    }

    @Override // p295O1.InterfaceC4289c
    /* JADX INFO: renamed from: y1 */
    public final float mo6325y1() {
        return this.f14576b;
    }
}
