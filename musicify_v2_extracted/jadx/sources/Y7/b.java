package Y7;

import java.util.LinkedHashSet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f26789a = new LinkedHashSet();

    @Override // Y7.a
    public final void a(f fVar) {
        this.f26789a.remove(fVar);
    }

    @Override // Y7.a
    public final void b(f fVar) {
        this.f26789a.add(fVar);
    }

    @Override // Y7.a
    public final void c() {
        for (f fVar : this.f26789a) {
            if (fVar.c()) {
                fVar.a();
            }
        }
    }

    @Override // Y7.a
    public final void clear() {
        this.f26789a.clear();
    }

    @Override // Y7.a
    public final void d() {
        for (f fVar : this.f26789a) {
            if (!fVar.c()) {
                fVar.b();
            }
        }
    }
}
