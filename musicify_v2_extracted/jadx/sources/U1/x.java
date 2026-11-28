package U1;

import java.util.List;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class x implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p308oi.l<s, Unit> f21833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f21834b;

    public x() {
        throw null;
    }

    public x(p308oi.l lVar) {
        this.f21833a = lVar;
        s sVar = new s(null);
        lVar.invoke(sVar);
        this.f21834b = sVar;
    }

    @Override // U1.p
    public void b(G g10, List list) throws Y1.g {
        this.f21834b.a(g10);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof x)) {
            return false;
        }
        return kotlin.jvm.internal.l.c(this.f21834b, ((x) obj).f21834b);
    }

    public final int hashCode() {
        return this.f21834b.f21797a.hashCode();
    }
}
