package S;

import kotlin.Metadata;

/* JADX INFO: renamed from: S.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LS/e0;", "Lo1/Y;", "LS/f0;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class C2058e0 extends p291o1.Y<C2061f0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O0.e.a f18748a;

    public C2058e0(O0.e.a aVar) {
        this.f18748a = aVar;
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
        C2061f0 c2061f0 = new C2061f0();
        c2061f0.f18756L = this.f18748a;
        return c2061f0;
    }

    @Override // p291o1.Y
    public final void c(O0.i.c cVar) {
        ((C2061f0) cVar).f18756L = this.f18748a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        C2058e0 c2058e0 = obj instanceof C2058e0 ? (C2058e0) obj : null;
        if (c2058e0 == null) {
            return false;
        }
        return kotlin.jvm.internal.l.c(this.f18748a, c2058e0.f18748a);
    }

    public final int hashCode() {
        return Float.hashCode(this.f18748a.f14357a);
    }
}
