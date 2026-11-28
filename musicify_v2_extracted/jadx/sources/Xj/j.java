package Xj;

import Nj.C;
import Uj.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j extends C {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final j f26494b = new j();

    @Override // Nj.C
    public final void c0(p108ei.e eVar, Runnable runnable) {
        c.f26482c.f26484b.b(runnable, true, false);
    }

    @Override // Nj.C
    public final void l0(p108ei.e eVar, Runnable runnable) {
        c.f26482c.f26484b.b(runnable, true, true);
    }

    @Override // Nj.C
    public final String toString() {
        return "Dispatchers.IO";
    }

    @Override // Nj.C
    public final C v0(int i10, String str) {
        G.b.f(i10);
        if (i10 >= i.f26491d) {
            return str != null ? new r(this, str) : this;
        }
        return super.v0(i10, str);
    }
}
