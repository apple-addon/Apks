package Y;

import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f extends O0.i.c {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public a f26509L;

    public f(a aVar) {
        this.f26509L = aVar;
    }

    @Override // O0.i.c
    public final boolean g2() {
        return false;
    }

    @Override // O0.i.c
    public final void j2() {
        r2(this.f26509L);
    }

    @Override // O0.i.c
    public final void k2() {
        a aVar = this.f26509L;
        if (aVar instanceof d) {
            l.e(aVar, "null cannot be cast to non-null type androidx.compose.foundation.relocation.BringIntoViewRequesterImpl");
            ((d) aVar).f26508a.s(this);
        }
    }

    public final void r2(a aVar) {
        a aVar2 = this.f26509L;
        if (aVar2 instanceof d) {
            l.e(aVar2, "null cannot be cast to non-null type androidx.compose.foundation.relocation.BringIntoViewRequesterImpl");
            ((d) aVar2).f26508a.s(this);
        }
        if (aVar instanceof d) {
            ((d) aVar).f26508a.e(this);
        }
        this.f26509L = aVar;
    }
}
