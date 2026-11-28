package H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.jvm.internal.n f5779a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final I.E<O1.j> f5780b;

    /* JADX WARN: Multi-variable type inference failed */
    public c1(p308oi.l<? super O1.l, O1.j> lVar, I.E<O1.j> e10) {
        this.f5779a = (kotlin.jvm.internal.n) lVar;
        this.f5780b = e10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c1)) {
            return false;
        }
        c1 c1Var = (c1) obj;
        return this.f5779a.equals(c1Var.f5779a) && this.f5780b.equals(c1Var.f5780b);
    }

    public final int hashCode() {
        return this.f5780b.hashCode() + (this.f5779a.hashCode() * 31);
    }

    public final String toString() {
        return "Slide(slideOffset=" + this.f5779a + ", animationSpec=" + this.f5780b + ')';
    }
}
