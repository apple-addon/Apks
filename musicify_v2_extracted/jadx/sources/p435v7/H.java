package p435v7;

import A6.m;
import F9.g;
import G4.A;
import I3.C1283d;
import O1.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f77446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f77447b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f77448c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f77449d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f77450e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f77451f;

    public H(float f10, float f11, float f12, float f13, float f14, float f15) {
        this.f77446a = f10;
        this.f77447b = f11;
        this.f77448c = f12;
        this.f77449d = f13;
        this.f77450e = f14;
        this.f77451f = f15;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof H)) {
            return false;
        }
        H h3 = (H) obj;
        return f.e(this.f77446a, h3.f77446a) && f.e(this.f77447b, h3.f77447b) && f.e(this.f77448c, h3.f77448c) && f.e(this.f77449d, h3.f77449d) && f.e(this.f77450e, h3.f77450e) && f.e(this.f77451f, h3.f77451f);
    }

    public final int hashCode() {
        return Float.hashCode(this.f77451f) + g.b(this.f77450e, g.b(this.f77449d, g.b(this.f77448c, g.b(this.f77447b, Float.hashCode(this.f77446a) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        String strG = f.g(this.f77446a);
        String strG2 = f.g(this.f77447b);
        String strG3 = f.g(this.f77448c);
        String strG4 = f.g(this.f77449d);
        String strG5 = f.g(this.f77450e);
        String strG6 = f.g(this.f77451f);
        StringBuilder sbB = m.b("CollectionHeaderSpacingConfig(toolbar=", strG, ", topSpacing=", strG2, ", titleSubtitle=");
        A.c(sbB, strG3, ", captionTop=", strG4, ", notesTop=");
        return C1283d.e(sbB, strG5, ", notesBottomExpanded=", strG6, ")");
    }
}
