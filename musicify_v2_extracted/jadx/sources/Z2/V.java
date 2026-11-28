package Z2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final X2.s f27687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final X2.s f27688b;

    public V() {
        this((X2.s) null, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof V)) {
            return false;
        }
        V v9 = (V) obj;
        return kotlin.jvm.internal.l.c(this.f27687a, v9.f27687a) && kotlin.jvm.internal.l.c(this.f27688b, v9.f27688b);
    }

    public final int hashCode() {
        return this.f27688b.hashCode() + (this.f27687a.hashCode() * 31);
    }

    public final String toString() {
        return "ExtractedSizeAndCornerModifiers(sizeAndCornerModifiers=" + this.f27687a + ", nonSizeOrCornerModifiers=" + this.f27688b + ')';
    }

    public V(X2.s sVar, X2.s sVar2) {
        this.f27687a = sVar;
        this.f27688b = sVar2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ V(X2.s sVar, int i10) {
        X2.s.a aVar = X2.s.a.f25535a;
        this(aVar, (i10 & 2) != 0 ? aVar : sVar);
    }
}
