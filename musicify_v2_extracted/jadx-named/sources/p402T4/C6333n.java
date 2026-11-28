package p402T4;

import androidx.paging.AbstractC9345x;
import androidx.paging.C9346y;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: T4.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6333n {

    /* JADX INFO: renamed from: a */
    public final AbstractC9345x f21288a;

    /* JADX INFO: renamed from: b */
    public final AbstractC9345x f21289b;

    /* JADX INFO: renamed from: c */
    public final AbstractC9345x f21290c;

    /* JADX INFO: renamed from: d */
    public final C9346y f21291d;

    /* JADX INFO: renamed from: e */
    public final C9346y f21292e;

    public C6333n(AbstractC9345x refresh, AbstractC9345x prepend, AbstractC9345x append, C9346y source, C9346y c9346y) {
        C19981l.m26525g(refresh, "refresh");
        C19981l.m26525g(prepend, "prepend");
        C19981l.m26525g(append, "append");
        C19981l.m26525g(source, "source");
        this.f21288a = refresh;
        this.f21289b = prepend;
        this.f21290c = append;
        this.f21291d = source;
        this.f21292e = c9346y;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C6333n.class != obj.getClass()) {
            return false;
        }
        C6333n c6333n = (C6333n) obj;
        return C19981l.m26521c(this.f21288a, c6333n.f21288a) && C19981l.m26521c(this.f21289b, c6333n.f21289b) && C19981l.m26521c(this.f21290c, c6333n.f21290c) && C19981l.m26521c(this.f21291d, c6333n.f21291d) && C19981l.m26521c(this.f21292e, c6333n.f21292e);
    }

    public final int hashCode() {
        int iHashCode = (this.f21291d.hashCode() + ((this.f21290c.hashCode() + ((this.f21289b.hashCode() + (this.f21288a.hashCode() * 31)) * 31)) * 31)) * 31;
        C9346y c9346y = this.f21292e;
        return iHashCode + (c9346y != null ? c9346y.hashCode() : 0);
    }

    public final String toString() {
        return "CombinedLoadStates(refresh=" + this.f21288a + ", prepend=" + this.f21289b + ", append=" + this.f21290c + ", source=" + this.f21291d + ", mediator=" + this.f21292e + ')';
    }
}
