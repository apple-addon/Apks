package p435v7;

import J3.C1344j;
import O1.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f77537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f77538b;

    public u(float f10, float f11) {
        this.f77537a = f10;
        this.f77538b = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return f.e(this.f77537a, uVar.f77537a) && f.e(this.f77538b, uVar.f77538b);
    }

    public final int hashCode() {
        return Float.hashCode(this.f77538b) + (Float.hashCode(this.f77537a) * 31);
    }

    public final String toString() {
        return C1344j.e("CollectionHeaderDividerConfig(height=", f.g(this.f77537a), ", topSpacing=", f.g(this.f77538b), ")");
    }
}
