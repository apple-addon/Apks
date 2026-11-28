package p435v7;

import A6.m;
import F9.g;
import J3.B;
import O1.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f77532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f77533b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f77534c;

    public s(float f10, float f11, float f12) {
        this.f77532a = f10;
        this.f77533b = f11;
        this.f77534c = f12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return f.e(this.f77532a, sVar.f77532a) && f.e(this.f77533b, sVar.f77533b) && f.e(this.f77534c, sVar.f77534c);
    }

    public final int hashCode() {
        return Float.hashCode(this.f77534c) + g.b(this.f77533b, Float.hashCode(this.f77532a) * 31, 31);
    }

    public final String toString() {
        String strG = f.g(this.f77532a);
        String strG2 = f.g(this.f77533b);
        return B.a(m.b("CollectionHeaderArtworkConfig(horizontalPadding=", strG, ", artworkSize=", strG2, ", cornerRadius="), f.g(this.f77534c), ")");
    }
}
