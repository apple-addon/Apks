package p822q0;

import p118F9.C1361g;
import p295O1.C4292f;

/* JADX INFO: renamed from: q0.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21739F {

    /* JADX INFO: renamed from: a */
    public final float f70645a;

    /* JADX INFO: renamed from: b */
    public final float f70646b;

    /* JADX INFO: renamed from: c */
    public final float f70647c;

    /* JADX INFO: renamed from: d */
    public final float f70648d;

    public C21739F(float f10, float f11, float f12, float f13) {
        this.f70645a = f10;
        this.f70646b = f11;
        this.f70647c = f12;
        this.f70648d = f13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21739F)) {
            return false;
        }
        C21739F c21739f = (C21739F) obj;
        if (C4292f.m6472e(this.f70645a, c21739f.f70645a) && C4292f.m6472e(this.f70646b, c21739f.f70646b) && C4292f.m6472e(this.f70647c, c21739f.f70647c)) {
            return C4292f.m6472e(this.f70648d, c21739f.f70648d);
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f70648d) + C1361g.m2290b(this.f70647c, C1361g.m2290b(this.f70646b, Float.hashCode(this.f70645a) * 31, 31), 31);
    }
}
