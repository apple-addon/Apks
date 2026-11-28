package p447w1;

import J3.C1366x;

/* JADX INFO: renamed from: w1.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6549d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f80132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f80133b;

    public C6549d(int i10, int i11) {
        this.f80132a = i10;
        this.f80133b = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6549d)) {
            return false;
        }
        C6549d c6549d = (C6549d) obj;
        return this.f80132a == c6549d.f80132a && this.f80133b == c6549d.f80133b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f80133b) + (Integer.hashCode(this.f80132a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CollectionInfo(rowCount=");
        sb2.append(this.f80132a);
        sb2.append(", columnCount=");
        return C1366x.d(sb2, this.f80133b, ')');
    }
}
