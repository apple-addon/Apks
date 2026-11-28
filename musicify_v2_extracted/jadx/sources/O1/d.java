package O1;

import H.C1151a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f14392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f14393b;

    public d(float f10, float f11) {
        this.f14392a = f10;
        this.f14393b = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Float.compare(this.f14392a, dVar.f14392a) == 0 && Float.compare(this.f14393b, dVar.f14393b) == 0;
    }

    @Override // O1.c
    public final float getDensity() {
        return this.f14392a;
    }

    public final int hashCode() {
        return Float.hashCode(this.f14393b) + (Float.hashCode(this.f14392a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DensityImpl(density=");
        sb2.append(this.f14392a);
        sb2.append(", fontScale=");
        return C1151a.e(sb2, this.f14393b, ')');
    }

    @Override // O1.c
    public final float y1() {
        return this.f14393b;
    }
}
