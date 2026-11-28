package p912v7;

import p006A6.C0087m;
import p118F9.C1361g;
import p134G4.C1505A;
import p174I3.C2212d;
import p295O1.C4292f;

/* JADX INFO: renamed from: v7.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C23683H {

    /* JADX INFO: renamed from: a */
    public final float f79204a;

    /* JADX INFO: renamed from: b */
    public final float f79205b;

    /* JADX INFO: renamed from: c */
    public final float f79206c;

    /* JADX INFO: renamed from: d */
    public final float f79207d;

    /* JADX INFO: renamed from: e */
    public final float f79208e;

    /* JADX INFO: renamed from: f */
    public final float f79209f;

    public C23683H(float f10, float f11, float f12, float f13, float f14, float f15) {
        this.f79204a = f10;
        this.f79205b = f11;
        this.f79206c = f12;
        this.f79207d = f13;
        this.f79208e = f14;
        this.f79209f = f15;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C23683H)) {
            return false;
        }
        C23683H c23683h = (C23683H) obj;
        return C4292f.m6472e(this.f79204a, c23683h.f79204a) && C4292f.m6472e(this.f79205b, c23683h.f79205b) && C4292f.m6472e(this.f79206c, c23683h.f79206c) && C4292f.m6472e(this.f79207d, c23683h.f79207d) && C4292f.m6472e(this.f79208e, c23683h.f79208e) && C4292f.m6472e(this.f79209f, c23683h.f79209f);
    }

    public final int hashCode() {
        return Float.hashCode(this.f79209f) + C1361g.m2290b(this.f79208e, C1361g.m2290b(this.f79207d, C1361g.m2290b(this.f79206c, C1361g.m2290b(this.f79205b, Float.hashCode(this.f79204a) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        String strM6473g = C4292f.m6473g(this.f79204a);
        String strM6473g2 = C4292f.m6473g(this.f79205b);
        String strM6473g3 = C4292f.m6473g(this.f79206c);
        String strM6473g4 = C4292f.m6473g(this.f79207d);
        String strM6473g5 = C4292f.m6473g(this.f79208e);
        String strM6473g6 = C4292f.m6473g(this.f79209f);
        StringBuilder sbM226b = C0087m.m226b("CollectionHeaderSpacingConfig(toolbar=", strM6473g, ", topSpacing=", strM6473g2, ", titleSubtitle=");
        C1505A.m2596c(sbM226b, strM6473g3, ", captionTop=", strM6473g4, ", notesTop=");
        return C2212d.m3578e(sbM226b, strM6473g5, ", notesBottomExpanded=", strM6473g6, ")");
    }
}
