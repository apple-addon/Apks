package p458W0;

import p150H.C1787a;

/* JADX INFO: renamed from: W0.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7382q {

    /* JADX INFO: renamed from: a */
    public final float f25052a;

    /* JADX INFO: renamed from: b */
    public final float f25053b;

    public C7382q(float f10, float f11) {
        this.f25052a = f10;
        this.f25053b = f11;
    }

    /* JADX INFO: renamed from: a */
    public final float[] m9831a() {
        float f10 = this.f25052a;
        float f11 = this.f25053b;
        return new float[]{f10 / f11, 1.0f, ((1.0f - f10) - f11) / f11};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7382q)) {
            return false;
        }
        C7382q c7382q = (C7382q) obj;
        return Float.compare(this.f25052a, c7382q.f25052a) == 0 && Float.compare(this.f25053b, c7382q.f25053b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f25053b) + (Float.hashCode(this.f25052a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("WhitePoint(x=");
        sb2.append(this.f25052a);
        sb2.append(", y=");
        return C1787a.m3019e(sb2, this.f25053b, ')');
    }
}
