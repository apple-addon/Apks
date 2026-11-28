package p242la;

import F9.j;
import O1.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class j2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f64027a;

    public j2(float f10) {
        this.f64027a = f10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j2)) {
            return false;
        }
        j2 j2Var = (j2) obj;
        j2Var.getClass();
        return Float.compare(3.0f, 3.0f) == 0 && f.e(this.f64027a, j2Var.f64027a);
    }

    public final int hashCode() {
        return Float.hashCode(this.f64027a) + (Float.hashCode(3.0f) * 31);
    }

    public final String toString() {
        return j.c("TabletOrientationSpec(mirrorHeightRatio=3.0, badgeMarginWithTitle=", f.g(this.f64027a), ")");
    }
}
