package N5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o0 implements p308oi.l<java.lang.Throwable, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.work.c f13097a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Zf.q<java.lang.Object> f13098b;

    public o0(androidx.work.c r1, Zf.q<java.lang.Object> r2) {
            r0 = this;
            r0.<init>()
            r0.f13097a = r1
            r0.f13098b = r2
            return
    }

    @Override // p308oi.l
    public final kotlin.Unit invoke(java.lang.Throwable r2) {
            r1 = this;
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            boolean r0 = r2 instanceof N5.d0
            if (r0 == 0) goto Lf
            N5.d0 r2 = (N5.d0) r2
            int r2 = r2.f13026a
            androidx.work.c r0 = r1.f13097a
            r0.stop(r2)
        Lf:
            Zf.q<java.lang.Object> r1 = r1.f13098b
            r2 = 0
            r1.cancel(r2)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
