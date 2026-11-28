package p435v7;

import J3.C1344j;
import O1.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f77535a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f77536b;

    public t(float f10, float f11) {
        this.f77535a = f10;
        this.f77536b = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return f.e(this.f77535a, tVar.f77535a) && f.e(this.f77536b, tVar.f77536b);
    }

    public final int hashCode() {
        return Float.hashCode(this.f77536b) + (Float.hashCode(this.f77535a) * 31);
    }

    public final String toString() {
        return C1344j.e("CollectionHeaderButtonConfig(topSpacing=", f.g(this.f77535a), ", buttonSpacing=", f.g(this.f77536b), ")");
    }
}
