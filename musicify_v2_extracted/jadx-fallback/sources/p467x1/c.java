package p467x1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends kotlin.jvm.internal.n implements p308oi.a<kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p467x1.d f82749a;

    public c(p467x1.d r1) {
            r0 = this;
            r0.f82749a = r1
            r1 = 0
            r0.<init>(r1)
            return
    }

    @Override // p308oi.a
    public final kotlin.Unit invoke() {
            r1 = this;
            x1.d r1 = r1.f82749a
            r0 = 0
            r1.f82756g = r0
            java.lang.String r0 = "OnPositionedDispatch"
            android.os.Trace.beginSection(r0)
            r1.a()     // Catch: java.lang.Throwable -> L15
            kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L15
            android.os.Trace.endSection()
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L15:
            r1 = move-exception
            android.os.Trace.endSection()
            throw r1
    }
}
