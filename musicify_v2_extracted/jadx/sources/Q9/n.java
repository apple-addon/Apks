package Q9;

import I.W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f15769a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f15770b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f15771c;

    public n(int i10, int i11, int i12) {
        this.f15769a = i10;
        this.f15770b = i11;
        this.f15771c = i12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.f15769a == nVar.f15769a && this.f15770b == nVar.f15770b && this.f15771c == nVar.f15771c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f15771c) + W.a(this.f15770b, Integer.hashCode(this.f15769a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("WhatsNewFeature(imageRes=");
        sb2.append(this.f15769a);
        sb2.append(", titleRes=");
        sb2.append(this.f15770b);
        sb2.append(", messageRes=");
        return G8.m.b(this.f15771c, ")", sb2);
    }
}
