package la;

import p118F9.C1364j;
import p295O1.C4292f;

/* JADX INFO: renamed from: la.j2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C20254j2 {

    /* JADX INFO: renamed from: a */
    public final float f65664a;

    public C20254j2(float f10) {
        this.f65664a = f10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20254j2)) {
            return false;
        }
        C20254j2 c20254j2 = (C20254j2) obj;
        c20254j2.getClass();
        return Float.compare(3.0f, 3.0f) == 0 && C4292f.m6472e(this.f65664a, c20254j2.f65664a);
    }

    public final int hashCode() {
        return Float.hashCode(this.f65664a) + (Float.hashCode(3.0f) * 31);
    }

    public final String toString() {
        return C1364j.m2297c("TabletOrientationSpec(mirrorHeightRatio=3.0, badgeMarginWithTitle=", C4292f.m6473g(this.f65664a), ")");
    }
}
