package B7;

import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f925a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f926b;

    public b(a aVar, boolean z10) {
        this.f925a = aVar;
        this.f926b = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return l.c(this.f925a, bVar.f925a) && this.f926b == bVar.f926b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f926b) + (this.f925a.hashCode() * 31);
    }

    public final String toString() {
        return "CollectionArtworkData(content=" + this.f925a + ", titleInImage=" + this.f926b + ")";
    }
}
