package Ta;

/* JADX INFO: renamed from: Ta.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2390o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC2377b.d f21364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC2377b.d f21365b;

    public C2390o(AbstractC2377b.d dVar, AbstractC2377b.d dVar2) {
        this.f21364a = dVar;
        this.f21365b = dVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2390o)) {
            return false;
        }
        C2390o c2390o = (C2390o) obj;
        return kotlin.jvm.internal.l.c(this.f21364a, c2390o.f21364a) && kotlin.jvm.internal.l.c(this.f21365b, c2390o.f21365b);
    }

    public final int hashCode() {
        return this.f21365b.hashCode() + (this.f21364a.hashCode() * 31);
    }

    public final String toString() {
        return "HaloProperties(opacity=" + this.f21364a + ", widthCounter=" + this.f21365b + ")";
    }
}
