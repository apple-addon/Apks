package Vi;

import java.util.Iterator;

/* JADX INFO: renamed from: Vi.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2609f implements Fi.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p087dj.c f24309a;

    public C2609f(p087dj.c fqNameToMatch) {
        kotlin.jvm.internal.l.g(fqNameToMatch, "fqNameToMatch");
        this.f24309a = fqNameToMatch;
    }

    @Override // Fi.g
    public final boolean c0(p087dj.c cVar) {
        return Fi.g.b.b(this, cVar);
    }

    @Override // Fi.g
    public final boolean isEmpty() {
        return false;
    }

    @Override // java.lang.Iterable
    public final Iterator<Fi.b> iterator() {
        return p042bi.w.f36257a;
    }

    @Override // Fi.g
    public final Fi.b x(p087dj.c fqName) {
        kotlin.jvm.internal.l.g(fqName, "fqName");
        if (fqName.equals(this.f24309a)) {
            return C2608e.f24308a;
        }
        return null;
    }
}
