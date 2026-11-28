package Pb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements kotlin.coroutines.Continuation<java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Nj.T0 f15362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<java.lang.Object, kotlin.Unit> f15363b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<java.lang.Throwable, kotlin.Unit> f15364c;

    public b(p308oi.l r1, p308oi.l r2) {
            r0 = this;
            r0.f15363b = r1
            r0.f15364c = r2
            r0.<init>()
            Nj.T0 r1 = Nj.Y.f13597b
            r0.f15362a = r1
            return
    }

    @Override // kotlin.coroutines.Continuation
    public final p108ei.e getContext() {
            r0 = this;
            Nj.T0 r0 = r0.f15362a
            return r0
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(java.lang.Object r4) {
            r3 = this;
            boolean r0 = r4 instanceof ai.q.a
            if (r0 == 0) goto L6
            r0 = 0
            goto L7
        L6:
            r0 = r4
        L7:
            if (r0 == 0) goto L18
            oi.l<java.lang.Throwable, kotlin.Unit> r1 = r3.f15364c
            oi.l<java.lang.Object, kotlin.Unit> r2 = r3.f15363b
            r2.invoke(r0)     // Catch: java.lang.Exception -> L11
            goto L18
        L11:
            r0 = move-exception
            r0.toString()
            r1.invoke(r0)
        L18:
            java.lang.Throwable r4 = p020ai.q.a(r4)
            if (r4 == 0) goto L23
            oi.l<java.lang.Throwable, kotlin.Unit> r3 = r3.f15364c
            r3.invoke(r4)
        L23:
            return
    }
}
