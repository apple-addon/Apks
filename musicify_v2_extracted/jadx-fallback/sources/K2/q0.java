package K2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q0 implements ei.e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final K2.q0 f10089a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final K2.C1585m<?> f10090b;

    public q0(K2.q0 r2, K2.C1585m<?> r3) {
            r1 = this;
            java.lang.String r0 = "instance"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f10089a = r2
            r1.f10090b = r3
            return
    }

    public final void d(K2.C1585m r2) {
            r1 = this;
            K2.m<?> r0 = r1.f10090b
            if (r0 == r2) goto Lc
            K2.q0 r1 = r1.f10089a
            if (r1 == 0) goto Lb
            r1.d(r2)
        Lb:
            return
        Lc:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details."
            r1.<init>(r2)
            throw r1
    }

    @Override // p108ei.e
    public final <R> R fold(R r1, p308oi.p<? super R, ? super ei.e.a, ? extends R> r2) {
            r0 = this;
            java.lang.Object r0 = r2.invoke(r1, r0)
            return r0
    }

    @Override // p108ei.e
    public final <E extends ei.e.a> E get(ei.e.b<E> r1) {
            r0 = this;
            ei.e$a r0 = ei.e.a.C0675a.a(r0, r1)
            return r0
    }

    @Override // ei.e.a
    public final ei.e.b<?> getKey() {
            r0 = this;
            K2.p0 r0 = K2.p0.f10086a
            return r0
    }

    @Override // p108ei.e
    public final p108ei.e minusKey(ei.e.b<?> r1) {
            r0 = this;
            ei.e r0 = ei.e.a.C0675a.b(r0, r1)
            return r0
    }

    @Override // p108ei.e
    public final p108ei.e plus(p108ei.e r1) {
            r0 = this;
            ei.e r0 = ei.e.a.C0675a.c(r0, r1)
            return r0
    }
}
