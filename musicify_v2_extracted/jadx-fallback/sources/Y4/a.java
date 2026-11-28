package Y4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a extends kotlin.jvm.internal.n implements p308oi.l<java.lang.Throwable, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ T1.c.a<java.lang.Object> f26685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Nj.O f26686b;

    public a(T1.c.a r1, Nj.O r2) {
            r0 = this;
            r0.f26685a = r1
            r0.f26686b = r2
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // p308oi.l
    public final kotlin.Unit invoke(java.lang.Throwable r2) {
            r1 = this;
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            T1.c$a<java.lang.Object> r0 = r1.f26685a
            if (r2 == 0) goto L12
            boolean r1 = r2 instanceof java.util.concurrent.CancellationException
            if (r1 == 0) goto Le
            r0.b()
            goto L1b
        Le:
            r0.c(r2)
            goto L1b
        L12:
            Nj.O r1 = r1.f26686b
            java.lang.Object r1 = r1.Y()
            r0.a(r1)
        L1b:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
