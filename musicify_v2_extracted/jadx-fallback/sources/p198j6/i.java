package p198j6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i extends kotlin.jvm.internal.n implements p308oi.l<java.lang.Throwable, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p198j6.k<android.view.View> f60227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ android.view.ViewTreeObserver f60228b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p198j6.j f60229c;

    public i(p198j6.k r1, android.view.ViewTreeObserver r2, p198j6.j r3) {
            r0 = this;
            r0.f60227a = r1
            r0.f60228b = r2
            r0.f60229c = r3
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // p308oi.l
    public final kotlin.Unit invoke(java.lang.Throwable r2) {
            r1 = this;
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            android.view.ViewTreeObserver r2 = r1.f60228b
            j6.j r0 = r1.f60229c
            j6.k<android.view.View> r1 = r1.f60227a
            r1.p(r2, r0)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
