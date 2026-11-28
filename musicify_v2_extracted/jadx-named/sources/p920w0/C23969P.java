package p920w0;

import p118F9.C1361g;
import p295O1.C4292f;

/* JADX INFO: renamed from: w0.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23969P {

    /* JADX INFO: renamed from: a */
    public final float f80233a;

    /* JADX INFO: renamed from: b */
    public final float f80234b;

    /* JADX INFO: renamed from: c */
    public final float f80235c;

    /* JADX INFO: renamed from: d */
    public final float f80236d;

    /* JADX INFO: renamed from: e */
    public final float f80237e;

    public C23969P(float f10, float f11, float f12, float f13, float f14, float f15) {
        this.f80233a = f10;
        this.f80234b = f11;
        this.f80235c = f12;
        this.f80236d = f13;
        this.f80237e = f15;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C23969P)) {
            return false;
        }
        C23969P c23969p = (C23969P) obj;
        return C4292f.m6472e(this.f80233a, c23969p.f80233a) && C4292f.m6472e(this.f80234b, c23969p.f80234b) && C4292f.m6472e(this.f80235c, c23969p.f80235c) && C4292f.m6472e(this.f80236d, c23969p.f80236d) && C4292f.m6472e(this.f80237e, c23969p.f80237e);
    }

    public final int hashCode() {
        return Float.hashCode(this.f80237e) + C1361g.m2290b(this.f80236d, C1361g.m2290b(this.f80235c, C1361g.m2290b(this.f80234b, Float.hashCode(this.f80233a) * 31, 31), 31), 31);
    }
}
