package p069D3;

import p112F3.C1255m;
import p987z3.C25747z;

/* JADX INFO: renamed from: D3.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0777e implements C25747z.a {

    /* JADX INFO: renamed from: a */
    public final float f2551a;

    /* JADX INFO: renamed from: b */
    public final float f2552b;

    public C0777e(float f10, float f11) {
        C1255m.m2199m("Invalid latitude or longitude", f10 >= -90.0f && f10 <= 90.0f && f11 >= -180.0f && f11 <= 180.0f);
        this.f2551a = f10;
        this.f2552b = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0777e.class == obj.getClass()) {
            C0777e c0777e = (C0777e) obj;
            if (this.f2551a == c0777e.f2551a && this.f2552b == c0777e.f2552b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.valueOf(this.f2552b).hashCode() + ((Float.valueOf(this.f2551a).hashCode() + 527) * 31);
    }

    public final String toString() {
        return "xyz: latitude=" + this.f2551a + ", longitude=" + this.f2552b;
    }
}
