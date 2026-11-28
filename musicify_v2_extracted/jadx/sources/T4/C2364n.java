package T4;

import androidx.paging.AbstractC2950x;
import androidx.paging.C2951y;

/* JADX INFO: renamed from: T4.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2364n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC2950x f21023a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC2950x f21024b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AbstractC2950x f21025c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C2951y f21026d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C2951y f21027e;

    public C2364n(AbstractC2950x refresh, AbstractC2950x prepend, AbstractC2950x append, C2951y source, C2951y c2951y) {
        kotlin.jvm.internal.l.g(refresh, "refresh");
        kotlin.jvm.internal.l.g(prepend, "prepend");
        kotlin.jvm.internal.l.g(append, "append");
        kotlin.jvm.internal.l.g(source, "source");
        this.f21023a = refresh;
        this.f21024b = prepend;
        this.f21025c = append;
        this.f21026d = source;
        this.f21027e = c2951y;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2364n.class != obj.getClass()) {
            return false;
        }
        C2364n c2364n = (C2364n) obj;
        return kotlin.jvm.internal.l.c(this.f21023a, c2364n.f21023a) && kotlin.jvm.internal.l.c(this.f21024b, c2364n.f21024b) && kotlin.jvm.internal.l.c(this.f21025c, c2364n.f21025c) && kotlin.jvm.internal.l.c(this.f21026d, c2364n.f21026d) && kotlin.jvm.internal.l.c(this.f21027e, c2364n.f21027e);
    }

    public final int hashCode() {
        int iHashCode = (this.f21026d.hashCode() + ((this.f21025c.hashCode() + ((this.f21024b.hashCode() + (this.f21023a.hashCode() * 31)) * 31)) * 31)) * 31;
        C2951y c2951y = this.f21027e;
        return iHashCode + (c2951y != null ? c2951y.hashCode() : 0);
    }

    public final String toString() {
        return "CombinedLoadStates(refresh=" + this.f21023a + ", prepend=" + this.f21024b + ", append=" + this.f21025c + ", source=" + this.f21026d + ", mediator=" + this.f21027e + ')';
    }
}
