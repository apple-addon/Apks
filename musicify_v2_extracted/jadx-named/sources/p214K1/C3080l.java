package p214K1;

import p150H.C1787a;

/* JADX INFO: renamed from: K1.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3080l {

    /* JADX INFO: renamed from: c */
    public static final C3080l f9993c = new C3080l(1.0f, 0.0f);

    /* JADX INFO: renamed from: a */
    public final float f9994a;

    /* JADX INFO: renamed from: b */
    public final float f9995b;

    public C3080l(float f10, float f11) {
        this.f9994a = f10;
        this.f9995b = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3080l)) {
            return false;
        }
        C3080l c3080l = (C3080l) obj;
        return this.f9994a == c3080l.f9994a && this.f9995b == c3080l.f9995b;
    }

    public final int hashCode() {
        return Float.hashCode(this.f9995b) + (Float.hashCode(this.f9994a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TextGeometricTransform(scaleX=");
        sb2.append(this.f9994a);
        sb2.append(", skewX=");
        return C1787a.m3019e(sb2, this.f9995b, ')');
    }

    public C3080l() {
        this(1.0f, 0.0f);
    }
}
