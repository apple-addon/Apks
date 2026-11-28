package vj;

import p426uj.AbstractC6333z;
import p426uj.C6313e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o implements n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g.a f77925c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f77926d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p151gj.l f77927e;

    public o(g.a kotlinTypeRefiner) {
        e.a kotlinTypePreparator = e.a.f77904b;
        kotlin.jvm.internal.l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        kotlin.jvm.internal.l.g(kotlinTypePreparator, "kotlinTypePreparator");
        this.f77925c = kotlinTypeRefiner;
        this.f77926d = kotlinTypePreparator;
        this.f77927e = new p151gj.l(p151gj.l.f58878f, kotlinTypeRefiner, kotlinTypePreparator);
    }

    @Override // vj.n
    public final p151gj.l a() {
        return this.f77927e;
    }

    @Override // vj.n
    public final g b() {
        return this.f77925c;
    }

    public final boolean c(AbstractC6333z a10, AbstractC6333z b10) {
        kotlin.jvm.internal.l.g(a10, "a");
        kotlin.jvm.internal.l.g(b10, "b");
        return C6313e.e(a.a(false, this.f77926d, this.f77925c, 6), a10.K0(), b10.K0());
    }

    public final boolean d(AbstractC6333z subtype, AbstractC6333z supertype) {
        kotlin.jvm.internal.l.g(subtype, "subtype");
        kotlin.jvm.internal.l.g(supertype, "supertype");
        return C6313e.i(C6313e.f77044a, a.a(true, this.f77926d, this.f77925c, 6), subtype.K0(), supertype.K0());
    }
}
