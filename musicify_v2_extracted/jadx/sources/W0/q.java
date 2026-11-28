package W0;

import H.C1151a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f24727a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f24728b;

    public q(float f10, float f11) {
        this.f24727a = f10;
        this.f24728b = f11;
    }

    public final float[] a() {
        float f10 = this.f24727a;
        float f11 = this.f24728b;
        return new float[]{f10 / f11, 1.0f, ((1.0f - f10) - f11) / f11};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return Float.compare(this.f24727a, qVar.f24727a) == 0 && Float.compare(this.f24728b, qVar.f24728b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f24728b) + (Float.hashCode(this.f24727a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("WhitePoint(x=");
        sb2.append(this.f24727a);
        sb2.append(", y=");
        return C1151a.e(sb2, this.f24728b, ')');
    }
}
