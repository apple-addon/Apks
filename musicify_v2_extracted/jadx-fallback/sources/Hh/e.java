package Hh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e<T> extends java.util.concurrent.CountDownLatch implements p522zh.o<T>, p522zh.h<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public T f6315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Throwable f6316b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Ah.b f6317c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f6318d;

    @Override // p522zh.o
    public final void a(Ah.b r1) {
            r0 = this;
            r0.f6317c = r1
            boolean r0 = r0.f6318d
            if (r0 == 0) goto L9
            r1.dispose()
        L9:
            return
    }

    @Override // p522zh.h
    public final void b() {
            r0 = this;
            r0.countDown()
            return
    }

    @Override // p522zh.o
    public final void onError(java.lang.Throwable r1) {
            r0 = this;
            r0.f6316b = r1
            r0.countDown()
            return
    }

    @Override // p522zh.o, Ve.g
    public final void onSuccess(T r1) {
            r0 = this;
            r0.f6315a = r1
            r0.countDown()
            return
    }
}
