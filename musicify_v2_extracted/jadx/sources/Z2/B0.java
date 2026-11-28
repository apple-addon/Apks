package Z2;

import J3.C1366x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27624a;

    public B0(int i10) {
        this.f27624a = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof B0) && this.f27624a == ((B0) obj).f27624a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f27624a);
    }

    public final String toString() {
        return C1366x.d(new StringBuilder("LayoutInfo(layoutId="), this.f27624a, ')');
    }
}
