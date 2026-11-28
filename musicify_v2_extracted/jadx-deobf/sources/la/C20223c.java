package la;

import p006A6.C0087m;
import p118F9.C1361g;
import p134G4.C1505A;
import p195J3.C2446B;
import p295O1.C4292f;

/* JADX INFO: renamed from: la.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C20223c {

    /* JADX INFO: renamed from: a */
    public final float f65509a;

    /* JADX INFO: renamed from: b */
    public final float f65510b;

    /* JADX INFO: renamed from: c */
    public final float f65511c;

    /* JADX INFO: renamed from: d */
    public final float f65512d;

    /* JADX INFO: renamed from: e */
    public final float f65513e;

    public C20223c(float f10, float f11, float f12, float f13, float f14) {
        this.f65509a = f10;
        this.f65510b = f11;
        this.f65511c = f12;
        this.f65512d = f13;
        this.f65513e = f14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20223c)) {
            return false;
        }
        C20223c c20223c = (C20223c) obj;
        return C4292f.m6472e(this.f65509a, c20223c.f65509a) && C4292f.m6472e(this.f65510b, c20223c.f65510b) && C4292f.m6472e(this.f65511c, c20223c.f65511c) && C4292f.m6472e(this.f65512d, c20223c.f65512d) && C4292f.m6472e(this.f65513e, c20223c.f65513e);
    }

    public final int hashCode() {
        return Float.hashCode(this.f65513e) + C1361g.m2290b(this.f65512d, C1361g.m2290b(this.f65511c, C1361g.m2290b(this.f65510b, Float.hashCode(this.f65509a) * 31, 31), 31), 31);
    }

    public final String toString() {
        String strM6473g = C4292f.m6473g(this.f65509a);
        String strM6473g2 = C4292f.m6473g(this.f65510b);
        String strM6473g3 = C4292f.m6473g(this.f65511c);
        String strM6473g4 = C4292f.m6473g(this.f65512d);
        String strM6473g5 = C4292f.m6473g(this.f65513e);
        StringBuilder sbM226b = C0087m.m226b("ArtistBlurGeometry(artworkHeight=", strM6473g, ", totalHeight=", strM6473g2, ", contentWidth=");
        C1505A.m2596c(sbM226b, strM6473g3, ", fadeSolidY=", strM6473g4, ", visibleHeight=");
        return C2446B.m3847a(sbM226b, strM6473g5, ")");
    }
}
