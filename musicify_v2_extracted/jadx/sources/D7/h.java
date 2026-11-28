package D7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f2691a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f2692b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n f2693c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t f2694d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j f2695e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f2696f;

    public h(s sVar, boolean z10, n nVar, t tVar, j jVar, boolean z11) {
        this.f2691a = sVar;
        this.f2692b = z10;
        this.f2693c = nVar;
        this.f2694d = tVar;
        this.f2695e = jVar;
        this.f2696f = z11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return kotlin.jvm.internal.l.c(this.f2691a, hVar.f2691a) && this.f2692b == hVar.f2692b && kotlin.jvm.internal.l.c(this.f2693c, hVar.f2693c) && kotlin.jvm.internal.l.c(this.f2694d, hVar.f2694d) && kotlin.jvm.internal.l.c(this.f2695e, hVar.f2695e) && this.f2696f == hVar.f2696f;
    }

    public final int hashCode() {
        int iHashCode = (this.f2694d.hashCode() + ((this.f2693c.hashCode() + F9.j.b(this.f2691a.f2744c.hashCode() * 31, 31, this.f2692b)) * 31)) * 31;
        j jVar = this.f2695e;
        return Boolean.hashCode(this.f2696f) + ((iHashCode + (jVar == null ? 0 : jVar.hashCode())) * 31);
    }

    public final String toString() {
        return "TrackDisplayItem(rowId=" + this.f2691a + ", isHighlighted=" + this.f2692b + ", identity=" + this.f2693c + ", leading=" + this.f2694d + ", headerAbove=" + this.f2695e + ", headerBelow=" + this.f2696f + ")";
    }
}
