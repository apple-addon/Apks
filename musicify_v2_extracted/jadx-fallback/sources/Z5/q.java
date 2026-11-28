package Z5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q extends kotlin.jvm.internal.n implements p308oi.a<java.io.File> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f28184a;

    public q(android.content.Context r1) {
            r0 = this;
            r0.f28184a = r1
            r1 = 0
            r0.<init>(r1)
            return
    }

    @Override // p308oi.a
    public final java.io.File invoke() {
            r1 = this;
            android.graphics.Bitmap$Config[] r0 = p276n6.g.f65741a
            android.content.Context r1 = r1.f28184a
            java.io.File r1 = r1.getCacheDir()
            if (r1 == 0) goto Le
            r1.mkdirs()
            return r1
        Le:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "cacheDir == null"
            r1.<init>(r0)
            throw r1
    }
}
