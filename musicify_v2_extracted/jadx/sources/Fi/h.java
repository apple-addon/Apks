package Fi;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<b> f4449a;

    /* JADX WARN: Multi-variable type inference failed */
    public h(List<? extends b> list) {
        this.f4449a = list;
    }

    @Override // Fi.g
    public final boolean c0(p087dj.c cVar) {
        return g.b.b(this, cVar);
    }

    @Override // Fi.g
    public final boolean isEmpty() {
        return this.f4449a.isEmpty();
    }

    @Override // java.lang.Iterable
    public final Iterator<b> iterator() {
        return this.f4449a.iterator();
    }

    public final String toString() {
        return this.f4449a.toString();
    }

    @Override // Fi.g
    public final b x(p087dj.c cVar) {
        return g.b.a(this, cVar);
    }
}
