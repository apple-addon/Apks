package K2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q0 implements ei.e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q0 f10089a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1585m<?> f10090b;

    public q0(q0 q0Var, C1585m<?> instance) {
        kotlin.jvm.internal.l.g(instance, "instance");
        this.f10089a = q0Var;
        this.f10090b = instance;
    }

    public final void d(C1585m c1585m) {
        if (this.f10090b == c1585m) {
            throw new IllegalStateException("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.");
        }
        q0 q0Var = this.f10089a;
        if (q0Var != null) {
            q0Var.d(c1585m);
        }
    }

    @Override // p108ei.e
    public final <R> R fold(R r10, p308oi.p<? super R, ? super ei.e.a, ? extends R> pVar) {
        return pVar.invoke(r10, this);
    }

    @Override // p108ei.e
    public final <E extends ei.e.a> E get(ei.e.b<E> bVar) {
        return (E) ei.e.a.C0675a.a(this, bVar);
    }

    @Override // ei.e.a
    public final ei.e.b<?> getKey() {
        return p0.f10086a;
    }

    @Override // p108ei.e
    public final p108ei.e minusKey(ei.e.b<?> bVar) {
        return ei.e.a.C0675a.b(this, bVar);
    }

    @Override // p108ei.e
    public final p108ei.e plus(p108ei.e eVar) {
        return ei.e.a.C0675a.c(this, eVar);
    }
}
