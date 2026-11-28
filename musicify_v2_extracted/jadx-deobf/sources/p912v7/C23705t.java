package p912v7;

import p195J3.C2505j;
import p295O1.C4292f;

/* JADX INFO: renamed from: v7.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C23705t {

    /* JADX INFO: renamed from: a */
    public final float f79294a;

    /* JADX INFO: renamed from: b */
    public final float f79295b;

    public C23705t(float f10, float f11) {
        this.f79294a = f10;
        this.f79295b = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C23705t)) {
            return false;
        }
        C23705t c23705t = (C23705t) obj;
        return C4292f.m6472e(this.f79294a, c23705t.f79294a) && C4292f.m6472e(this.f79295b, c23705t.f79295b);
    }

    public final int hashCode() {
        return Float.hashCode(this.f79295b) + (Float.hashCode(this.f79294a) * 31);
    }

    public final String toString() {
        return C2505j.m3999e("CollectionHeaderButtonConfig(topSpacing=", C4292f.m6473g(this.f79294a), ", buttonSpacing=", C4292f.m6473g(this.f79295b), ")");
    }
}
