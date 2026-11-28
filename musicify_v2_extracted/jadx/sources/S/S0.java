package S;

import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LS/S0;", "Lo1/Y;", "LS/V0;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class S0 extends p291o1.Y<V0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final R0 f18667a;

    public S0(R0 r10, M0 m10) {
        this.f18667a = r10;
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
        V0 v9 = new V0();
        v9.f18682L = this.f18667a;
        return v9;
    }

    @Override // p291o1.Y
    public final void c(O0.i.c cVar) {
        ((V0) cVar).f18682L = this.f18667a;
    }

    public final boolean equals(Object obj) {
        S0 s10 = obj instanceof S0 ? (S0) obj : null;
        if (s10 == null) {
            return false;
        }
        return kotlin.jvm.internal.l.c(this.f18667a, s10.f18667a);
    }

    public final int hashCode() {
        return this.f18667a.hashCode();
    }
}
