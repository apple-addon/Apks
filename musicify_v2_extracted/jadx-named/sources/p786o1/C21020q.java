package p786o1;

import p118F9.C1361g;
import p195J3.C2519q;
import p295O1.C4292f;
import p741l1.C20115a;

/* JADX INFO: renamed from: o1.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21020q {

    /* JADX INFO: renamed from: a */
    public final float f68466a;

    /* JADX INFO: renamed from: b */
    public final float f68467b;

    /* JADX INFO: renamed from: c */
    public final float f68468c;

    /* JADX INFO: renamed from: d */
    public final float f68469d;

    public C21020q(float f10, float f11, float f12, float f13) {
        this.f68466a = f10;
        this.f68467b = f11;
        this.f68468c = f12;
        this.f68469d = f13;
        if (f10 < 0.0f) {
            C20115a.m26656a("Left must be non-negative");
        }
        if (f11 < 0.0f) {
            C20115a.m26656a("Top must be non-negative");
        }
        if (f12 < 0.0f) {
            C20115a.m26656a("Right must be non-negative");
        }
        if (f13 >= 0.0f) {
            return;
        }
        C20115a.m26656a("Bottom must be non-negative");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21020q)) {
            return false;
        }
        C21020q c21020q = (C21020q) obj;
        return C4292f.m6472e(this.f68466a, c21020q.f68466a) && C4292f.m6472e(this.f68467b, c21020q.f68467b) && C4292f.m6472e(this.f68468c, c21020q.f68468c) && C4292f.m6472e(this.f68469d, c21020q.f68469d);
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + C1361g.m2290b(this.f68469d, C1361g.m2290b(this.f68468c, C1361g.m2290b(this.f68467b, Float.hashCode(this.f68466a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DpTouchBoundsExpansion(start=");
        C2519q.m4022e(this.f68466a, ", top=", sb2);
        C2519q.m4022e(this.f68467b, ", end=", sb2);
        C2519q.m4022e(this.f68468c, ", bottom=", sb2);
        sb2.append((Object) C4292f.m6473g(this.f68469d));
        sb2.append(", isLayoutDirectionAware=true)");
        return sb2.toString();
    }
}
