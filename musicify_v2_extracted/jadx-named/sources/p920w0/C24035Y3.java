package p920w0;

import p118F9.C1361g;
import p295O1.C4292f;

/* JADX INFO: renamed from: w0.Y3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24035Y3 {

    /* JADX INFO: renamed from: a */
    public final float f80587a;

    /* JADX INFO: renamed from: b */
    public final float f80588b;

    /* JADX INFO: renamed from: c */
    public final float f80589c;

    /* JADX INFO: renamed from: d */
    public final float f80590d;

    /* JADX INFO: renamed from: e */
    public final float f80591e;

    /* JADX INFO: renamed from: f */
    public final float f80592f;

    public C24035Y3(float f10, float f11, float f12, float f13, float f14, float f15) {
        this.f80587a = f10;
        this.f80588b = f11;
        this.f80589c = f12;
        this.f80590d = f13;
        this.f80591e = f14;
        this.f80592f = f15;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C24035Y3)) {
            return false;
        }
        C24035Y3 c24035y3 = (C24035Y3) obj;
        return C4292f.m6472e(this.f80587a, c24035y3.f80587a) && C4292f.m6472e(this.f80588b, c24035y3.f80588b) && C4292f.m6472e(this.f80589c, c24035y3.f80589c) && C4292f.m6472e(this.f80590d, c24035y3.f80590d) && C4292f.m6472e(this.f80592f, c24035y3.f80592f);
    }

    public final int hashCode() {
        return Float.hashCode(this.f80592f) + C1361g.m2290b(this.f80590d, C1361g.m2290b(this.f80589c, C1361g.m2290b(this.f80588b, Float.hashCode(this.f80587a) * 31, 31), 31), 31);
    }
}
