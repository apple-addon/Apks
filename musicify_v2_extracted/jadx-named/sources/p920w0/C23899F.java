package p920w0;

import p118F9.C1361g;
import p295O1.C4292f;

/* JADX INFO: renamed from: w0.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23899F {

    /* JADX INFO: renamed from: a */
    public final float f79900a;

    /* JADX INFO: renamed from: b */
    public final float f79901b;

    /* JADX INFO: renamed from: c */
    public final float f79902c;

    /* JADX INFO: renamed from: d */
    public final float f79903d;

    /* JADX INFO: renamed from: e */
    public final float f79904e;

    public C23899F(float f10, float f11, float f12, float f13, float f14) {
        this.f79900a = f10;
        this.f79901b = f11;
        this.f79902c = f12;
        this.f79903d = f13;
        this.f79904e = f14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C23899F)) {
            return false;
        }
        C23899F c23899f = (C23899F) obj;
        return C4292f.m6472e(this.f79900a, c23899f.f79900a) && C4292f.m6472e(this.f79901b, c23899f.f79901b) && C4292f.m6472e(this.f79902c, c23899f.f79902c) && C4292f.m6472e(this.f79903d, c23899f.f79903d) && C4292f.m6472e(this.f79904e, c23899f.f79904e);
    }

    public final int hashCode() {
        return Float.hashCode(this.f79904e) + C1361g.m2290b(this.f79903d, C1361g.m2290b(this.f79902c, C1361g.m2290b(this.f79901b, Float.hashCode(this.f79900a) * 31, 31), 31), 31);
    }
}
