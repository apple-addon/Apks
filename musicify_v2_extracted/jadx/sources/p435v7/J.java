package p435v7;

import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final X f77455a;

    public J(X x10) {
        this.f77455a = x10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof J) {
            return this.f77455a.equals(((J) obj).f77455a);
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(2) + (this.f77455a.hashCode() * 31);
    }

    public final String toString() {
        return "CollectionHeaderTitleConfig(style=" + this.f77455a + ", maxLines=2)";
    }
}
