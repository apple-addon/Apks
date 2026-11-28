package T0;

import kotlin.Metadata;
import kotlin.Unit;
import p291o1.Y;

/* JADX INFO: renamed from: T0.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LT0/d;", "Lo1/Y;", "LT0/f;", "ui"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class C2336d extends Y<C2338f> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p308oi.l<G, Unit> f20714a;

    /* JADX WARN: Multi-variable type inference failed */
    public C2336d(p308oi.l<? super G, Unit> lVar) {
        this.f20714a = lVar;
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
        C2338f c2338f = new C2338f();
        c2338f.f20715L = this.f20714a;
        return c2338f;
    }

    @Override // p291o1.Y
    public final void c(O0.i.c cVar) {
        ((C2338f) cVar).f20715L = this.f20714a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2336d) {
            return this.f20714a == ((C2336d) obj).f20714a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f20714a.hashCode();
    }
}
