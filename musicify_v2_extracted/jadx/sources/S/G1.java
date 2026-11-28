package S;

import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LS/G1;", "Lo1/Y;", "LS/I1;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class G1 extends p291o1.Y<I1> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final G f18577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f18578b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p308oi.p<O1.l, O1.n, O1.j> f18579c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f18580d;

    public G1(G g10, boolean z10, p308oi.p pVar, Object obj) {
        this.f18577a = g10;
        this.f18578b = z10;
        this.f18579c = pVar;
        this.f18580d = obj;
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
        I1 i10 = new I1();
        i10.f18595L = this.f18577a;
        i10.f18596M = this.f18578b;
        i10.f18597Q = this.f18579c;
        return i10;
    }

    @Override // p291o1.Y
    public final void c(O0.i.c cVar) {
        I1 i10 = (I1) cVar;
        i10.f18595L = this.f18577a;
        i10.f18596M = this.f18578b;
        i10.f18597Q = this.f18579c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || G1.class != obj.getClass()) {
            return false;
        }
        G1 g10 = (G1) obj;
        return this.f18577a == g10.f18577a && this.f18578b == g10.f18578b && kotlin.jvm.internal.l.c(this.f18580d, g10.f18580d);
    }

    public final int hashCode() {
        return this.f18580d.hashCode() + F9.j.b(this.f18577a.hashCode() * 31, 31, this.f18578b);
    }
}
