package p110f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j<I, O> extends p152h.c<I> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p110f.a<I> f57464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p506z0.InterfaceC7000t0 f57465b;

    public j(p110f.a r1, p506z0.InterfaceC7000t0 r2) {
            r0 = this;
            r0.<init>()
            r0.f57464a = r1
            r0.f57465b = r2
            return
    }

    @Override // p152h.c
    public final void a(java.lang.Object r1, k2.d.a r2) {
            r0 = this;
            f.a<I> r0 = r0.f57464a
            h.h r0 = r0.f57439a
            if (r0 == 0) goto Lc
            r0.a(r1, r2)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            goto Ld
        Lc:
            r0 = 0
        Ld:
            if (r0 == 0) goto L10
            return
        L10:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Launcher has not been initialized"
            r0.<init>(r1)
            throw r0
    }
}
