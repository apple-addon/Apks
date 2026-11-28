package p426uj;

import Fi.g;
import Fi.i;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.l;
import p445vi.d;

/* JADX INFO: renamed from: uj.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6316h extends U<C6316h> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f77053a;

    public C6316h(g annotations) {
        l.g(annotations, "annotations");
        this.f77053a = annotations;
    }

    @Override // p426uj.U
    public final C6316h a(U u9) {
        C6316h c6316h = (C6316h) u9;
        return c6316h == null ? this : new C6316h(i.e(this.f77053a, c6316h.f77053a));
    }

    @Override // p426uj.U
    public final d<? extends C6316h> b() {
        return G.f62970a.b(C6316h.class);
    }

    @Override // p426uj.U
    public final C6316h c(U u9) {
        if (l.c((C6316h) u9, this)) {
            return this;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C6316h) {
            return l.c(((C6316h) obj).f77053a, this.f77053a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f77053a.hashCode();
    }
}
