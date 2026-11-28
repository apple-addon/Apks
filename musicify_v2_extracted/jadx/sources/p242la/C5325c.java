package p242la;

import A6.m;
import F9.g;
import G4.A;
import J3.B;
import O1.f;

/* JADX INFO: renamed from: la.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5325c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f63875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f63876b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f63877c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f63878d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f63879e;

    public C5325c(float f10, float f11, float f12, float f13, float f14) {
        this.f63875a = f10;
        this.f63876b = f11;
        this.f63877c = f12;
        this.f63878d = f13;
        this.f63879e = f14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5325c)) {
            return false;
        }
        C5325c c5325c = (C5325c) obj;
        return f.e(this.f63875a, c5325c.f63875a) && f.e(this.f63876b, c5325c.f63876b) && f.e(this.f63877c, c5325c.f63877c) && f.e(this.f63878d, c5325c.f63878d) && f.e(this.f63879e, c5325c.f63879e);
    }

    public final int hashCode() {
        return Float.hashCode(this.f63879e) + g.b(this.f63878d, g.b(this.f63877c, g.b(this.f63876b, Float.hashCode(this.f63875a) * 31, 31), 31), 31);
    }

    public final String toString() {
        String strG = f.g(this.f63875a);
        String strG2 = f.g(this.f63876b);
        String strG3 = f.g(this.f63877c);
        String strG4 = f.g(this.f63878d);
        String strG5 = f.g(this.f63879e);
        StringBuilder sbB = m.b("ArtistBlurGeometry(artworkHeight=", strG, ", totalHeight=", strG2, ", contentWidth=");
        A.c(sbB, strG3, ", fadeSolidY=", strG4, ", visibleHeight=");
        return B.a(sbB, strG5, ")");
    }
}
