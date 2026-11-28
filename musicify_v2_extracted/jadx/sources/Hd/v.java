package Hd;

import java.util.Set;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class v implements Ed.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set<Ed.c> f6292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f6293b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y f6294c;

    public v(Set set, l lVar, y yVar) {
        this.f6292a = set;
        this.f6293b = lVar;
        this.f6294c = yVar;
    }

    @Override // Ed.i
    public final x a(String str, Ed.c cVar, Ed.g gVar) {
        Set<Ed.c> set = this.f6292a;
        if (set.contains(cVar)) {
            return new x(this.f6293b, str, cVar, gVar, this.f6294c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", cVar, set));
    }
}
