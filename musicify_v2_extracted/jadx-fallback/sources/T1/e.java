package T1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e extends kotlin.jvm.internal.n implements p308oi.l<java.lang.Throwable, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Zf.q f20788a;

    public e(Zf.q r1) {
            r0 = this;
            r0.f20788a = r1
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // p308oi.l
    public final kotlin.Unit invoke(java.lang.Throwable r1) {
            r0 = this;
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            Zf.q r0 = r0.f20788a
            r1 = 0
            r0.cancel(r1)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
