package vj;

import p426uj.H;
import p426uj.X;
import p426uj.k0;
import p426uj.p0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends X.b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f77901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k0 f77902b;

    public c(b bVar, k0 k0Var) {
        this.f77901a = bVar;
        this.f77902b = k0Var;
    }

    @Override // uj.X.b
    public final p484xj.g a(X state, p484xj.f type) {
        kotlin.jvm.internal.l.g(state, "state");
        kotlin.jvm.internal.l.g(type, "type");
        b bVar = this.f77901a;
        H hB = bVar.b(this.f77902b.h(bVar.s(type), p0.INVARIANT));
        kotlin.jvm.internal.l.d(hB);
        return hB;
    }
}
