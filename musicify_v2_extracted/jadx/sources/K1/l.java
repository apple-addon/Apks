package K1;

import H.C1151a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l f9881c = new l(1.0f, 0.0f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f9882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f9883b;

    public l(float f10, float f11) {
        this.f9882a = f10;
        this.f9883b = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f9882a == lVar.f9882a && this.f9883b == lVar.f9883b;
    }

    public final int hashCode() {
        return Float.hashCode(this.f9883b) + (Float.hashCode(this.f9882a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TextGeometricTransform(scaleX=");
        sb2.append(this.f9882a);
        sb2.append(", skewX=");
        return C1151a.e(sb2, this.f9883b, ')');
    }

    public l() {
        this(1.0f, 0.0f);
    }
}
