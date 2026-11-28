package H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O0.c f5707a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p308oi.l<O1.l, O1.l> f5708b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final I.E<O1.l> f5709c;

    public X(I.E e10, O0.c cVar, p308oi.l lVar) {
        this.f5707a = cVar;
        this.f5708b = lVar;
        this.f5709c = e10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof X)) {
            return false;
        }
        X x10 = (X) obj;
        return kotlin.jvm.internal.l.c(this.f5707a, x10.f5707a) && kotlin.jvm.internal.l.c(this.f5708b, x10.f5708b) && kotlin.jvm.internal.l.c(this.f5709c, x10.f5709c);
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + ((this.f5709c.hashCode() + ((this.f5708b.hashCode() + (this.f5707a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ChangeSize(alignment=" + this.f5707a + ", size=" + this.f5708b + ", animationSpec=" + this.f5709c + ", clip=true)";
    }
}
