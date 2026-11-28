package T4;

/* JADX INFO: renamed from: T4.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2374y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.paging.o0 f21138b;

    public C2374y(int i10, androidx.paging.o0 hint) {
        kotlin.jvm.internal.l.g(hint, "hint");
        this.f21137a = i10;
        this.f21138b = hint;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2374y)) {
            return false;
        }
        C2374y c2374y = (C2374y) obj;
        return this.f21137a == c2374y.f21137a && kotlin.jvm.internal.l.c(this.f21138b, c2374y.f21138b);
    }

    public final int hashCode() {
        return this.f21138b.hashCode() + (Integer.hashCode(this.f21137a) * 31);
    }

    public final String toString() {
        return "GenerationalViewportHint(generationId=" + this.f21137a + ", hint=" + this.f21138b + ')';
    }
}
