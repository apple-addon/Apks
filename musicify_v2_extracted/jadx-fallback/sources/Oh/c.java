package Oh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements java.util.concurrent.Future<java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ah.b f15084a;

    public c(Ah.b r1) {
            r0 = this;
            r0.<init>()
            r0.f15084a = r1
            return
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean r1) {
            r0 = this;
            Ah.b r0 = r0.f15084a
            r0.dispose()
            r0 = 0
            return r0
    }

    @Override // java.util.concurrent.Future
    public final java.lang.Object get() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // java.util.concurrent.Future
    public final java.lang.Object get(long r1, java.util.concurrent.TimeUnit r3) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
            r0 = this;
            r0 = 0
            return r0
    }
}
