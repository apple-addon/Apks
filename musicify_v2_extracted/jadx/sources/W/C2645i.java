package W;

import I.C1250l0;
import kotlin.Metadata;

/* JADX INFO: renamed from: W.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LW/i;", "Lo1/Y;", "LW/j;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class C2645i extends p291o1.Y<C2647j> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1250l0 f24513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1250l0 f24514b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C1250l0 f24515c;

    public C2645i(C1250l0 c1250l0, C1250l0 c1250l1, C1250l0 c1250l2) {
        this.f24513a = c1250l0;
        this.f24514b = c1250l1;
        this.f24515c = c1250l2;
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
        C2647j c2647j = new C2647j();
        c2647j.f24517L = this.f24513a;
        c2647j.f24518M = this.f24514b;
        c2647j.f24519Q = this.f24515c;
        return c2647j;
    }

    @Override // p291o1.Y
    public final void c(O0.i.c cVar) {
        C2647j c2647j = (C2647j) cVar;
        c2647j.f24517L = this.f24513a;
        c2647j.f24518M = this.f24514b;
        c2647j.f24519Q = this.f24515c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2645i)) {
            return false;
        }
        C2645i c2645i = (C2645i) obj;
        return kotlin.jvm.internal.l.c(this.f24513a, c2645i.f24513a) && kotlin.jvm.internal.l.c(this.f24514b, c2645i.f24514b) && kotlin.jvm.internal.l.c(this.f24515c, c2645i.f24515c);
    }

    public final int hashCode() {
        C1250l0 c1250l0 = this.f24513a;
        int iHashCode = (c1250l0 == null ? 0 : c1250l0.hashCode()) * 31;
        C1250l0 c1250l1 = this.f24514b;
        int iHashCode2 = (iHashCode + (c1250l1 == null ? 0 : c1250l1.hashCode())) * 31;
        C1250l0 c1250l2 = this.f24515c;
        return iHashCode2 + (c1250l2 != null ? c1250l2.hashCode() : 0);
    }

    public final String toString() {
        return "LazyLayoutAnimateItemElement(fadeInSpec=" + this.f24513a + ", placementSpec=" + this.f24514b + ", fadeOutSpec=" + this.f24515c + ')';
    }
}
