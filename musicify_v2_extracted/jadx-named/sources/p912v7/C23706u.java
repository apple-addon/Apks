package p912v7;

import p195J3.C2505j;
import p295O1.C4292f;

/* JADX INFO: renamed from: v7.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C23706u {

    /* JADX INFO: renamed from: a */
    public final float f79296a;

    /* JADX INFO: renamed from: b */
    public final float f79297b;

    public C23706u(float f10, float f11) {
        this.f79296a = f10;
        this.f79297b = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C23706u)) {
            return false;
        }
        C23706u c23706u = (C23706u) obj;
        return C4292f.m6472e(this.f79296a, c23706u.f79296a) && C4292f.m6472e(this.f79297b, c23706u.f79297b);
    }

    public final int hashCode() {
        return Float.hashCode(this.f79297b) + (Float.hashCode(this.f79296a) * 31);
    }

    public final String toString() {
        return C2505j.m3999e("CollectionHeaderDividerConfig(height=", C4292f.m6473g(this.f79296a), ", topSpacing=", C4292f.m6473g(this.f79297b), ")");
    }
}
